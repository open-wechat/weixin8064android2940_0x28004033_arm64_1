package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class oi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dj f102792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f102793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f102794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f102795g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f102796h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f102797i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f102798m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(dj djVar, TextView textView, int i16, sf2.r1 r1Var, Context context, di5.a aVar, boolean z16) {
        super(0);
        this.f102792d = djVar;
        this.f102793e = textView;
        this.f102794f = i16;
        this.f102795g = r1Var;
        this.f102796h = context;
        this.f102797i = aVar;
        this.f102798m = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f102792d.b(this.f102793e, this.f102794f - 1, this.f102795g, this.f102796h, this.f102797i, this.f102798m);
        return oh5.f0.f319900a;
    }
}
