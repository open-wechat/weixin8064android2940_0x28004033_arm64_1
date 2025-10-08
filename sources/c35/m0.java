package c35;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s0 f19408d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(s0 s0Var) {
        super(1);
        this.f19408d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        LinkedList linkedList = state.f419610o;
        s0 s0Var = this.f19408d;
        if (dVar != null && (dVar instanceof x25.c)) {
            s0.J3(s0Var, 1, linkedList.size());
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.a)) {
            s0.J3(s0Var, 0, linkedList.size());
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.z)) {
            x25.z zVar = (x25.z) dVar3;
            int i16 = s0Var.f19436h;
            int i17 = zVar.f419664b;
            s0Var.f19436h = i16 + i17;
            ArrayList arrayList = s0Var.f19440o;
            int i18 = zVar.f419665c;
            arrayList.add(s0.I3(s0Var, 2, i17, i18));
            m2.j("MicroMsg.Mvvm.SelectContactReportUIC", "onCreate: SelectChatroomCountAction:count:" + zVar.f419664b + " userNameCount:" + i18, null);
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.p0)) {
            x25.p0 p0Var = (x25.p0) dVar4;
            int i19 = s0Var.f19436h;
            int i26 = p0Var.f419628b;
            s0Var.f19436h = i19 + i26;
            ArrayList arrayList2 = s0Var.f19440o;
            int i27 = p0Var.f419629c;
            arrayList2.add(s0.I3(s0Var, 3, i26, i27));
            m2.j("MicroMsg.Mvvm.SelectContactReportUIC", "onCreate: SelectLabelCountAction:count:" + p0Var.f419628b + " userNameCount:" + i27, null);
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.w0)) {
            s0Var.f19438m++;
            m2.j("MicroMsg.Mvvm.SelectContactReportUIC", "onCreate: UnSelectUserActionFromFooterView " + ((x25.w0) dVar5).f419656b, null);
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof x25.k)) {
            s0Var.f19437i = true;
        }
        if (dVar6 != null && (dVar6 instanceof x25.x0)) {
            s0Var.f19439n += ((x25.x0) dVar6).f419661b;
        }
        return oh5.f0.f319900a;
    }
}
