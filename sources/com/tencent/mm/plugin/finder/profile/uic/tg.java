package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonFinderProfileIsAuthor;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f117360d;

    /* renamed from: e, reason: collision with root package name */
    public int f117361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(FinderProfileTabUIC finderProfileTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f117362f = finderProfileTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tg(this.f117362f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.wechat.aff.emoticon.s sVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f117361e;
        FinderProfileTabUIC finderProfileTabUIC = this.f117362f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AppCompatActivity activity = finderProfileTabUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            sVar = ((FinderProfileAllLayoutUIC) d05.z.f207384a.a(activity).a(FinderProfileAllLayoutUIC.class)).f116495f;
            sVar.c(finderProfileTabUIC.A);
            sVar.f202730b = kotlin.jvm.internal.o.b(finderProfileTabUIC.C, finderProfileTabUIC.t4()) || v55.c1.f378898a.g(new RepairerConfigEmoticonFinderProfileIsAuthor()) == 1;
            this.f117360d = sVar;
            this.f117361e = 1;
            if (sVar.e(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            sVar = (com.tencent.wechat.aff.emoticon.s) this.f117360d;
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        sg sgVar = new sg(sVar, finderProfileTabUIC, null);
        this.f117360d = null;
        this.f117361e = 2;
        if (kotlinx.coroutines.l.g(f3Var, sgVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
