package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f110223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f110224e;

    public q(String str, k0 k0Var) {
        this.f110223d = str;
        this.f110224e = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("BasePluginLayout_notify2ChangeCommentHeight", "[notify2CHangeCommentHeight] tag = " + this.f110223d + ", post null", null);
        ((zd2.t4) this.f110224e.business(zd2.t4.class)).A.postValue(null);
    }
}
