package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f110199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f110200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f110201f;

    public p(View view, String str, k0 k0Var) {
        this.f110199d = view;
        this.f110200e = str;
        this.f110201f = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ah0.v.q(this.f110199d).bottom;
        com.tencent.mm.sdk.platformtools.m2.j("BasePluginLayout_notify2ChangeCommentHeight", "[notify2CHangeCommentHeight] tag = " + this.f110200e + ", bottom = " + i16, null);
        ((zd2.t4) this.f110201f.business(zd2.t4.class)).A.setValue(Integer.valueOf(i16));
    }
}
