package y62;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ad0;
import com.tencent.mm.plugin.finder.live.plugin.bd0;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.yc0;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.g21;
import wq4.l52;
import wq4.pg1;
import wq4.rg1;
import wq4.sg1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class ub extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public boolean f431900m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431901n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.e1 f431902o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(List data) {
        ImageView imageViewJ;
        zk2.r6 r6Var;
        ImageView imageViewJ2;
        View viewI;
        View viewI2;
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.plugin.finder.live.plugin.d dVarP3 = P3();
        if (dVarP3 != null) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                rg1 rg1Var = (rg1) it.next();
                boolean z16 = ((zk2.r6) dVarP3.t1().get(Integer.valueOf(rg1Var.getInteger(0)))) != null;
                d05.u uVar = d05.u.f207372a;
                if (z16) {
                    String string = rg1Var.getString(2);
                    if (string == null || string.length() == 0) {
                        zk2.r6 r6Var2 = (zk2.r6) dVarP3.t1().get(Integer.valueOf(rg1Var.getInteger(0)));
                        if (r6Var2 != null && (viewI2 = r6Var2.i()) != null) {
                            ah0.v.V(new bd0(viewI2, dVarP3.f106299r));
                        }
                    } else {
                        zk2.r6 r6Var3 = (zk2.r6) dVarP3.t1().get(Integer.valueOf(rg1Var.getInteger(0)));
                        if (r6Var3 != null && (viewI = r6Var3.i()) != null) {
                            String string2 = rg1Var.getString(2);
                            if (string2 == null) {
                                string2 = "";
                            }
                            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).M).getValue()).a(new oe2.w(string2, null, 2, null));
                            cVarA.f247285d = new yc0(string2, viewI);
                            cVarA.f();
                        }
                    }
                }
                String string3 = rg1Var.getString(1);
                if (string3 == null || string3.length() == 0) {
                    d72.y yVar = d72.y.f208552a;
                    aj0.c cVar = dVarP3.f106920g;
                    kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
                    int iOrdinal = yVar.c((com.tencent.mm.plugin.finder.live.view.k0) cVar).ordinal();
                    Integer num = (Integer) ((iOrdinal == 1 || iOrdinal == 2) ? dVarP3.f106297p : dVarP3.f106298q).get(Integer.valueOf(rg1Var.getInteger(0)));
                    if (num != null && (r6Var = (zk2.r6) dVarP3.t1().get(Integer.valueOf(rg1Var.getInteger(0)))) != null && (imageViewJ2 = r6Var.j()) != null) {
                        ViewGroup viewGroup = dVarP3.f3734d;
                        Drawable drawable = viewGroup.getContext().getResources().getDrawable(num.intValue());
                        com.tencent.mm.ui.gk.f(drawable, viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
                        imageViewJ2.setImageDrawable(drawable);
                    }
                } else {
                    zk2.r6 r6Var4 = (zk2.r6) dVarP3.t1().get(Integer.valueOf(rg1Var.getInteger(0)));
                    if (r6Var4 != null && (imageViewJ = r6Var4.j()) != null) {
                        String string4 = rg1Var.getString(1);
                        gj0.c cVarA2 = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(string4, f40.f119622f));
                        cVarA2.f247285d = new ad0(string4, imageViewJ);
                        cVarA2.f();
                    }
                }
                ((zd2.v0) dVarP3.P0(zd2.v0.class)).f444120a4.put(Integer.valueOf(rg1Var.getInteger(0)), rg1Var);
                int integer = rg1Var.getInteger(0);
                if (integer == 15) {
                    yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                    yc2.m4 m4Var = yc2.m4.f434147v;
                    String string5 = rg1Var.getString(1);
                    String string6 = rg1Var.getString(2);
                    kotlin.jvm.internal.o.d(p0Var);
                    y00.w0.nf(p0Var, m4Var, "", 0, null, string6, string5, 8, null);
                } else if (integer == 16) {
                    yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
                    yc2.u3 u3Var = yc2.u3.F;
                    String string7 = rg1Var.getString(1);
                    String string8 = rg1Var.getString(2);
                    kotlin.jvm.internal.o.d(p0Var2);
                    yc2.p0.Zb(p0Var2, u3Var, null, null, null, null, null, 0, 0L, null, null, string8, string7, false, null, 13304, null);
                }
            }
        }
    }

    public final void O3(LinkedList linkedList, boolean z16) {
        ArrayList<l52> arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((l52) next).getInteger(0) == 30017) {
                arrayList.add(next);
            }
        }
        for (l52 l52Var : arrayList) {
            sg1 sg1Var = new sg1();
            com.tencent.mm.protobuf.g byteString = l52Var.getByteString(1);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                sg1Var = null;
            } else {
                try {
                    sg1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (sg1Var != null) {
                int i16 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", "deal msg, fromJoinLive: " + z16, null);
                ((zd2.v0) business(zd2.v0.class)).f444130c4 = sg1Var;
                if (!kotlin.jvm.internal.o.b(sg1Var.getString(2), ((zd2.v0) business(zd2.v0.class)).f444146f4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", "ButtonInfo: bg: " + sg1Var.getString(2), null);
                }
                if (!kotlin.jvm.internal.o.b(sg1Var.getString(4), ((zd2.v0) business(zd2.v0.class)).f444152g4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", "ButtonInfo: horizontalLivePortraitBackground: " + sg1Var.getString(4), null);
                }
                LinkedList<rg1> list = sg1Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getButton_infos(...)");
                for (rg1 rg1Var : list) {
                    String str = "iconInfo type: " + rg1Var.getInteger(0) + ", icon: " + rg1Var.getString(1) + ", iconBg: " + rg1Var.getString(2);
                    int i17 = uk.b.f373543a;
                    com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", str, null);
                }
                LinkedList<pg1> list2 = sg1Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getButton_animation_infos(...)");
                for (pg1 pg1Var : list2) {
                    String str2 = "animate type: " + pg1Var.getInteger(1) + ", delay: " + pg1Var.getInteger(3) + ", animate: " + pg1Var.getString(2) + ", is loop: " + pg1Var.getInteger(4) + ", loop interval = " + pg1Var.getInteger(5);
                    int i18 = uk.b.f373543a;
                    com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", str2, null);
                }
                ah0.v.V(new rb(sg1Var, this));
            }
        }
    }

    public final com.tencent.mm.plugin.finder.live.plugin.d P3() {
        d72.y yVar = d72.y.f208552a;
        Object obj = this.f208501e;
        int iOrdinal = yVar.c(obj instanceof ViewGroup ? (ViewGroup) obj : null).ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return (com.tencent.mm.plugin.finder.live.plugin.d) E3(com.tencent.mm.plugin.finder.live.plugin.s3.class);
        }
        if (iOrdinal != 3) {
            return null;
        }
        return (com.tencent.mm.plugin.finder.live.plugin.d) E3(ld0.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(wq4.rg1 r17, java.lang.String r18, kotlin.coroutines.Continuation r19) throws javax.xml.transform.TransformerException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ub.Q3(wq4.rg1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0094 A[Catch: Exception -> 0x0113, TryCatch #0 {Exception -> 0x0113, blocks: (B:5:0x000e, B:8:0x001b, B:10:0x0029, B:16:0x0035, B:18:0x005a, B:19:0x0084, B:36:0x010a, B:22:0x0094, B:24:0x009a, B:26:0x00a8, B:30:0x00b1, B:33:0x00dd), top: B:64:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd A[Catch: Exception -> 0x0113, TRY_LEAVE, TryCatch #0 {Exception -> 0x0113, blocks: (B:5:0x000e, B:8:0x001b, B:10:0x0029, B:16:0x0035, B:18:0x005a, B:19:0x0084, B:36:0x010a, B:22:0x0094, B:24:0x009a, B:26:0x00a8, B:30:0x00b1, B:33:0x00dd), top: B:64:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R3() {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ub.R3():void");
    }

    public final void S3() {
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", "startJob", null);
        kotlinx.coroutines.q2 q2Var = this.f431901n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431901n = ld2.u.p(this, kotlinx.coroutines.p1.f293216c, null, new tb(this, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        LinkedList list;
        if (g21Var == null || (list = g21Var.getList(15)) == null) {
            return;
        }
        O3(list, false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        LinkedList list;
        if (v61Var == null || (list = v61Var.getList(9)) == null) {
            return;
        }
        O3(list, true);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        for (Map.Entry entry : ((zd2.v0) business(zd2.v0.class)).f444125b4.entrySet()) {
            pg1 pg1Var = (pg1) ((oh5.l) entry.getValue()).f319907d;
            Object obj = ((oh5.l) entry.getValue()).f319908e;
            com.tencent.mm.plugin.finder.live.plugin.d dVarP3 = P3();
            if (dVarP3 != null) {
                dVarP3.y1(pg1Var, obj, false);
            }
        }
        S3();
        R3();
        ConcurrentHashMap concurrentHashMap = ((zd2.v0) business(zd2.v0.class)).f444120a4;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((rg1) ((Map.Entry) it.next()).getValue());
        }
        N3(arrayList);
    }
}
