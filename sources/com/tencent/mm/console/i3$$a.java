package com.tencent.mm.console;

import android.os.Process;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* loaded from: classes6.dex */
public final /* synthetic */ class i3$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPENGL_HOOK_DUMP", "OPENGL_HOOK_DUMP begin", null);
        String str = com.tencent.mm.sdk.platformtools.a3.f181960a.getExternalCacheDir() + "/Diagnostic";
        String str2 = str + "/" + Process.myPid() + "_opengl_dump.txt";
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        r6 r6Var = new r6(str2);
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        if (r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPENGL_HOOK_DUMP", "delete openGL dumpFile result = " + r6Var.l(), null);
        }
        try {
            r6Var.k();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OPENGL_HOOK_DUMP", e16, "openGL dumpFile createNewFile failed.", new Object[0]);
        }
        vh.h hVar = vh.h.f381634e;
        hVar.getClass();
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            try {
                bufferedWriter.write(hVar.b());
                bufferedWriter.close();
            } finally {
            }
        } catch (IOException unused2) {
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(w6.F(str2)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OPENGL_HOOK_DUMP", line, null);
                    }
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Shell", e17, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OPENGL_HOOK_DUMP", "OPENGL_HOOK_DUMP success: file path = " + str2 + ", cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }
}
