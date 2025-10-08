package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class pv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qv f112870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(qv qvVar) {
        super(0);
        this.f112870d = qvVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f112870d.f112960a.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        return oh5.f0.f319900a;
    }
}
