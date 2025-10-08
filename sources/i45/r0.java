package i45;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.repairer.config.chatting.RepairerConfigStrictDuplicateGroupCheck;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s0 f266937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var) {
        super(1);
        this.f266937d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseMvvmActivity baseMvvmActivityC3;
        ft4.f stateCenter;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.c) state.a(x25.c.class)) != null) {
            HashSet hashSet = new HashSet(x25.n0.f419624a.b(state.f419610o, state.f419609n, false));
            m2.j("MicroMsg.SelectContactCreateChatroomStrictDupUIC", "ClickConfirmMenuAction: " + hashSet, null);
            int size = hashSet.size();
            s0 s0Var = this.f266937d;
            if (size > 1) {
                if (qy1.d.g().c(new RepairerConfigStrictDuplicateGroupCheck()) == 1) {
                    fs2.c cVar = s0Var.f266942g;
                    if (cVar != null) {
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
                        s0Var.f266942g = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    fs2.t tVar = new fs2.t();
                    ((ArrayList) tVar.f233125q).addAll(hashSet);
                    tVar.f233110b = 8;
                    tVar.f233120l = hs2.b.f264699d;
                    tVar.f233122n = (q3) ((oh5.n) s0Var.f266940e).getValue();
                    tVar.f233124p = true;
                    tVar.f233121m = new j0(s0Var, new k0(s0Var, arrayList));
                    s0Var.f266941f = tw4.e1.P(s0Var.getContext(), s0Var.getString(R.string.yv), s0Var.getString(R.string.hq2), true, true, null);
                    s0Var.f266942g = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(11, tVar);
                } else {
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(hashSet, 10));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((String) it.next());
                    }
                    s0Var.I3(arrayList2);
                }
            } else if (hashSet.size() == 1) {
                String str = (String) ph5.n0.U(hashSet);
                if (str != null && (baseMvvmActivityC3 = s0Var.C3()) != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
                    stateCenter.v(new x25.i(str, true, 0L));
                }
            } else {
                m2.e("MicroMsg.SelectContactCreateChatroomStrictDupUIC", "on ClickConfirmMenuAction: memberSet is empty", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
