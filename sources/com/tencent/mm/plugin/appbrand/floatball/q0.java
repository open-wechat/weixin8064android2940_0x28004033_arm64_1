package com.tencent.mm.plugin.appbrand.floatball;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f73706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f73707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f73708f;

    public q0(c1 c1Var, Bitmap bitmap, float f16) {
        this.f73708f = c1Var;
        this.f73706d = bitmap;
        this.f73707e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f73708f.getClass();
        Bitmap bitmap = this.f73706d;
        String strO = null;
        if (bitmap != null && !bitmap.isRecycled()) {
            String strL = vj0.b.L();
            String strI = w6.i(strL + "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, true);
            z7 z7VarA = z7.a(strL);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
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
            if (!x8.K0(strI)) {
                strO = new r6(strI).o();
                if (!w6.k(strO)) {
                    try {
                        com.tencent.mm.sdk.platformtools.x.z0(bitmap, 60, Bitmap.CompressFormat.JPEG, strO, true);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", e16, "", new Object[0]);
                    }
                }
                m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "convertSnapshotToThumbPath thumbPath:%s, exist:%b", strO, Boolean.valueOf(w6.k(strO)));
            }
        }
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "updateCover path:%s", strO);
        x3.h(new p0(this, strO));
    }
}
