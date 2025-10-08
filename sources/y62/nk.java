package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.a04;
import wq4.ak1;
import wq4.al2;
import wq4.ej1;
import wq4.g21;
import wq4.hj0;
import wq4.i47;
import wq4.od1;
import wq4.rd2;
import wq4.se2;
import wq4.uy1;
import wq4.v61;
import wq4.vy1;
import wq4.w61;
import wq4.w75;
import wq4.wy1;
import wq4.x56;
import wq4.xa1;
import wq4.xy1;
import wq4.y56;
import wq4.zd2;

/* loaded from: classes.dex */
public final class nk extends hb implements c8 {
    public long A;
    public boolean B;
    public int C;
    public boolean D;
    public wy1 E;
    public g92.d F;
    public boolean G;
    public ak1 H;
    public se2 I;

    /* renamed from: J, reason: collision with root package name */
    public LinkedList f431341J;

    /* renamed from: p, reason: collision with root package name */
    public final String f431342p;

    /* renamed from: q, reason: collision with root package name */
    public final int f431343q;

    /* renamed from: r, reason: collision with root package name */
    public final long f431344r;

    /* renamed from: s, reason: collision with root package name */
    public final long f431345s;

    /* renamed from: t, reason: collision with root package name */
    public long f431346t;

    /* renamed from: u, reason: collision with root package name */
    public final LiveMutableData f431347u;

    /* renamed from: v, reason: collision with root package name */
    public final LiveMutableData f431348v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.lifecycle.j0 f431349w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431350x;

    /* renamed from: y, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431351y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.yk f431352z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431342p = "LiveLikeRecommendController";
        this.f431343q = 20000;
        this.f431344r = 5000L;
        this.f431345s = 1000L;
        this.f431347u = new LiveMutableData();
        this.f431348v = new LiveMutableData();
        this.f431349w = new androidx.lifecycle.j0();
        this.A = 5000L;
        this.f431341J = new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Y3(y62.nk r8) {
        /*
            r8.d4()
            com.tencent.mm.plugin.finder.live.view.kc r0 = r8.f208501e
            boolean r1 = r0 instanceof android.widget.RelativeLayout
            r2 = 0
            if (r1 == 0) goto Ld
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            goto Le
        Ld:
            r0 = r2
        Le:
            if (r0 == 0) goto La2
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r8 = r8.business(r1)
            zd2.v0 r8 = (zd2.v0) r8
            com.tencent.mm.protocal.protobuf.FinderObject r8 = r8.f444180m
            java.lang.Class<pp2.w5> r1 = pp2.w5.class
            bv4.m r1 = bv4.n0.c(r1)
            if (r8 == 0) goto La2
            if (r1 == 0) goto La2
            pp2.w5 r1 = (pp2.w5) r1
            pp2.v5 r3 = new pp2.v5
            r3.<init>()
            r4 = 0
            r3.f329600a = r4
            r5 = 1
            r3.f329601b = r5
            r8.getObjectType()
            r3.f329602c = r4
            boolean r6 = com.tencent.mm.ui.oj.C()
            r6 = r6 ^ r5
            r3.f329603d = r6
            r3.f329604e = r4
            r3.f329605f = r4
            r3.f329607h = r8
            y62.kk r6 = y62.kk.f431123d
            jk2.m0 r1 = (jk2.m0) r1
            java.lang.String r7 = "playLikeFloatPagView"
            android.view.View r7 = r0.findViewWithTag(r7)
            if (r7 != 0) goto L8d
            r1.vb(r8)
            wq4.zd2 r8 = r8.getObject_extend()
            if (r8 == 0) goto L95
            r7 = 27
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r7)
            wq4.rd2 r8 = (wq4.rd2) r8
            if (r8 == 0) goto L95
            r7 = 2
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r7)
            wq4.qd2 r8 = (wq4.qd2) r8
            if (r8 == 0) goto L95
            java.lang.String r8 = r8.getString(r4)
            if (r8 == 0) goto L95
            int r7 = r8.length()
            if (r7 <= 0) goto L79
            r7 = r5
            goto L7a
        L79:
            r7 = r4
        L7a:
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            r8 = r2
        L7e:
            if (r8 == 0) goto L95
            dl2.c0 r7 = dl2.c0.f214813a
            wq4.pd2 r8 = r7.c(r8)
            if (r8 != 0) goto L89
            goto L95
        L89:
            r1.Ta(r0, r8, r2, r3)
            goto L94
        L8d:
            java.lang.String r8 = "Finder.DynamicIconResService"
            java.lang.String r4 = "Animation is not finish!"
            com.tencent.mm.sdk.platformtools.m2.s(r8, r4, r2)
        L94:
            r4 = r5
        L95:
            if (r4 != 0) goto L9f
            jk2.o r8 = new jk2.o
            r8.<init>(r3, r1, r6)
            r1.Ca(r0, r3, r8)
        L9f:
            r6.invoke(r2)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nk.Y3(y62.nk):void");
    }

    @Override // y62.c8
    public void R2() {
        a4("autoDismiss", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a4(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[dismissBubble] scene = "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ", onViewUnMount = "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r4.f431342p
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            androidx.lifecycle.j0 r0 = r4.f431349w
            r1 = 1
            if (r6 == 0) goto L3a
            android.view.View r6 = r4.S3(r4)
            r3 = 0
            if (r6 == 0) goto L2f
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L2f
            r3 = r1
        L2f:
            if (r3 != 0) goto L32
            goto L3a
        L32:
            java.lang.Object r6 = r0.getValue()
            r0.setValue(r6)
            goto L3d
        L3a:
            r0.setValue(r2)
        L3d:
            r4.O3(r5, r4)
            kotlinx.coroutines.q2 r5 = r4.f431350x
            if (r5 == 0) goto L47
            kotlinx.coroutines.o2.a(r5, r2, r1, r2)
        L47:
            kotlinx.coroutines.q2 r5 = r4.f431351y
            if (r5 == 0) goto L4e
            kotlinx.coroutines.o2.a(r5, r2, r1, r2)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nk.a4(java.lang.String, boolean):void");
    }

    public final String b4() {
        LinkedList list;
        ak1 ak1Var = this.H;
        return (ak1Var == null || (list = ak1Var.getList(0)) == null) ? "" : ph5.n0.e0(list, "#", null, null, 0, null, zj.f432351d, 30, null);
    }

    public final boolean c4() {
        Boolean bool = (Boolean) this.f431347u.getValue();
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void d4() {
        LinkedList list;
        ak1 ak1Var = this.H;
        if (ak1Var != null) {
            LinkedList list2 = ak1Var != null ? ak1Var.getList(0) : null;
            if (!(list2 == null || list2.isEmpty())) {
                xa1 xa1Var = new xa1();
                xa1Var.set(1, 1000067);
                ak1 ak1Var2 = new ak1();
                LinkedList linkedList = new LinkedList();
                ak1 ak1Var3 = this.H;
                if (ak1Var3 != null && (list = ak1Var3.getList(0)) != null) {
                    linkedList.addAll(list);
                }
                ah0.v.c0(linkedList, ak.f430241d);
                Collections.reverse(linkedList);
                LinkedList linkedList2 = new LinkedList(ph5.n0.I0(linkedList, 2));
                w75 w75Var = new w75();
                w75Var.set(1, nt0.w1.s());
                linkedList2.addLast(w75Var);
                Collections.reverse(linkedList2);
                ak1Var2.set(0, linkedList2);
                xa1Var.set(4, new com.tencent.mm.protobuf.g(ak1Var2.toByteArray()));
                qb2.j jVar = new qb2.j(xa1Var);
                LinkedList linkedList3 = new LinkedList();
                linkedList3.add(jVar);
                com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
                if (vfVar != null) {
                    vfVar.G1(linkedList3);
                    return;
                }
                return;
            }
        }
        od1 od1Var = new od1();
        od1Var.set(0, nt0.w1.s());
        LinkedList linkedList4 = new LinkedList();
        xa1 xa1Var2 = new xa1();
        xa1Var2.set(1, 20123);
        xa1Var2.set(4, new com.tencent.mm.protobuf.g(od1Var.toByteArray()));
        linkedList4.add(new qb2.ba(xa1Var2));
        com.tencent.mm.plugin.finder.live.plugin.vf vfVar2 = (com.tencent.mm.plugin.finder.live.plugin.vf) E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
        if (vfVar2 != null) {
            vfVar2.G1(linkedList4);
        }
    }

    public final void e4(boolean z16, i47 source, boolean z17) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j(this.f431342p, "[likeOrCancel] like:" + z16 + ", source:" + source + ", needCancelToast:" + z17, null);
        kotlinx.coroutines.q2 q2Var = this.f431350x;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ah0.v.V(new ck(this, z16, source, z17));
    }

    public final void f4(int i16, Integer num) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434345a2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        if (num != null) {
            gVar.o("send_reason", num.intValue());
        }
        gVar.h("friend_wx_username", b4());
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void g4(int i16, int i17, Integer num) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431342p, "[reportRealTime] feedActionType = " + i16 + ", feedActionSubType = " + i17 + ", value = " + num, null);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0Var instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0Var : null;
        al2 reportObj = finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null;
        hj0 hj0Var = new hj0();
        FinderObject finderObject = ((zd2.v0) business(zd2.v0.class)).f444180m;
        hj0Var.set(0, Long.valueOf(finderObject != null ? finderObject.getId() : 0L));
        hj0Var.set(1, ((zd2.v0) business(zd2.v0.class)).f444185n);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedActionType", i16);
        jSONObject.put("feedActionSubType", i17);
        if (num != null) {
            jSONObject.put("value", num.intValue());
        }
        hj0Var.set(3, jSONObject.toString());
        String str = ((zd2.x0) business(zd2.x0.class)).f444322v;
        ((dz0.d2) paVar).getClass();
        rg0.j1.d().g(new g32.u4(reportObj, 18054, hj0Var, str));
    }

    @Override // y62.c8
    public String getTag() {
        return this.f431342p;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h4(wq4.i47 r11, java.lang.Integer r12) {
        /*
            r10 = this;
            java.lang.String r0 = r10.f431342p
            java.lang.String r1 = "[showGuideDialog] context = "
            java.lang.String r2 = "source"
            kotlin.jvm.internal.o.g(r11, r2)
            r2 = 0
            r3 = 0
            com.tencent.mm.plugin.finder.live.widget.yk r4 = r10.f431352z     // Catch: java.lang.Exception -> L50
            if (r4 != 0) goto L3b
            com.tencent.mm.ui.MMActivity r4 = r10.A3()     // Catch: java.lang.Exception -> L50
            if (r4 == 0) goto L1a
            androidx.appcompat.app.AppCompatActivity r4 = r4.getContext()     // Catch: java.lang.Exception -> L50
            goto L1b
        L1a:
            r4 = r3
        L1b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L50
            r5.<init>(r1)     // Catch: java.lang.Exception -> L50
            r5.append(r4)     // Catch: java.lang.Exception -> L50
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L50
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)     // Catch: java.lang.Exception -> L50
            if (r4 == 0) goto L36
            com.tencent.mm.plugin.finder.live.widget.yk r1 = new com.tencent.mm.plugin.finder.live.widget.yk     // Catch: java.lang.Exception -> L50
            r1.<init>(r4)     // Catch: java.lang.Exception -> L50
            r10.f431352z = r1     // Catch: java.lang.Exception -> L50
            oh5.f0 r1 = oh5.f0.f319900a     // Catch: java.lang.Exception -> L50
            goto L37
        L36:
            r1 = r3
        L37:
            if (r1 != 0) goto L3b
            r1 = r2
            goto L3c
        L3b:
            r1 = 1
        L3c:
            com.tencent.mm.plugin.finder.live.widget.yk r4 = r10.f431352z     // Catch: java.lang.Exception -> L50
            if (r4 == 0) goto L4e
            r4.N = r11     // Catch: java.lang.Exception -> L50
            r4.Q = r12     // Catch: java.lang.Exception -> L50
            r4.P = r2     // Catch: java.lang.Exception -> L50
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 7
            r9 = 0
            com.tencent.mm.plugin.finder.live.widget.d0.J(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L50
        L4e:
            r2 = r1
            goto L66
        L50:
            r11 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "[showGuideDialog] e = "
            r12.<init>(r1)
            java.lang.String r11 = r11.getMessage()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r3)
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nk.h4(wq4.i47, java.lang.Integer):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        this.G = false;
        this.H = null;
        super.onLiveDeactivate();
    }

    @Override // y62.hb, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        xa1 xa1Var;
        ej1 ej1Var;
        LinkedList list;
        Object next;
        super.onLiveMsg(g21Var);
        if (g21Var == null || (list = g21Var.getList(14)) == null) {
            xa1Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((xa1) next).getInteger(1) == 20123) {
                        break;
                    }
                }
            }
            xa1Var = (xa1) next;
        }
        boolean z16 = xa1Var != null;
        String str = this.f431342p;
        if (z16) {
            qb2.p9 p9Var = qb2.nc.f334695h;
            p9Var.f(42);
            StringBuilder sb6 = new StringBuilder("[startPollingFriendLikeMsg] data = ");
            se2 se2Var = this.I;
            sb6.append(se2Var != null ? ah0.b0.g(se2Var) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            x56 x56Var = new x56();
            x56Var.set(0, this.I);
            p9Var.e(42, x56Var, new mk(this, y56.class), false);
        }
        long j16 = (g21Var == null || (ej1Var = (ej1) g21Var.getCustom(33)) == null) ? 0L : ej1Var.getLong(9);
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onLiveMsg] realname_like_live_flag = " + j16, null);
        this.D = ah0.v.z(j16, (long) 1);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        a04 a04VarF;
        com.tencent.mm.protobuf.g byteString;
        xy1 xy1Var;
        w61 w61Var;
        super.onLiveStart(v61Var);
        se2 se2Var = null;
        rd2 rd2Var = (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (rd2) w61Var.getCustom(23);
        FinderObject finderObject = ((zd2.v0) business(zd2.v0.class)).f444180m;
        String str = this.f431342p;
        if (rd2Var != null && finderObject != null) {
            zd2 object_extend = finderObject.getObject_extend();
            if (object_extend == null) {
                object_extend = new zd2();
            }
            finderObject.setObject_extend(object_extend);
            zd2 object_extend2 = finderObject.getObject_extend();
            if (object_extend2 != null) {
                object_extend2.set(27, rd2Var);
                com.tencent.mm.sdk.platformtools.m2.j(str, "[onLiveStart] update dynamicResourceKeySet = " + rd2Var, null);
            }
        }
        if (v61Var != null && (xy1Var = (xy1) v61Var.getCustom(84)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[likeBtn] = " + ah0.b0.g(xy1Var), null);
            vy1 vy1Var = (vy1) xy1Var.getCustom(0);
            if (vy1Var != null) {
                this.f431347u.postValue(Boolean.valueOf(vy1Var.getBoolean(1)));
                this.B = vy1Var.getBoolean(0);
                this.C = vy1Var.getInteger(3);
                com.tencent.mm.sdk.platformtools.m2.j(str, "[onLiveStart] grayout_realname_like_button = " + vy1Var.getBoolean(2) + " iconType = " + this.C, null);
                this.D = vy1Var.getBoolean(2);
            }
            ak1 ak1Var = (ak1) xy1Var.getCustom(1);
            if (ak1Var != null) {
                LinkedList list = ak1Var.getList(0);
                if (!(!(list == null || list.isEmpty()))) {
                    ak1Var = null;
                }
                if (ak1Var != null) {
                    LinkedList linkedList = new LinkedList();
                    xa1 xa1Var = new xa1();
                    xa1Var.set(1, 1000067);
                    xa1Var.set(4, new com.tencent.mm.protobuf.g(ak1Var.toByteArray()));
                    qb2.j jVar = new qb2.j(xa1Var);
                    Object objB = jVar.B();
                    this.H = objB instanceof ak1 ? (ak1) objB : null;
                    linkedList.add(jVar);
                    com.tencent.mm.plugin.finder.live.plugin.vf vfVar = (com.tencent.mm.plugin.finder.live.plugin.vf) E3(com.tencent.mm.plugin.finder.live.plugin.vf.class);
                    if (vfVar != null) {
                        vfVar.G1(linkedList);
                    }
                }
            }
            wy1 wy1Var = (wy1) xy1Var.getCustom(2);
            if (wy1Var != null) {
                int integer = ((zd2.v0) business(zd2.v0.class)).x4().getInteger(2);
                boolean z16 = wy1Var.getBoolean(3);
                com.tencent.mm.sdk.platformtools.m2.j(str, "clientBubble set: " + ah0.b0.g(wy1Var), null);
                if (md2.j4.f304079a.E()) {
                    Context contextB3 = B3();
                    int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
                    b4Var.f198353c = "\u6536\u5230\u70b9\u8d5e\u6c14\u6ce1\u914d\u7f6e\u4e86!, " + z16 + ", " + integer + '}';
                    b4Var.c();
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "clientBubble set: roleType = " + integer + ", show_after_joinlive=" + z16, null);
                if (z16) {
                    this.f431349w.postValue((uy1) wy1Var.getCustom(1));
                } else {
                    uy1 uy1Var = (uy1) wy1Var.getCustom(1);
                    if (uy1Var != null) {
                        uy1Var.set(2, 1);
                    }
                }
                this.E = wy1Var;
            }
        }
        se2 se2Var2 = new se2();
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        byte[] bArrG = (nVar == null || (a04VarF = nVar.f()) == null || (byteString = a04VarF.getByteString(30)) == null) ? null : byteString.g();
        if (bArrG != null) {
            try {
                se2Var2.parseFrom(bArrG);
                se2Var = se2Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.I = se2Var;
        if (se2Var != null) {
            LinkedList list2 = se2Var.getList(3);
            kotlin.jvm.internal.o.f(list2, "getLike_list(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((FinderCommentInfo) it.next()).getUsername());
            }
            this.f431341J = new LinkedList(arrayList);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) pluginLayout;
        this.f431349w.observe(k0Var, new dk(this));
        LiveMutableData liveMutableData = this.f431347u;
        liveMutableData.f105769d = true;
        liveMutableData.observe(k0Var, new ek(this));
        LiveMutableData liveMutableData2 = this.f431348v;
        liveMutableData2.f105769d = true;
        liveMutableData2.observe(k0Var, new fk(this));
        this.F = new gk(this);
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        a4("onViewUnmount", true);
        this.f431352z = null;
        this.F = null;
        super.onViewUnmount(pluginLayout);
    }
}
