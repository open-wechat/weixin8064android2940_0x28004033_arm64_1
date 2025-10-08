package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class iv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f126705d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f126706e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jv f126707f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv(us4.n nVar, FinderVideoLayout finderVideoLayout, jv jvVar) {
        super(1);
        this.f126705d = nVar;
        this.f126706e = finderVideoLayout;
        this.f126707f = jvVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "waitBeforeFinWatchInterval cancel!", null);
        this.f126705d.a(Boolean.FALSE);
        this.f126706e.V(this.f126707f);
        return oh5.f0.f319900a;
    }
}
