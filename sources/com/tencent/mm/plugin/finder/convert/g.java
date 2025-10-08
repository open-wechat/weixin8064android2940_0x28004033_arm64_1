package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f97814d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f97815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f97816f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f97817g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f97816f = str;
        this.f97817g = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f97816f, this.f97817g, continuation);
        gVar.f97815e = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        ImageView imageView;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f97814d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f97816f;
                ImageView imageView2 = this.f97817g;
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
                f fVar = new f(str, null);
                this.f97815e = imageView2;
                this.f97814d = 1;
                obj = kotlinx.coroutines.l.g(o0Var, fVar, this);
                if (obj == aVar) {
                    return aVar;
                }
                imageView = imageView2;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                imageView = (ImageView) this.f97815e;
                ResultKt.throwOnFailure(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAIGCDraftInfoConvert", "Failed to load image: " + thM314exceptionOrNullimpl, null);
        }
        return f0Var2;
    }
}
