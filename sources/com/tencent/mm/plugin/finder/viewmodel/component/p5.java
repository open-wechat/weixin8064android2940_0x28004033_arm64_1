package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kv0;

/* loaded from: classes9.dex */
public final class p5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kv0 f127350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s5 f127351e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(kv0 kv0Var, s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f127350d = kv0Var;
        this.f127351e = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p5(this.f127350d, this.f127351e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p5 p5Var = (p5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String username;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderContact finderContact = (FinderContact) this.f127350d.getCustom(1);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        s5 s5Var = this.f127351e;
        s5Var.getIntent().putExtra("finder_username", username);
        k12.b.f285577e.Z(s5Var.getContext(), username);
        qp2.f fVar = s5Var.f127730e;
        if (fVar != null) {
            fVar.b();
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = s5Var.f127729d;
        if (v1Var != null) {
            v1Var.p(true);
        }
        s5Var.F3();
        return oh5.f0.f319900a;
    }
}
