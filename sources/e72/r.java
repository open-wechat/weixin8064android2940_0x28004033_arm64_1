package e72;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wk5.n0;
import wq4.v61;

/* loaded from: classes3.dex */
public final class r extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f219543m;

    /* renamed from: n, reason: collision with root package name */
    public final int f219544n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f219545o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f219546p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f219547q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f219548r;

    /* renamed from: s, reason: collision with root package name */
    public final List f219549s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f219543m = "LiveAnchorBottomEntranceController";
        this.f219544n = 4;
        this.f219545o = new LinkedList();
        this.f219546p = new LinkedList();
        this.f219547q = new LinkedList();
        this.f219548r = new LinkedList();
        this.f219549s = ph5.c0.i(12, 5, 21, 18, 10, 11, 16, 6, 8);
    }

    public static void O3(r rVar, String scene, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        rVar.getClass();
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j(rVar.f219543m, "[calculateFoldedState-" + scene + "], forceRefresh = " + z16, null);
        ld2.u.d(rVar, null, null, new p(rVar, scene, z16, null), 3, null);
    }

    public final String N3(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((h) it.next()).type()));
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

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveMsg(wq4.g21 r4) {
        /*
            r3 = this;
            super.onLiveMsg(r4)
            ei0.v0 r4 = r3.D3()
            r0 = 0
            if (r4 == 0) goto L16
            vh0.p r4 = r4.D
            if (r4 == 0) goto L16
            boolean r4 = r4.f()
            r1 = 1
            if (r4 != r1) goto L16
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 == 0) goto L1a
            return
        L1a:
            r4 = 2
            r1 = 0
            java.lang.String r2 = "onLiveMsg"
            O3(r3, r2, r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e72.r.onLiveMsg(wq4.g21):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        O3(this, "onLiveStart", false, 2, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f219545o.clear();
        this.f219546p.clear();
        this.f219547q.clear();
        this.f219548r.clear();
    }
}
