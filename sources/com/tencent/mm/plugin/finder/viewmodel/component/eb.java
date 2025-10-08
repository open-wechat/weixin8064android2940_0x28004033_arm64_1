package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class eb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f126222e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(FinderEmojiListUIC finderEmojiListUIC, Continuation continuation) {
        super(2, continuation);
        this.f126222e = finderEmojiListUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new eb(this.f126222e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((eb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126221d;
        FinderEmojiListUIC finderEmojiListUIC = this.f126222e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            finderEmojiListUIC.B.d(finderEmojiListUIC.C3());
            com.tencent.wechat.aff.emoticon.i iVar = finderEmojiListUIC.B;
            iVar.f202715f = false;
            this.f126221d = 1;
            if (iVar.a(false, this) == aVar) {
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
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        db dbVar = new db(finderEmojiListUIC, null);
        this.f126221d = 2;
        if (kotlinx.coroutines.l.g(f3Var, dbVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
