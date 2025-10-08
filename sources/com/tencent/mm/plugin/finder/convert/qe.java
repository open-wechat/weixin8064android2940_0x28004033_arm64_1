package com.tencent.mm.plugin.finder.convert;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes.dex */
public final class qe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f98639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe f98640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98641f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98642g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ al2 f98643h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(xe xeVar, c75.s0 s0Var, sf2.f1 f1Var, al2 al2Var, Continuation continuation) {
        super(2, continuation);
        this.f98640e = xeVar;
        this.f98641f = s0Var;
        this.f98642g = f1Var;
        this.f98643h = al2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qe(this.f98640e, this.f98641f, this.f98642g, this.f98643h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f98639d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x52.nl nlVar = x52.nl.f420402a;
            long jIntValue = ((Number) x52.nl.f420462h3.p()).intValue();
            this.f98639d = 1;
            if (kotlinx.coroutines.j1.b(jIntValue, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        xe xeVar = this.f98640e;
        c75.s0 s0Var = this.f98641f;
        sf2.f1 f1Var = this.f98642g;
        xeVar.E(s0Var, f1Var, true);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.r1 r1Var = yc2.r1.f434466v2;
        oh5.l[] lVarArr = new oh5.l[2];
        jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
        if (liveInfo == null || (string = new Long(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("button_status", "2");
        HashMap mapH = ph5.c1.h(lVarArr);
        al2 al2Var = this.f98643h;
        pp2.qa.w4(qaVar, r1Var, mapH, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? new Integer(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        return oh5.f0.f319900a;
    }
}
