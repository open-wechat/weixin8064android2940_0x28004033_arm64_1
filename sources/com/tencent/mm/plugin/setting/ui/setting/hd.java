package com.tencent.mm.plugin.setting.ui.setting;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.lm3;
import wq4.mm3;

/* loaded from: classes2.dex */
public final class hd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f151636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(int i16, Continuation continuation) {
        super(2, continuation);
        this.f151637e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hd(this.f151637e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f151636d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            lm3 lm3Var = new lm3();
            lm3Var.f404238d = this.f151637e;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 9461;
            lVar.f66576c = "/cgi-bin/micromsg-bin/HearingAidModeSet";
            lVar.f66574a = lm3Var;
            lVar.f66575b = new mm3();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            this.f151636d = 1;
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidModeCgi", "errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
        return oh5.f0.f319900a;
    }
}
