package com.tencent.mm.ui.conversation;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class w3 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f195269d;

    public w3(r3 r3Var, b4 b4Var) {
        this.f195269d = b4Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b4 b4Var = this.f195269d;
        b4Var.f194553a.getViewTreeObserver().removeOnPreDrawListener(this);
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_launcher_avatar_hardware, (((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) || com.tencent.mm.sdk.platformtools.y8.a(com.tencent.mm.sdk.platformtools.z.f182623h)) ? 1 : 0) == 1;
        if (eo.h.c(30) && vn.w0.q() && b4Var.f194553a.isHardwareAccelerated() && z16) {
            b4Var.f194553a.setLayerType(2, null);
        }
        return true;
    }
}
