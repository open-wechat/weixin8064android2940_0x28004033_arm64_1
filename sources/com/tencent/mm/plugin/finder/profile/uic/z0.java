package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonFinderProfileIsAuthor;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.d61;

/* loaded from: classes2.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f117537d;

    /* renamed from: e, reason: collision with root package name */
    public int f117538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d61 f117540g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, d61 d61Var, Continuation continuation) {
        super(2, continuation);
        this.f117539f = finderProfileAllLayoutUIC;
        this.f117540g = d61Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f117539f, this.f117540g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int size;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f117538e;
        FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = this.f117539f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            size = finderProfileAllLayoutUIC.G3().size();
            Integer num = (Integer) ((oh5.n) finderProfileAllLayoutUIC.f116502p).getValue();
            int iIntValue = num != null ? num.intValue() : 0;
            com.tencent.wechat.aff.emoticon.s sVar = finderProfileAllLayoutUIC.f116495f;
            sVar.c(iIntValue);
            sVar.f202730b = kotlin.jvm.internal.o.b(finderProfileAllLayoutUIC.getUsername(), (String) ((oh5.n) finderProfileAllLayoutUIC.f116501o).getValue()) || v55.c1.f378898a.g(new RepairerConfigEmoticonFinderProfileIsAuthor()) == 1;
            this.f117537d = size;
            this.f117538e = 1;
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
            size = this.f117537d;
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        y0 y0Var = new y0(finderProfileAllLayoutUIC, this.f117540g, size, null);
        this.f117538e = 2;
        if (kotlinx.coroutines.l.g(f3Var, y0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
