package e72;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wk5.n0;
import wq4.g21;
import wq4.v61;
import wq4.w61;

/* loaded from: classes3.dex */
public final class d0 extends d72.b implements d72.e {

    /* renamed from: z */
    public static final s f219520z = new s(null);

    /* renamed from: m */
    public LinkedList f219521m;

    /* renamed from: n */
    public final List f219522n;

    /* renamed from: o */
    public final LinkedList f219523o;

    /* renamed from: p */
    public final LinkedList f219524p;

    /* renamed from: q */
    public final LinkedList f219525q;

    /* renamed from: r */
    public final LinkedList f219526r;

    /* renamed from: s */
    public final LiveMutableData f219527s;

    /* renamed from: t */
    public final LiveMutableData f219528t;

    /* renamed from: u */
    public final oh5.g f219529u;

    /* renamed from: v */
    public final LiveMutableData f219530v;

    /* renamed from: w */
    public final oh5.g f219531w;

    /* renamed from: x */
    public final int f219532x;

    /* renamed from: y */
    public g f219533y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f219522n = ph5.c0.i(14, 20, 15, 22, 10, 11, 21, 16, 7, 19, 12, 17);
        this.f219523o = new LinkedList();
        this.f219524p = new LinkedList();
        this.f219525q = new LinkedList();
        this.f219526r = new LinkedList();
        this.f219527s = new LiveMutableData();
        this.f219528t = new LiveMutableData();
        this.f219529u = oh5.h.a(new w(this));
        this.f219530v = new LiveMutableData();
        this.f219531w = oh5.h.a(new t(this));
        this.f219532x = 4;
    }

    public static final int N3(d0 d0Var) {
        return is4.a.f(d0Var.B3(), R.dimen.db) + (d0Var.I3() ? is4.a.f(d0Var.B3(), R.dimen.cn) : is4.a.f(d0Var.B3(), R.dimen.c9));
    }

    public final String O3(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((o) it.next()).type()));
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                sb6.append(((Number) it5.next()).intValue());
                sb6.append("-");
            }
            String string = sb6.toString();
            if (string != null) {
                return n0.W(string, "-");
            }
        }
        return "";
    }

    public final void P3(String scene, boolean z16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j("LiveVisitorBottomEntranceController", "[calculateFoldedState-" + scene + "], forceRefresh = " + z16, null);
        ld2.u.p(this, null, null, new v(scene, this, z16, null), 3, null);
    }

    public final int Q3() {
        return Math.min(nk.b(B3()).x, nk.b(B3()).y);
    }

    public final boolean R3(int i16) {
        Object next;
        Iterator it = this.f219525q.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((o) next).type() == i16) {
                break;
            }
        }
        return next != null;
    }

    public final void S3(o entrance) {
        kotlin.jvm.internal.o.g(entrance, "entrance");
        LinkedList linkedList = this.f219523o;
        if (linkedList.contains(entrance)) {
            return;
        }
        m2.j("LiveVisitorBottomEntranceController", "registerEntrance = " + entrance, null);
        linkedList.add(entrance);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f219521m = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        P3("onLiveMsg", false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        w61 w61Var;
        LinkedList list;
        super.onLiveStart(v61Var);
        if (v61Var != null && (w61Var = (w61) v61Var.getCustom(85)) != null && (list = w61Var.getList(7)) != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                m2.j("LiveVisitorBottomEntranceController", "priority_list:" + list, null);
                this.f219521m = list;
            }
        }
        P3("onJoinLive", false);
        ah0.v.T(3000L, new b0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        d0 d0Var;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        m2.j("LiveVisitorBottomEntranceController", "onViewMount", null);
        ld0 ld0Var = (ld0) E3(ld0.class);
        boolean z16 = true;
        if (ld0Var != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : ld0Var.K) {
                if ((obj instanceof o) && ((o) obj).u()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                o oVar = next instanceof o ? (o) next : null;
                if (oVar != null && (d0Var = (d0) ld0Var.T0(d0.class)) != null) {
                    d0Var.S3(oVar);
                }
            }
        }
        LinkedList linkedList = this.f219521m;
        if (linkedList != null && !linkedList.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        P3("onViewMount", false);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        m2.j("LiveVisitorBottomEntranceController", "onViewUnmount", null);
        this.f219523o.clear();
        this.f219524p.clear();
        this.f219525q.clear();
        this.f219526r.clear();
        this.f219533y = null;
    }
}
