package o25;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.d0;
import tw4.e1;
import x25.a0;
import x25.f0;
import x25.h0;
import x25.l0;
import x25.r0;
import x25.s0;
import x25.t0;
import x25.u0;

/* loaded from: classes.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MvvmContactListUI mvvmContactListUI) {
        super(1);
        this.f316096d = mvvmContactListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        ft4.e eVar;
        ft4.e eVar2;
        l0 state = (l0) obj;
        o.g(state, "state");
        f0 f0Var = (f0) state.a(f0.class);
        MvvmContactListUI mvvmContactListUI = this.f316096d;
        if (f0Var != null) {
            mvvmContactListUI.setMMTitle(state.f419604f);
        }
        ft4.d dVar = state.f233567d;
        ft4.e eVar3 = null;
        if (dVar != null && (dVar instanceof r0) && (eVar2 = ((r0) dVar).f233568a) != null && (eVar2 instanceof u0)) {
            u0 u0Var = (u0) eVar2;
            if (u0Var.f419648a == t0.f419642d) {
                if (u0Var.f419649b == s0.f419637e) {
                    String stringExtra = mvvmContactListUI.getIntent().getStringExtra("too_many_member_tip_string");
                    if (stringExtra == null) {
                        stringExtra = mvvmContactListUI.getString(R.string.ifp, Integer.valueOf(state.f419607i));
                    }
                    String str = stringExtra;
                    o.d(str);
                    String stringExtra2 = mvvmContactListUI.getIntent().getStringExtra("too_many_member_tip_ok_string");
                    if (x8.K0(stringExtra2)) {
                        e1.s(mvvmContactListUI.getContext(), str, "", null);
                    } else {
                        e1.D(mvvmContactListUI.getContext(), str, "", stringExtra2, true, c.f316094d);
                    }
                }
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof h0) && (eVar = ((h0) dVar2).f233568a) != null && (eVar instanceof u0)) {
            u0 u0Var2 = (u0) eVar;
            if (u0Var2.f419648a == t0.f419642d) {
                if (u0Var2.f419649b == s0.f419637e) {
                    String stringExtra3 = mvvmContactListUI.getIntent().getStringExtra("too_many_member_tip_string");
                    if (stringExtra3 == null) {
                        stringExtra3 = mvvmContactListUI.getString(R.string.ifp, Integer.valueOf(state.f419607i));
                    }
                    String str2 = stringExtra3;
                    o.d(str2);
                    String stringExtra4 = mvvmContactListUI.getIntent().getStringExtra("too_many_member_tip_ok_string");
                    if (x8.K0(stringExtra4)) {
                        e1.s(mvvmContactListUI.getContext(), str2, "", null);
                    } else {
                        e1.D(mvvmContactListUI.getContext(), str2, "", stringExtra4, true, d.f316095d);
                    }
                }
            }
        }
        x25.c cVar = (x25.c) state.a(x25.c.class);
        if (cVar != null) {
            ft4.e eVar4 = cVar.f233568a;
            LinkedList linkedList = state.f419610o;
            if (eVar4 != null && (eVar4 instanceof x25.d)) {
                if (!((x25.d) eVar4).f419584a && (stateCenter2 = mvvmContactListUI.getStateCenter()) != null) {
                    ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                    stateCenter2.v(new a0(arrayList, -1));
                }
                eVar3 = eVar4;
            }
            if (((x25.d) eVar3) == null && (stateCenter = mvvmContactListUI.getStateCenter()) != null) {
                ArrayList arrayList2 = new ArrayList(d0.q(linkedList, 10));
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    arrayList2.add((String) it5.next());
                }
                stateCenter.v(new a0(arrayList2, -1));
            }
        }
        return oh5.f0.f319900a;
    }
}
