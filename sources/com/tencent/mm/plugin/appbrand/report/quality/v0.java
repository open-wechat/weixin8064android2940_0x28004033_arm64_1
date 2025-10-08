package com.tencent.mm.plugin.appbrand.report.quality;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.h7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f83282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f83283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f83284f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f83285g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f83286h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(b1 b1Var, h7 h7Var, h0 h0Var, Bitmap bitmap, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f83282d = b1Var;
        this.f83283e = h7Var;
        this.f83284f = h0Var;
        this.f83285g = bitmap;
        this.f83286h = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f83282d, this.f83283e, this.f83284f, this.f83285g, this.f83286h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v0 v0Var = (v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b1.a(this.f83282d, this.f83283e, this.f83284f, this.f83285g, this.f83286h);
        return oh5.f0.f319900a;
    }
}
