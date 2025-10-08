package com.tencent.mm.plugin.appbrand.page;

import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class he implements tw4.k4 {

    /* renamed from: a, reason: collision with root package name */
    public static final he f81633a = new he();

    @Override // tw4.k4
    public final void a(ImageView imageView, tw4.h4 h4Var) {
        try {
            ((com.tencent.mm.feature.avatar.s) ((rt.y) bv4.n0.c(rt.y.class))).aa(imageView, h4Var.f367670z);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.SupportRecentForwardController", "attachAvatar for username:" + h4Var.f367670z + ", get exception:" + e16, null);
        }
    }
}
