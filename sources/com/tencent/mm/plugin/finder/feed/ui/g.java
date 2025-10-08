package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;
import wq4.tz4;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f104308d;

    /* renamed from: e */
    public int f104309e;

    /* renamed from: f */
    public final /* synthetic */ FinderAccountManagent f104310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderAccountManagent finderAccountManagent, Continuation continuation) {
        super(2, continuation);
        this.f104310f = finderAccountManagent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f104310f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        FinderAccountManagent finderAccountManagent;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104309e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f104309e = 1;
            objQ0 = bVar.Q0(2, this);
            if (objQ0 == aVar) {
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
            objQ0 = ((Result) obj).getValue();
        }
        if (Result.m318isSuccessimpl(objQ0)) {
            LinkedList list = ((ic2) objQ0).getList(20);
            kotlin.jvm.internal.o.f(list, "getFinder_list(...)");
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                finderAccountManagent = this.f104310f;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
                FinderContact finderContact = (FinderContact) ((tz4) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, (String) ((oh5.n) finderAccountManagent.f103336g).getValue())) {
                    break;
                }
            }
            tz4 tz4Var = (tz4) next;
            finderAccountManagent.f103335f = tz4Var != null ? (wq4.d1) tz4Var.getCustom(10) : null;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            f fVar = new f(finderAccountManagent, null);
            this.f104308d = objQ0;
            this.f104309e = 2;
            if (kotlinx.coroutines.l.g(f3Var, fVar, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
