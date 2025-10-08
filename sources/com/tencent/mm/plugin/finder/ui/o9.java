package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;
import wq4.tz4;

/* loaded from: classes9.dex */
public final class o9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic2 f121881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderModifyNameUI f121882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(ic2 ic2Var, FinderModifyNameUI finderModifyNameUI, Continuation continuation) {
        super(2, continuation);
        this.f121881d = ic2Var;
        this.f121882e = finderModifyNameUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o9(this.f121881d, this.f121882e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o9 o9Var = (o9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderModifyNameUI finderModifyNameUI;
        Object next;
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ic2 ic2Var = this.f121881d;
        LinkedList list = ic2Var.getList(20);
        kotlin.jvm.internal.o.f(list, "getFinder_list(...)");
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            finderModifyNameUI = this.f121882e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            FinderContact finderContact = (FinderContact) ((tz4) next).getCustom(1);
            String username = finderContact != null ? finderContact.getUsername() : null;
            b32.s1 s1Var = finderModifyNameUI.D;
            if (kotlin.jvm.internal.o.b(username, s1Var != null ? s1Var.field_username : null)) {
                break;
            }
        }
        tz4 tz4Var = (tz4) next;
        if (tz4Var != null && (string = tz4Var.getString(19)) != null) {
            if (!(finderModifyNameUI.E == 1)) {
                string = null;
            }
            if (string != null) {
                FinderModifyNameUI.M = string;
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NICKNAME_MODIFY_WORD_STRING_SYNC, string);
            }
        }
        if (ic2Var.getInteger(6) > 0) {
            String str = FinderModifyNameUI.M;
            FinderModifyNameUI.N = ic2Var.getInteger(6);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_NICKNAME_MODIFY_LIMIT_LENGTH_INT_SYNC, new Integer(ic2Var.getInteger(6)));
        }
        if (ic2Var.getInteger(4) > 0) {
            finderModifyNameUI.G = ic2Var.getInteger(4);
        }
        String string2 = tz4Var != null ? tz4Var.getString(13) : null;
        if (string2 == null) {
            string2 = "";
        }
        finderModifyNameUI.B = string2;
        finderModifyNameUI.W6();
        return oh5.f0.f319900a;
    }
}
