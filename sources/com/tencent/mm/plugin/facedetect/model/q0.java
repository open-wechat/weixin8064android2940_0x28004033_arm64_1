package com.tencent.mm.plugin.facedetect.model;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes6.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f94496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f94497e;

    public q0(Bitmap bitmap, String str) {
        this.f94496d = bitmap;
        this.f94497e = str;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.f94497e;
        Bitmap bitmap = this.f94496d;
        try {
            if (bitmap == null) {
                m2.s("MicroMsg.FaceUtils", "hy: bm is null. abort", null);
            } else if (x8.K0(str)) {
                m2.j("MicroMsg.FaceUtils", "hy: username is null or nil. return", null);
            } else {
                String str2 = a.f94448a;
                z7 z7VarA = z7.a(str2);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                b3 b3Var = a3.f199467a;
                z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
                sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
                String string = sb6.toString();
                r6 r6Var = new r6(string);
                if (!r6Var.m()) {
                    m2.j("MicroMsg.FaceUtils", "hy: last file already exists. del", null);
                    r6Var.k();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                if (byteArray != null) {
                    byte[] bArrA = r0.a(byteArray, s0.j(str));
                    if (bArrA.length <= 0) {
                        m2.s("MicroMsg.FaceUtils", "hy: enc err. return null", null);
                    } else {
                        w6.T(string, bArrA, 0, bArrA.length);
                    }
                } else {
                    m2.s("MicroMsg.FaceUtils", "hy: nothing in stream", null);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceUtils", e16, "hy: err in encrypt", new Object[0]);
        }
        m2.j("MicroMsg.FaceUtils", "hy: saving blur bm using: %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
