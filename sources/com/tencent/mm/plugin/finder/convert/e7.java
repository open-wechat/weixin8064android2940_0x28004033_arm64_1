package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderTabSelectedEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class e7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97686d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(c75.s0 s0Var) {
        super(0);
        this.f97686d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        jz jzVar;
        Context context = this.f97686d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((fk2.f3) mVarC).Hb(2, 1, 0, al2VarJ3);
        }
        FinderTabSelectedEvent finderTabSelectedEvent = new FinderTabSelectedEvent();
        finderTabSelectedEvent.f51675g.f213142a = 4;
        finderTabSelectedEvent.e();
        return oh5.f0.f319900a;
    }
}
