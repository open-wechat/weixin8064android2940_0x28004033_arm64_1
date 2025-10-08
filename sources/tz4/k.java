package tz4;

import android.app.Activity;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.mp;
import com.tencent.mm.ui.chatting.viewitems.np;
import com.tencent.mm.ui.chatting.viewitems.op;
import pp2.ia;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f368470d;

    /* renamed from: e */
    public final /* synthetic */ i8 f368471e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u uVar, i8 i8Var) {
        super(1);
        this.f368470d = uVar;
        this.f368471e = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u uVar = this.f368470d;
        Activity activityG = uVar.f191522s.g();
        o55.r rVar = new o55.r(activityG, it.f190748b);
        it.f190754h = rVar;
        i8 i8Var = this.f368471e;
        rVar.L = new mp(uVar, it, i8Var);
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        boolean zM = l73.i.m(i8Var);
        o55.r rVar2 = it.f190754h;
        rVar2.C = true;
        rVar2.Q = false;
        rVar2.f316751y = new np(uVar, activityG, it, zIsTeenMode, zM);
        rVar2.f316750x = new op(uVar, it, activityG, i8Var);
        return oh5.f0.f319900a;
    }
}
