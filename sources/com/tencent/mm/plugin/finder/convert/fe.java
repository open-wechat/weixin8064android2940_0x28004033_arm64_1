package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f97771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe f97773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f97774g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97775h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Integer f97776i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f97777m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(BaseFinderFeed baseFinderFeed, xe xeVar, long j16, c75.s0 s0Var, Integer num, String str, Continuation continuation) {
        super(2, continuation);
        this.f97772e = baseFinderFeed;
        this.f97773f = xeVar;
        this.f97774g = j16;
        this.f97775h = s0Var;
        this.f97776i = num;
        this.f97777m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fe(this.f97772e, this.f97773f, this.f97774g, this.f97775h, this.f97776i, this.f97777m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f97771d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        xe xeVar = this.f97773f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseFinderFeed baseFinderFeed = this.f97772e;
            sf2.f1 f1Var = baseFinderFeed instanceof sf2.f1 ? (sf2.f1) baseFinderFeed : null;
            if (f1Var != null && f1Var.f355339g) {
                return f0Var;
            }
            this.f97771d = 1;
            if (xe.G1(xeVar, this.f97774g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = xe.f99248x0;
        xeVar.getClass();
        c75.s0 s0Var = this.f97775h;
        if (s0Var != null) {
            Integer num = this.f97776i;
            Context context = s0Var.f20431e;
            if (num != null && num.intValue() == 2) {
                string = context.getResources().getString(R.string.dcj);
            } else {
                string = this.f97777m;
                if (string == null || string.length() == 0) {
                    string = context.getResources().getString(R.string.dcj);
                }
            }
            kotlin.jvm.internal.o.d(string);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "handleLiveStatusToast, wording: ".concat(string), null);
            tw4.u7.m(context, string);
        }
        return f0Var;
    }
}
