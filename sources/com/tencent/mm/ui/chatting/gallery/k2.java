package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class k2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f189064d;

    /* renamed from: e */
    public final /* synthetic */ n2 f189065e;

    public k2(n2 n2Var, int i16) {
        this.f189065e = n2Var;
        this.f189064d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 i8VarB;
        i1 i1VarC;
        n2 n2Var = this.f189065e;
        j0 j0Var = n2Var.f189179m;
        Bitmap bitmapR = null;
        if (j0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryLazyLoader", "loader is null!", null);
            return;
        }
        w1 w1Var = (w1) j0Var;
        n0 n0Var = w1Var.f188867d;
        if (n0Var != null && (i8VarB = n0Var.f189143h.b(this.f189064d)) != null && (i1VarC = n0.C(i8VarB)) != i1.video && i1VarC != i1.sight) {
            HashMap map = w1Var.f189470n;
            String strPa = (String) map.get(i8VarB);
            if (strPa == null) {
                strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8VarB, i8VarB.I0(), true);
                map.put(i8VarB, strPa);
            }
            String strConcat = strPa.concat("hd");
            bitmapR = com.tencent.mm.vfs.w6.k(strConcat) ? w1.r(strConcat) : w1.r(strPa);
        }
        if (bitmapR == null) {
            return;
        }
        n2Var.f189189w.post(new j2(this, bitmapR));
    }
}
