package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ec extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f106495d;

    /* renamed from: e */
    public final /* synthetic */ jc f106496e;

    /* renamed from: f */
    public final /* synthetic */ TextView f106497f;

    /* renamed from: g */
    public final /* synthetic */ qd2.i0 f106498g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec(jc jcVar, TextView textView, qd2.i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f106496e = jcVar;
        this.f106497f = textView;
        this.f106498g = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ec ecVar = new ec(this.f106496e, this.f106497f, this.f106498g, continuation);
        ecVar.f106495d = obj;
        return ecVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ec ecVar = (ec) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ecVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f106495d;
        uk2.i3 i3Var = uk2.i3.f373753a;
        String strValueOf = String.valueOf(this.f106496e.f107071g);
        TextView textView = this.f106497f;
        qd2.i0 i0Var = this.f106498g;
        LinkedList list = i0Var.f335592v.getList(2);
        String string = i0Var.f335592v.getString(3);
        if (string == null) {
            string = "";
        }
        i3Var.z(strValueOf, x0Var, textView, list, string, true, false, true, (3584 & 256) != 0 ? true : true, (3584 & 512) != 0 ? is4.a.b(textView.getContext(), 16) : 0, (3584 & 1024) != 0 ? ud2.c1.f372194a.j() : 0, (3584 & 2048) != 0 ? Float.valueOf(1.0f) : null, (3584 & 4096) != 0 ? null : null);
        return oh5.f0.f319900a;
    }
}
