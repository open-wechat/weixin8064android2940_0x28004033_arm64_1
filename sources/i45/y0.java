package i45;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z0 f266959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var) {
        super(1);
        this.f266959d = z0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f stateCenter;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (((x25.c) state.a(x25.c.class)) != null) {
            HashSet hashSet = new HashSet(x25.n0.f419624a.b(state.f419610o, state.f419609n, false));
            int size = hashSet.size();
            boolean z16 = true;
            z0 z0Var = this.f266959d;
            if (size > 1) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                z0Var.getClass();
                if (!z0Var.f266962d) {
                    z0Var.f266962d = true;
                    boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("MMDirectCreateAssociateChatRoomSwitch", 0) == 1;
                    if (!z17) {
                        Iterator it5 = arrayList.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            if (d3.d4((String) it5.next())) {
                                z16 = false;
                                break;
                            }
                        }
                    }
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (z17 || z16) {
                        com.tencent.mm.roomsdk.model.factory.a aVarL = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@chatroom").l("", arrayList);
                        kotlin.jvm.internal.o.f(aVarL, "createRoom(...)");
                        h0Var.f292782d = aVarL;
                    } else if (h5.f()) {
                        com.tencent.mm.roomsdk.model.factory.a aVarL2 = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa("@im.chatroom").l("", arrayList);
                        kotlin.jvm.internal.o.f(aVarL2, "createRoom(...)");
                        h0Var.f292782d = aVarL2;
                    } else {
                        tw4.e1.s(z0Var.getActivity(), z0Var.getActivity().getString(R.string.j3w), "", null);
                        z0Var.f266962d = false;
                    }
                    ((com.tencent.mm.roomsdk.model.factory.a) h0Var.f292782d).f181771d = new t0(h0Var, z0Var);
                    ((com.tencent.mm.roomsdk.model.factory.a) h0Var.f292782d).c(z0Var.getActivity(), z0Var.getString(R.string.yv), z0Var.getString(R.string.gb2), true, true, new u0(z0Var, h0Var));
                }
            } else {
                BaseMvvmActivity baseMvvmActivityC3 = z0Var.C3();
                if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(hashSet, 10));
                    Iterator it6 = hashSet.iterator();
                    while (it6.hasNext()) {
                        arrayList2.add((String) it6.next());
                    }
                    stateCenter.v(new x25.a0(arrayList2, -1));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
