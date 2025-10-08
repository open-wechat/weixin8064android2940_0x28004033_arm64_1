package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.a7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

/* loaded from: classes8.dex */
public abstract class m0 {
    public static int a(String... strArr) {
        int length = 0;
        for (String str : strArr) {
            if (str != null) {
                length += str.length();
            }
        }
        return length;
    }

    public static void b(String str) {
        z2 z2VarO = a3.f199467a.o(new z7(null, null, new File(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir(), str).getPath(), null, null), null);
        m2.j("MicroMsg.JsApiStorageHelper", "deleteTmpFile: " + str + ":" + (z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)), null);
    }

    public static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        r6 r6Var = new r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir(), str);
        if (!r6Var.m()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                bufferedReader = new BufferedReader(new z6(r6Var));
                try {
                    char[] cArr = new char[1024];
                    while (true) {
                        int i16 = bufferedReader.read(cArr);
                        if (i16 == -1) {
                            bufferedReader.close();
                            return stringBuffer.toString();
                        }
                        stringBuffer.append(String.valueOf(cArr, 0, i16));
                    }
                } catch (IOException e16) {
                    throw e16;
                } catch (Throwable th6) {
                    th = th6;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
        } catch (IOException e17) {
            throw e17;
        }
    }

    public static String d(n1 n1Var) {
        return n1Var == n1.NONE ? "ok" : n1Var == n1.QUOTA_REACHED ? "fail:quota reached" : "fail:internal error set DB data fail";
    }

    public static void e(String str, String... strArr) throws Throwable {
        a7 a7Var;
        Throwable th6;
        try {
            a7Var = new a7(new r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getCacheDir(), str));
        } catch (Throwable th7) {
            a7Var = null;
            th6 = th7;
        }
        try {
            for (String str2 : strArr) {
                a7Var.write(str2);
            }
            try {
                a7Var.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th8) {
            th6 = th8;
            if (a7Var != null) {
                try {
                    a7Var.close();
                } catch (IOException unused2) {
                }
            }
            throw th6;
        }
    }
}
