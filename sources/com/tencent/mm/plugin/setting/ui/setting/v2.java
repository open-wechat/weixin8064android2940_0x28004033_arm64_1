package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class v2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewHdHeadImg f152106d;

    public v2(PreviewHdHeadImg previewHdHeadImg) {
        this.f152106d = previewHdHeadImg;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.a(1, R.string.ipw);
        Bitmap bitmapBa = ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ba(this.f152106d.f150788f, true);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        if (com.tencent.mm.vfs.w6.k(com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".last", true, false))) {
            g4Var.a(3, R.string.ixz);
        }
        if (bitmapBa != null) {
            g4Var.a(2, R.string.frw);
        }
    }
}
