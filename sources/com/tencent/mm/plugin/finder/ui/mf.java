package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;
import wq4.r14;
import wq4.tz4;

/* loaded from: classes9.dex */
public final class mf extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121828d;

    /* renamed from: e */
    public int f121829e;

    /* renamed from: f */
    public final /* synthetic */ FinderSettingInfoUI f121830f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(FinderSettingInfoUI finderSettingInfoUI, Continuation continuation) {
        super(2, continuation);
        this.f121830f = finderSettingInfoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mf(this.f121830f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objQ0;
        FinderSettingInfoUI finderSettingInfoUI;
        Object next;
        Object next2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f121829e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k12.b bVar = k12.b.f285577e;
            this.f121829e = 1;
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
            ic2 ic2Var = (ic2) objQ0;
            r14 r14Var = new r14();
            LinkedList list = ic2Var.getList(20);
            kotlin.jvm.internal.o.f(list, "getFinder_list(...)");
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                finderSettingInfoUI = this.f121830f;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
                FinderContact finderContact = (FinderContact) ((tz4) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(finderContact != null ? finderContact.getUsername() : null, finderSettingInfoUI.f121082e)) {
                    break;
                }
            }
            tz4 tz4Var = (tz4) next;
            byte[] byteArray = tz4Var != null ? tz4Var.toByteArray() : null;
            if (byteArray != null) {
                try {
                    r14Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            finderSettingInfoUI.f121084g = r14Var;
            LinkedList list2 = ic2Var.getList(20);
            kotlin.jvm.internal.o.f(list2, "getFinder_list(...)");
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                FinderContact finderContact2 = (FinderContact) ((tz4) next2).getCustom(1);
                if (kotlin.jvm.internal.o.b(finderContact2 != null ? finderContact2.getUsername() : null, finderSettingInfoUI.f121082e)) {
                    break;
                }
            }
            tz4 tz4Var2 = (tz4) next2;
            finderSettingInfoUI.f121085h = tz4Var2 != null ? (wq4.d1) tz4Var2.getCustom(10) : null;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            lf lfVar = new lf(finderSettingInfoUI, null);
            this.f121828d = objQ0;
            this.f121829e = 2;
            if (kotlinx.coroutines.l.g(f3Var, lfVar, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
