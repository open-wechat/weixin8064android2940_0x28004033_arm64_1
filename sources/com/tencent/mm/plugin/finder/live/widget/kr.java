package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes3.dex */
public final class kr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f112350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lr f112351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(Context context, lr lrVar) {
        super(0);
        this.f112350d = context;
        this.f112351e = lrVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new jr(this.f112350d, this.f112351e);
    }
}
