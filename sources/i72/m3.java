package i72;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import md2.k4;
import wq4.j35;
import wq4.ns1;
import wq4.th1;
import wq4.v61;
import zd2.c5;

/* loaded from: classes3.dex */
public final class m3 extends d72.b implements h72.c {

    /* renamed from: m */
    public wa2.i0 f267848m;

    /* renamed from: n */
    public aa2.w0 f267849n;

    /* renamed from: o */
    public final oh5.g f267850o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f267850o = oh5.h.a(new h3(this));
    }

    public static final xd2.p N3(m3 m3Var, List list, j35 j35Var, HashMap map) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        m3Var.getClass();
        xd2.p pVar = (xd2.p) map.get(j35Var.getString(0));
        if (pVar == null) {
            String string = j35Var.getString(0);
            th1 th1Var = (th1) j35Var.getCustom(1);
            String headUrl = (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact3.getHeadUrl();
            th1 th1Var2 = (th1) j35Var.getCustom(1);
            String username = (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername();
            th1 th1Var3 = (th1) j35Var.getCustom(1);
            pVar = new xd2.p(string, headUrl, username, (th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getNickname(), j35Var.getInteger(6), j35Var.getString(5), null, false, ((zd2.v0) m3Var.business(zd2.v0.class)).j5(), null, null, 0, 0, false, null, false, 0L, (th1) j35Var.getCustom(1), false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2109537984, null);
            int integer = j35Var.getInteger(2);
            String string2 = j35Var.getString(3);
            if (string2 == null) {
                string2 = "";
            }
            pVar.u(new xd2.a0(integer, string2));
        }
        int integer2 = j35Var.getInteger(2);
        String string3 = j35Var.getString(3);
        pVar.u(new xd2.a0(integer2, string3 != null ? string3 : ""));
        list.add(pVar);
        return pVar;
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        p3 p3VarO3 = O3();
        p3VarO3.getClass();
        LinkedHashMap micViewRect = micInfoData.f296808a;
        kotlin.jvm.internal.o.g(micViewRect, "micViewRect");
        ArrayList arrayList = new ArrayList();
        HashMap map = p3VarO3.f267892c;
        Set<Map.Entry> setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (!micViewRect.containsKey(entry.getKey())) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o3 o3Var = (o3) map.remove((String) it.next());
            if (o3Var != null) {
                kotlinx.coroutines.q2 q2Var = o3Var.f267877c;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                o3Var.f267878d = null;
                com.tencent.mm.sdk.platformtools.m2.j(o3Var.f267876b, "stopCountDown", null);
            }
        }
    }

    public final p3 O3() {
        return (p3) ((oh5.n) this.f267850o).getValue();
    }

    public final void P3() {
        wa2.i0 i0Var = this.f267848m;
        if (i0Var == null || i0Var.f390134a.getVisibility() == 8) {
            return;
        }
        ah0.v.V(new wa2.f0(i0Var));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        HashMap map = O3().f267892c;
        Set setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            o3 o3Var = (o3) ((Map.Entry) it.next()).getValue();
            kotlinx.coroutines.q2 q2Var = o3Var.f267877c;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            o3Var.f267878d = null;
            com.tencent.mm.sdk.platformtools.m2.j(o3Var.f267876b, "stopCountDown", null);
        }
        map.clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        ns1 ns1Var;
        super.onLiveStart(v61Var);
        if (v61Var == null || (ns1Var = (ns1) v61Var.getCustom(4)) == null) {
            return;
        }
        ((c5) business(c5.class)).B3(ns1Var);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        View viewInflate;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewStub viewStub = (ViewStub) pluginLayout.findViewById(R.id.rmx);
        if (viewStub != null) {
            try {
                viewInflate = viewStub.inflate();
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f208500d, "genRootViewByStub fail: 2131306431", null);
            }
        } else {
            viewInflate = null;
        }
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup != null) {
            this.f267848m = new wa2.i0(viewGroup, this);
        }
        if (k4.f304092a.B1()) {
            return;
        }
        this.f267849n = new aa2.w0(B3(), this);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f267848m = null;
        this.f267849n = null;
    }
}
