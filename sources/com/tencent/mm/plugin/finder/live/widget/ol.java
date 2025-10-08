package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class ol extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wl f112725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f112726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112727f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol(wl wlVar, String str, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f112725d = wlVar;
        this.f112726e = str;
        this.f112727f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        wl wlVar = this.f112725d;
        com.tencent.mm.sdk.platformtools.m2.j(wlVar.f113533b, "showBlurBg username:" + this.f112726e + ",thumbUrl:" + ((String) this.f112727f.f292782d) + " blurBgView.elevation:" + wlVar.f113535d.getElevation(), null);
        return oh5.f0.f319900a;
    }
}
