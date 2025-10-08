package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import wq4.n00;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f192440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f192441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f192442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f192443g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f192444h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pp2.c f192445i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192446m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192447n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f192448o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, long j16, long j17, View view, pp2.c cVar, nx4.c cVar2, com.tencent.mm.storage.i8 i8Var, long j18) {
        super(2);
        this.f192440d = h0Var;
        this.f192441e = h0Var2;
        this.f192442f = j16;
        this.f192443g = j17;
        this.f192444h = view;
        this.f192445i = cVar;
        this.f192446m = cVar2;
        this.f192447n = i8Var;
        this.f192448o = j18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        x xVar = z.f193157a;
        if (intent == null) {
            intent = new Intent();
        }
        String str = (String) this.f192440d.f292782d;
        n00 n00Var = (n00) this.f192441e.f292782d;
        xVar.g(this.f192442f, this.f192443g, this.f192444h, this.f192445i, this.f192446m, this.f192447n, zBooleanValue, this.f192448o, str, n00Var, intent);
        return oh5.f0.f319900a;
    }
}
