package com.tencent.mm.legacy.app;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class t0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final f5 f64522d = new f5("FixMigrate", TimeUnit.DAYS.toMillis(1), true, true);

    public t0(WeChatSplashStartup weChatSplashStartup) {
    }

    public static void a(t0 t0Var, File file, File file2) {
        boolean z16;
        t0Var.getClass();
        if (!file.exists()) {
            m2.s("MicroMsg.WeChatSplashStartup", "[!] moveDir, srcDir is not exists, skip moving.", null);
            return;
        }
        if (file.equals(file2)) {
            m2.s("MicroMsg.WeChatSplashStartup", "[!] moveDir, srcDir points to the same place with destDir, skip moving.", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Stack stack = new Stack();
        arrayList.add(file);
        while (!arrayList.isEmpty()) {
            boolean z17 = false;
            File file3 = (File) arrayList.remove(0);
            String strSubstring = file3.getAbsolutePath().substring(file.getAbsolutePath().length());
            File file4 = TextUtils.isEmpty(strSubstring) ? file2 : new File(file2, strSubstring);
            if (file3.renameTo(file4)) {
                m2.j("MicroMsg.WeChatSplashStartup", "[+] moveDir, move %s to %s.", file3.getAbsolutePath(), file4.getAbsolutePath());
            } else {
                File[] fileArrListFiles = file3.listFiles();
                if (fileArrListFiles == null) {
                    m2.j("MicroMsg.WeChatSplashStartup", "[+] moveDir, delete empty dir: %s", file3.getAbsolutePath());
                    if (!file3.delete()) {
                        m2.s("MicroMsg.WeChatSplashStartup", "[!] moveDir, fail to delete empty dir: %s", file3.getAbsolutePath());
                    }
                } else {
                    int length = fileArrListFiles.length;
                    int i16 = 0;
                    while (i16 < length) {
                        File file5 = fileArrListFiles[i16];
                        if (file5.isDirectory()) {
                            arrayList.add(file5);
                        } else {
                            File file6 = new File(file4, file5.getName());
                            if (file6.exists()) {
                                m2.s("MicroMsg.WeChatSplashStartup", "[!] moveDir, dest file: %s exists, skip moving it.", file6.getAbsolutePath());
                            } else if (file5.renameTo(file6)) {
                                m2.j("MicroMsg.WeChatSplashStartup", "[+] moveDir, move %s to %s.", file5.getAbsolutePath(), file6.getAbsolutePath());
                            } else {
                                try {
                                    t0Var.d(file5, file6);
                                    if (file5.delete()) {
                                        z16 = z17;
                                    } else {
                                        try {
                                            Object[] objArr = new Object[1];
                                            z16 = false;
                                            try {
                                                objArr[0] = file5.getAbsolutePath();
                                                m2.s("MicroMsg.WeChatSplashStartup", "[!] moveDir, fail to delete %s after copy.", objArr);
                                            } catch (IOException e16) {
                                                e = e16;
                                                m2.n("MicroMsg.WeChatSplashStartup", e, "[-] moveDir, fail to copy %s to %s.", file5.getAbsolutePath(), file6.getAbsolutePath());
                                                i16++;
                                                z17 = z16;
                                            }
                                        } catch (IOException e17) {
                                            e = e17;
                                            z16 = false;
                                        }
                                    }
                                } catch (IOException e18) {
                                    e = e18;
                                    z16 = z17;
                                }
                                i16++;
                                z17 = z16;
                            }
                        }
                        z16 = z17;
                        i16++;
                        z17 = z16;
                    }
                    stack.push(file3);
                }
            }
        }
        while (!stack.isEmpty()) {
            File file7 = (File) stack.pop();
            file7.delete();
            m2.j("MicroMsg.WeChatSplashStartup", "[+] moveDir, remove dir: %s after copy.", file7.getAbsolutePath());
        }
    }

    public static void c(t0 t0Var, int i16, int i17, int i18, int i19) {
        t0Var.getClass();
        if (t0Var.f64522d.b("idkey_" + i16 + "_" + i17 + "_" + i18)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.m(i16, i17, i18, i19, true);
        }
    }

    @Override // sg0.t
    public void b() {
        if (a3.q()) {
            ((rd5.t0) rd5.t0.f344539d).h(new s0(this), "FixMigrate");
        }
    }

    public final void d(File file, File file2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i16 = bufferedInputStream.read(bArr);
                        if (i16 <= 0) {
                            m2.j("MicroMsg.WeChatSplashStartup", "[+] moveDir, copy %s to %s.", file.getAbsolutePath(), file2.getAbsolutePath());
                            e8.c(bufferedOutputStream2);
                            e8.c(bufferedInputStream);
                            return;
                        }
                        bufferedOutputStream2.write(bArr, 0, i16);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = bufferedOutputStream2;
                    e8.c(bufferedOutputStream);
                    e8.c(bufferedInputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            bufferedInputStream = null;
        }
    }
}
