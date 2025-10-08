package com.tencent.mm.console;

import android.database.Cursor;
import com.tencent.mm.vfs.NativeFileSystem;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.w6;
import java.util.Collections;

/* loaded from: classes7.dex */
public class v0 implements Runnable {
    public v0(w0 w0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        NativeFileSystem nativeFileSystem = new NativeFileSystem("${sdTo}/MicroMsg/${accountSd}/video");
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.q2[] q2VarArr = {nativeFileSystem.b(b3Var.c()), ((r5) b3Var.a()).b("video")};
        for (int i16 = 0; i16 < 2; i16++) {
            com.tencent.mm.vfs.q2 q2Var = q2VarArr[i16];
            Iterable<com.tencent.mm.vfs.x1> iterableN = e8.n(q2Var, "");
            if (iterableN == null) {
                iterableN = Collections.emptyList();
            }
            for (com.tencent.mm.vfs.x1 x1Var : iterableN) {
                String strR = w6.r(x1Var.f199918b);
                if (strR.endsWith(oa.b.ORIGIN)) {
                    String strSubstring = strR.substring(0, strR.length() - 6);
                    String str = x1Var.f199918b;
                    com.tencent.mm.vfs.x1 x1VarM = q2Var.m(strSubstring + str.substring(str.lastIndexOf(".")));
                    ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
                    aw0.t2 t2VarG = aw0.b3.g(strR);
                    if (x1VarM != null && t2VarG != null && t2VarG.i() && x1VarM.b(true)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "cleanOriginCompressVideo, relPath = " + x1VarM.f199917a + ", diskSpace = " + x1VarM.f199920d, null);
                        Cursor cursorAa = ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).aa(strSubstring, new String[]{"msglocalid"});
                        if (cursorAa != null) {
                            cursorAa.moveToFirst();
                            vl1.x.f384279a.p(cursorAa.getLong(0));
                            cursorAa.close();
                        }
                    }
                }
            }
        }
    }
}
