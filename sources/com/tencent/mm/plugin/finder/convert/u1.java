package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f98968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f98969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f98970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var, RecyclerView recyclerView, Continuation continuation) {
        super(2, continuation);
        this.f98969e = y1Var;
        this.f98970f = recyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f98969e, this.f98970f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f98968d;
        y1 y1Var = this.f98969e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.wechat.aff.emoticon.s sVar = y1Var.f99286f;
            gf5.b7 b7Var = gf5.b7.EmoticonDesignerListDataType_IPSet;
            this.f98968d = 1;
            obj = sVar.a(b7Var, false, this);
            if (obj == aVar) {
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
        if (((com.tencent.wechat.aff.emoticon.o) obj) == com.tencent.wechat.aff.emoticon.o.f202723d) {
            ArrayList arrayList = y1Var.f99286f.f202736h;
            int size = y1Var.f99287g.size();
            int size2 = arrayList.size();
            y1Var.f99287g.addAll(arrayList);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t1 t1Var = new t1(this.f98970f, size, size2, null);
            this.f98968d = 2;
            if (kotlinx.coroutines.l.g(f3Var, t1Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
