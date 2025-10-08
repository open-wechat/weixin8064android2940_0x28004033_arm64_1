package cc2;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k21;
import wq4.sv1;

/* loaded from: classes.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f22810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f22812f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(m82.h hVar, Continuation continuation, String str, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f22810d = hVar;
        this.f22811e = str;
        this.f22812f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f22810d, continuation, this.f22811e, this.f22812f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z1 z1Var = (z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k21 k21Var = (k21) ((m82.i) this.f22810d).f303345b;
        StringBuilder sb6 = new StringBuilder("getLiveNotice: cgi success, source=");
        sb6.append(this.f22811e);
        sb6.append("\uff0c noticeSize=");
        sv1 sv1Var = (sv1) k21Var.getCustom(4);
        sb6.append((sv1Var == null || (list = sv1Var.getList(0)) == null) ? null : new Integer(list.size()));
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", sb6.toString(), null);
        this.f22812f.f292782d = k21Var;
        return oh5.f0.f319900a;
    }
}
