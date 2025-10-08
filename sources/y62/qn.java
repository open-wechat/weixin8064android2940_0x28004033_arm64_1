package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveModeItemView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.hu1;
import wq4.k47;
import wq4.ny2;

/* loaded from: classes3.dex */
public final class qn extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431549m;

    /* renamed from: n, reason: collision with root package name */
    public View f431550n;

    /* renamed from: o, reason: collision with root package name */
    public FinderLiveModeItemView f431551o;

    /* renamed from: p, reason: collision with root package name */
    public FinderLiveModeItemView f431552p;

    /* renamed from: q, reason: collision with root package name */
    public FinderLiveModeItemView f431553q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f431554r;

    /* renamed from: s, reason: collision with root package name */
    public di5.a f431555s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.lr f431556t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.ep f431557u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f431558v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431549m = "LivePostModeController";
        this.f431558v = new HashMap();
    }

    public static final void N3(qn qnVar) {
        byte[] byteArray;
        qnVar.getClass();
        hu1 hu1Var = new hu1();
        hu1Var.set(0, 3);
        ny2 ny2Var = new ny2();
        ny2 ny2Var2 = ((zd2.z0) qnVar.business(zd2.z0.class)).f444379z;
        if (ny2Var2 != null && (byteArray = ny2Var2.toByteArray()) != null) {
            ny2Var.parseFrom(byteArray);
        }
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).i(hu1Var);
        ((zd2.g2) qnVar.business(zd2.g2.class)).A3(ny2Var);
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444365i).i(ny2Var);
        zd2.l1 l1Var = (zd2.l1) qb2.nc.f334681a.i(zd2.l1.class);
        if (l1Var != null) {
            l1Var.E3(hu1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void O3(y62.qn r7) {
        /*
            r7.getClass()
            md2.k4 r0 = md2.k4.f304092a
            java.lang.Class<zd2.z0> r1 = zd2.z0.class
            androidx.lifecycle.c1 r2 = r7.business(r1)
            zd2.z0 r2 = (zd2.z0) r2
            kotlinx.coroutines.flow.i2 r2 = r2.f444362f
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r2 = r2.getValue()
            wq4.hu1 r2 = (wq4.hu1) r2
            boolean r0 = r0.T1(r2)
            java.lang.String r2 = r7.f431549m
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L83
            androidx.lifecycle.c1 r7 = r7.business(r1)
            zd2.z0 r7 = (zd2.z0) r7
            kotlinx.coroutines.flow.i2 r7 = r7.f444365i
            kotlinx.coroutines.flow.g3 r7 = (kotlinx.coroutines.flow.g3) r7
            java.lang.Object r7 = r7.getValue()
            wq4.ny2 r7 = (wq4.ny2) r7
            r0 = 1
            if (r7 == 0) goto L73
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r0)
            wq4.zw2 r7 = (wq4.zw2) r7
            if (r7 == 0) goto L73
            r1 = 19
            java.util.LinkedList r7 = r7.getList(r1)
            if (r7 == 0) goto L73
            java.util.Iterator r7 = r7.iterator()
        L48:
            boolean r1 = r7.hasNext()
            r5 = 3
            if (r1 == 0) goto L65
            java.lang.Object r1 = r7.next()
            r6 = r1
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 != 0) goto L59
            goto L61
        L59:
            int r6 = r6.intValue()
            if (r6 != r5) goto L61
            r6 = r0
            goto L62
        L61:
            r6 = r4
        L62:
            if (r6 == 0) goto L48
            goto L66
        L65:
            r1 = r3
        L66:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L6b
            goto L73
        L6b:
            int r7 = r1.intValue()
            if (r7 != r5) goto L73
            r7 = r0
            goto L74
        L73:
            r7 = r4
        L74:
            if (r7 == 0) goto L83
            java.lang.String r7 = "#modBlockPushingByScreenCastGame block=true"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            ei0.v0 r7 = qb2.nc.f334685c
            if (r7 != 0) goto L80
            goto L8f
        L80:
            r7.f221516y1 = r0
            goto L8f
        L83:
            java.lang.String r7 = "#modBlockPushingByScreenCastGame block=false"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            ei0.v0 r7 = qb2.nc.f334685c
            if (r7 != 0) goto L8d
            goto L8f
        L8d:
            r7.f221516y1 = r4
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.qn.O3(y62.qn):void");
    }

    public final void P3(Integer num) {
        hu1 hu1Var = new hu1();
        hu1Var.set(0, 2);
        hu1Var.set(1, Integer.valueOf(num != null ? num.intValue() : ((zd2.z0) business(zd2.z0.class)).E3()));
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444362f).i(hu1Var);
        zd2.l1 l1Var = (zd2.l1) qb2.nc.f334681a.i(zd2.l1.class);
        if (l1Var != null) {
            l1Var.E3(hu1Var);
        }
    }

    public final void Q3() {
        oh5.f0 f0Var;
        th0.q liveCore;
        xb xbVar = (xb) controller(xb.class);
        if (xbVar != null) {
            xbVar.O3();
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = k0Var instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) k0Var : null;
        if (t1Var == null || (liveCore = t1Var.getLiveCore()) == null) {
            f0Var = null;
        } else {
            th0.q.Z0(liveCore, null, false, 2, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLivePostUIC", "Orientatio reset blend but pluginLayout:" + qb2.nc.f334687d + " get liveCore fail!", null);
        }
    }

    public final void R3(LinkedList linkedList) throws JSONException {
        View view;
        oh5.f0 f0Var = null;
        if (linkedList != null) {
            View view2 = this.f431550n;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePostModeController", "initAllItemView", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LivePostModeController", "initAllItemView", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderLiveModeItemView finderLiveModeItemView = this.f431551o;
            if (finderLiveModeItemView != null) {
                S3(finderLiveModeItemView, k47.FinderLiveMode_Video, linkedList);
            }
            FinderLiveModeItemView finderLiveModeItemView2 = this.f431552p;
            if (finderLiveModeItemView2 != null) {
                S3(finderLiveModeItemView2, k47.FinderLiveMode_Voice, linkedList);
            }
            FinderLiveModeItemView finderLiveModeItemView3 = this.f431553q;
            if (finderLiveModeItemView3 != null) {
                S3(finderLiveModeItemView3, k47.FinderLiveMode_Game, linkedList);
            }
            FinderLiveModeItemView finderLiveModeItemView4 = this.f431551o;
            if (finderLiveModeItemView4 != null) {
                finderLiveModeItemView4.setOnClickListener(new an(this, linkedList));
            }
            FinderLiveModeItemView finderLiveModeItemView5 = this.f431552p;
            if (finderLiveModeItemView5 != null && finderLiveModeItemView5.getVisibility() == 0) {
                FinderLiveModeItemView finderLiveModeItemView6 = this.f431552p;
                View redDotView = finderLiveModeItemView6 != null ? finderLiveModeItemView6.getRedDotView() : null;
                if (redDotView != null) {
                    xc2.e eVar = xc2.e.f422337a;
                    Object objB3 = B3();
                    xc2.e.l(eVar, objB3 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) objB3 : null, "startlive.mode.audio", redDotView, null, null, 24, null);
                    if (kotlin.jvm.internal.o.b("startlive.mode.audio", "startlive.mode.audio")) {
                        HashMap map = this.f431558v;
                        Object obj = map.get("startlive.mode.audio");
                        Boolean bool = Boolean.TRUE;
                        if (!kotlin.jvm.internal.o.b(obj, bool)) {
                            map.put("startlive.mode.audio", bool);
                            dz0.ra raVar = (dz0.ra) bv4.n0.c(dz0.ra.class);
                            yc2.a1 a1Var = yc2.a1.f433727e;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type", 1);
                            jSONObject.put(oa.b.SOURCE, 5);
                            jSONObject.put("ref_source", ((zd2.v0) business(zd2.v0.class)).f444203q1);
                            ((f12.d1) raVar).da("startlive.mode.audio", 60L, jSONObject);
                        }
                    }
                    eVar.j("startlive.mode.audio", true);
                }
            }
            FinderLiveModeItemView finderLiveModeItemView7 = this.f431552p;
            if (finderLiveModeItemView7 != null) {
                finderLiveModeItemView7.setOnClickListener(new cn(linkedList, this));
            }
            FinderLiveModeItemView finderLiveModeItemView8 = this.f431553q;
            if (finderLiveModeItemView8 != null) {
                finderLiveModeItemView8.setOnClickListener(new en(this));
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var != null || (view = this.f431550n) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePostModeController", "initAllItemView", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LivePostModeController", "initAllItemView", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S3(FinderLiveModeItemView finderLiveModeItemView, k47 k47Var, LinkedList linkedList) {
        if (!((zd2.l1) business(zd2.l1.class)).A3(k47Var, linkedList)) {
            finderLiveModeItemView.setVisibility(8);
        } else {
            finderLiveModeItemView.setVisibility(0);
            finderLiveModeItemView.setModeUnSelected(k47Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (this.f431556t == null) {
            this.f431556t = new com.tencent.mm.plugin.finder.live.widget.lr(B3());
        }
        if (this.f431557u == null) {
            this.f431557u = new com.tencent.mm.plugin.finder.live.widget.ep(B3());
        }
        ld2.u.p(this, null, null, new kn(this, null), 3, null);
        ld2.u.p(this, null, null, new mn(this, null), 3, null);
        ld2.u.p(this, null, null, new on(this, null), 3, null);
        ah0.v.T(500L, new pn(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f431556t = null;
        this.f431557u = null;
        this.f431550n = null;
        this.f431551o = null;
        this.f431552p = null;
        this.f431553q = null;
    }
}
