package tz4;

import android.app.Activity;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.tp;
import com.tencent.mm.ui.chatting.viewitems.up;
import com.tencent.mm.ui.chatting.viewitems.vp;
import pp2.ia;

/* loaded from: classes7.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m0 f368525d;

    /* renamed from: e */
    public final /* synthetic */ i8 f368526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(m0 m0Var, i8 i8Var) {
        super(1);
        this.f368525d = m0Var;
        this.f368526e = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m0 m0Var = this.f368525d;
        Activity activityG = m0Var.f192101s.g();
        o55.r rVar = new o55.r(activityG, it.f190748b);
        it.f190754h = rVar;
        i8 i8Var = this.f368526e;
        rVar.L = new tp(m0Var, it, i8Var);
        boolean zM = l73.i.m(i8Var);
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        o55.r rVar2 = it.f190754h;
        rVar2.C = true;
        rVar2.Q = false;
        rVar2.f316751y = new up(m0Var, activityG, it, zIsTeenMode, zM);
        rVar2.f316750x = new vp(m0Var, it, activityG, i8Var);
        return oh5.f0.f319900a;
    }
}
