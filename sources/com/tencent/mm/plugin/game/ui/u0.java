package com.tencent.mm.plugin.game.ui;

import android.content.Context;

/* loaded from: classes12.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f133325d;

    /* renamed from: e */
    public final /* synthetic */ Context f133326e;

    /* renamed from: f */
    public final /* synthetic */ String f133327f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f133328g;

    /* renamed from: h */
    public final /* synthetic */ int f133329h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(GameDebugView gameDebugView, Context context, String str, di5.a aVar, int i16) {
        super(2);
        this.f133325d = gameDebugView;
        this.f133326e = context;
        this.f133327f = str;
        this.f133328g = aVar;
        this.f133329h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.f133325d.E6(this.f133326e, this.f133327f, this.f133328g, (j1.o) obj, this.f133329h | 1);
        return oh5.f0.f319900a;
    }
}
