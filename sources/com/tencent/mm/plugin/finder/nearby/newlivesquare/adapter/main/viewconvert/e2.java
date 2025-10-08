package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f114719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(vg2.b bVar, TextView textView) {
        super(0);
        this.f114718d = bVar;
        this.f114719e = textView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("bindLive: load image span complete, snn=");
        vg2.b bVar = this.f114718d;
        sb6.append(bVar.getFeedObject().getNickName());
        sb6.append(", source=");
        sb6.append(bVar.getFeedObject().getFeedObject().getRecommendReason());
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(bVar.getFeedObject().getId()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", sb6.toString(), null);
        this.f114719e.invalidate();
        return oh5.f0.f319900a;
    }
}
