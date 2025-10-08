package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class wd extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f82116d;

    /* renamed from: e */
    public final /* synthetic */ boolean f82117e;

    /* renamed from: f */
    public final /* synthetic */ p5 f82118f;

    /* renamed from: g */
    public final /* synthetic */ String f82119g;

    /* renamed from: h */
    public final /* synthetic */ long f82120h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(Bitmap bitmap, boolean z16, p5 p5Var, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f82116d = bitmap;
        this.f82117e = z16;
        this.f82118f = p5Var;
        this.f82119g = str;
        this.f82120h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wd(this.f82116d, this.f82117e, this.f82118f, this.f82119g, this.f82120h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((wd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p5 p5Var = this.f82118f;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bitmap bitmap = this.f82116d;
        if (bitmap != null) {
            try {
                if (!this.f82117e) {
                    ViewGroup viewGroupR0 = p5Var.R0();
                    ee.a(viewGroupR0, viewGroupR0, new Canvas(bitmap));
                }
            } finally {
                p5Var.getAppId();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                SystemClock.elapsedRealtime();
            }
        }
        return bitmap;
    }
}
