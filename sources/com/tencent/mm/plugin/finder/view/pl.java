package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public final class pl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f124809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f124810f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(View view, long j16, kotlin.jvm.internal.g0 g0Var) {
        super(0);
        this.f124808d = view;
        this.f124809e = j16;
        this.f124810f = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c52.b bVar = c52.b.f19625a;
        Context context = this.f124808d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c52.b.b(bVar, context, this.f124809e, this.f124810f.f292780d, 0, 8, null);
        return oh5.f0.f319900a;
    }
}
