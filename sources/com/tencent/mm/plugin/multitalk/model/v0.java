package com.tencent.mm.plugin.multitalk.model;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExitMultiTalkRoomEvent;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.autogen.events.RefreshMainUIMultitalkIconEvent;
import com.tencent.mm.autogen.mmdata.rpt.MultitalkFeatureReportStruct;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.service.NewMultiTalkingForegroundService;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.ob;
import com.tencent.mm.ui.tools.pb;
import com.tencent.mm.ui.ui;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dl.bk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.f8;
import nt0.w6;
import nt0.x7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class v0 implements ServiceConnection {
    public z C;
    public n2 E;

    /* renamed from: J */
    public r73.f f141350J;
    public final m2 K;
    public k2 L;
    public r3 M;
    public p3 N;
    public j P;
    public a2 Q;
    public int R;
    public final com.tencent.mm.plugin.multitalk.ui.h S;
    public final Object T;
    public final Object U;
    public final Map V;
    public final HashMap W;
    public final ld4.b X;
    public nh.q0 Y;
    public final ob Z;

    /* renamed from: d */
    public boolean f141351d;

    /* renamed from: e */
    public boolean f141352e;

    /* renamed from: f */
    public boolean f141353f;

    /* renamed from: g */
    public boolean f141354g;

    /* renamed from: h */
    public int f141355h;

    /* renamed from: l1 */
    public boolean f141357l1;

    /* renamed from: o */
    public Bundle f141360o;

    /* renamed from: p0 */
    public CopyOnWriteArrayList f141362p0;

    /* renamed from: p1 */
    public c3 f141363p1;

    /* renamed from: q1 */
    public androidx.lifecycle.j0 f141365q1;

    /* renamed from: r1 */
    public boolean f141367r1;

    /* renamed from: s1 */
    public boolean f141369s1;

    /* renamed from: t1 */
    public final com.tencent.mm.sdk.platformtools.q3 f141371t1;

    /* renamed from: u1 */
    public final BroadcastReceiver f141373u1;

    /* renamed from: v1 */
    public final IListener f141375v1;

    /* renamed from: x0 */
    public final e4 f141378x0;

    /* renamed from: y0 */
    public s1 f141380y0;

    /* renamed from: i */
    public boolean f141356i = true;

    /* renamed from: m */
    public boolean f141358m = false;

    /* renamed from: n */
    public boolean f141359n = false;

    /* renamed from: p */
    public boolean f141361p = false;

    /* renamed from: q */
    public HashSet f141364q = new HashSet();

    /* renamed from: r */
    public final List f141366r = new ArrayList();

    /* renamed from: s */
    public k83.e4 f141368s = k83.e4.Init;

    /* renamed from: t */
    public MultiTalkGroup f141370t = null;

    /* renamed from: u */
    public boolean f141372u = false;

    /* renamed from: v */
    public boolean f141374v = false;

    /* renamed from: w */
    public long f141376w = 0;

    /* renamed from: x */
    public int f141377x = 0;

    /* renamed from: y */
    public boolean f141379y = false;

    /* renamed from: z */
    public boolean f141381z = false;
    public long A = 0;
    public long B = 30000;
    public de5.c D = null;
    public MultiTalkGroup F = null;
    public long G = 0;
    public boolean H = false;
    public boolean I = false;

    public v0() {
        m2 m2Var = new m2();
        this.K = m2Var;
        this.R = 0;
        com.tencent.mm.plugin.multitalk.ui.h hVar = new com.tencent.mm.plugin.multitalk.ui.h();
        this.S = hVar;
        j1 j1Var = new j1(this);
        this.T = new Object();
        this.U = new Object();
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new ld4.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.Z = new k1(this);
        this.f141362p0 = new CopyOnWriteArrayList();
        this.f141378x0 = new e4(Looper.getMainLooper(), (d4) new q1(this), true);
        this.f141357l1 = false;
        this.f141365q1 = new androidx.lifecycle.j0();
        this.f141369s1 = false;
        this.f141371t1 = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f141373u1 = new f1(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<RefreshMainUIMultitalkIconEvent> iListener = new IListener<RefreshMainUIMultitalkIconEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitalk.model.MultiTalkManager$17
            {
                this.__eventId = -893558668;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RefreshMainUIMultitalkIconEvent refreshMainUIMultitalkIconEvent = (RefreshMainUIMultitalkIconEvent) iEvent;
                if (refreshMainUIMultitalkIconEvent == null) {
                    return false;
                }
                int i16 = refreshMainUIMultitalkIconEvent.f52019g.f213782a;
                v0 v0Var = this.f141070d;
                if (i16 != 1) {
                    if (i16 != 2) {
                        return false;
                    }
                    try {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(v0Var.f141373u1);
                        return false;
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "phoneStatusReceiver unregister error %s", e16.fillInStackTrace());
                        return false;
                    }
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PHONE_STATE");
                intentFilter.addAction("android.intent.action.PHONE_STATE_2");
                intentFilter.addAction("android.intent.action.PHONE_STATE2");
                intentFilter.addAction("android.intent.action.PHONE_STATE_EXT");
                intentFilter.addAction("android.intent.action.DUAL_PHONE_STATE");
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                try {
                    if (eo.h.a(33)) {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(v0Var.f141373u1, intentFilter);
                    } else {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(v0Var.f141373u1, intentFilter, 2);
                    }
                    return false;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "phoneStatusReceiver register error %s", e17.fillInStackTrace());
                    return false;
                }
            }
        };
        IListener<MultiTalkActionEvent> iListener2 = new IListener<MultiTalkActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitalk.model.MultiTalkManager$18
            {
                this.__eventId = 1177822575;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiTalkActionEvent multiTalkActionEvent = (MultiTalkActionEvent) iEvent;
                if (multiTalkActionEvent instanceof MultiTalkActionEvent) {
                    int i16 = multiTalkActionEvent.f51849g.f212324a;
                    v0 v0Var = this.f141071d;
                    bk bkVar = multiTalkActionEvent.f51850h;
                    if (i16 == 1) {
                        bkVar.f212425a = v0Var.x();
                    } else if (i16 == 2) {
                        z zVar = v0Var.C;
                        bkVar.f212425a = zVar != null ? zVar.f4() : false;
                    }
                }
                return false;
            }
        };
        this.f141375v1 = iListener2;
        ((ArrayDeque) m2Var.f141243a).clear();
        iListener2.alive();
        iListener.alive();
        hVar.f141476w = j1Var;
    }

    public static boolean u(Context context) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1);
        if (runningTasks != null && !runningTasks.isEmpty()) {
            ComponentName componentName = runningTasks.get(0).topActivity;
            componentName.flattenToString();
            if (!componentName.getPackageName().equals(context.getPackageName())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "is in backGround.", null);
                return false;
            }
        }
        if (((KeyguardManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "is in foreGround.", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean A() {
        /*
            r4 = this;
            r73.f r0 = r4.f141350J
            r1 = 1
            if (r0 == 0) goto L31
            r0.getClass()
            java.lang.Class<tl3.j> r0 = tl3.j.class
            bv4.m r0 = bv4.n0.c(r0)
            tl3.j r0 = (tl3.j) r0
            tl3.u r0 = (tl3.u) r0
            fm3.v r0 = r0.da()
            r2 = 0
            r3 = 9
            if (r0 == 0) goto L2c
            fm3.k r0 = r0.f231853c
            if (r0 == 0) goto L27
            boolean r0 = r0.d()
            if (r0 != r1) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            if (r0 == 0) goto L2c
            r0 = 5
            goto L2d
        L2c:
            r0 = r3
        L2d:
            if (r0 != r3) goto L30
            goto L31
        L30:
            r1 = r2
        L31:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.v0.A():boolean");
    }

    public boolean B() {
        return o2.g(this.f141355h);
    }

    public void C(boolean z16) {
        if (!x() || this.f141367r1) {
            return;
        }
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h0y);
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h2o);
        Intent intent = new Intent();
        if (this.f141359n) {
            intent.putExtra("enterMainUIScreenProjectOnline", true);
            intent.putExtra("enterMainUIScreenProjectParams", this.f141360o);
        }
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, MultiTalkMainUI.class);
        PendingIntent activity = PendingIntent.getActivity(com.tencent.mm.sdk.platformtools.a3.f181960a, 43, intent, eo.g0.a(134217728));
        int i16 = eo.h.a(19) ? R.drawable.c7u : R.drawable.c7v;
        s3.j0 j0Var = new s3.j0(com.tencent.mm.sdk.platformtools.a3.f181960a, "reminder_channel_id");
        j0Var.m(string2);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(string);
        j0Var.f(string2);
        j0Var.f351597g = activity;
        Notification notificationB = nd4.p0.b(j0Var);
        notificationB.icon = i16;
        notificationB.flags |= 32;
        x3.h(new b1(this, notificationB, z16));
    }

    public void D(k83.e4 e4Var) {
        k83.e4 e4Var2 = this.f141368s;
        this.f141368s = e4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onChangeMultiTalkStatus is %s", e4Var);
        if (e4Var2 != e4Var) {
            if (e4Var == k83.e4.Talking) {
                RefreshMainUIMultitalkIconEvent refreshMainUIMultitalkIconEvent = new RefreshMainUIMultitalkIconEvent();
                refreshMainUIMultitalkIconEvent.f52019g.f213782a = 1;
                refreshMainUIMultitalkIconEvent.e();
                boolean zEquals = this.f141370t.f67486h.equals(nt0.w1.s());
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f141376w;
                String strE = o2.e(this.f141370t);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(220L, 34L, 1L, false);
                g0Var.c(12725, 1, Integer.valueOf(zEquals ? 1 : 2), Long.valueOf(jCurrentTimeMillis), strE);
                e3.sa().X();
                bv4.m mVarC = bv4.n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                mf1.h jVar = ((nf1.f) mVarC).f310834e;
                if (jVar == null) {
                    jVar = new mf1.j();
                    bv4.m mVarC2 = bv4.n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    ((nf1.f) mVarC2).f310834e = jVar;
                    bv4.m mVarC3 = bv4.n0.c(nf1.f.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    ((nf1.f) mVarC3).f310836g[0] = "music";
                }
                mf1.h.x(jVar, 3, null, 2, null);
            }
            z zVar = this.C;
            if (zVar != null) {
                zVar.d5(e4Var2, e4Var);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "pushMultiTalkStatus: " + ((ArrayDeque) this.K.f141243a).offer(e4Var), null);
        }
    }

    public void E(MultiTalkGroup multiTalkGroup) {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_mutex_adjust, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onEnterMultiTalk: %s checkInVoip %b isIPCallStarted %b isIPCallStarted %b", o2.b(multiTalkGroup), Boolean.valueOf(zNa), Boolean.valueOf(nd4.p0.d()), Boolean.valueOf(nd4.p0.f()));
        if (zNa) {
            boolean z16 = nd4.p0.d() || nd4.p0.f();
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "onEnterMultiTalk isInVoip %b ipcall %b voip %b", Boolean.valueOf(z16), Boolean.valueOf(nd4.p0.d()), Boolean.valueOf(nd4.p0.f()));
                f(false, false);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onCreateMultiTalk: %s", o2.b(multiTalkGroup));
        u0.c(true);
        if (c0(multiTalkGroup)) {
            r83.g gVar = r83.g.f343355a;
            gVar.a(v());
            if (!TextUtils.isEmpty(multiTalkGroup.f67482d)) {
                String groupId = multiTalkGroup.f67482d;
                kotlin.jvm.internal.o.g(groupId, "groupId");
                r83.g.f343361g = groupId;
            }
            List list = multiTalkGroup.f67487i;
            if (list != null) {
                gVar.c(list);
            }
            H();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:124:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(int r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.v0.F(int, java.lang.Object):void");
    }

    public void G(MultiTalkGroup multiTalkGroup) {
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(this.f141352e);
        objArr[1] = Boolean.valueOf(this.f141353f);
        objArr[2] = Boolean.valueOf(this.f141356i);
        objArr[3] = this.f141368s.toString();
        objArr[4] = Boolean.valueOf(this.f141370t == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onInviteMultiTalk All Var Value:\n isMute: %b isHandsFree: %b isCameraFace: %b multiTalkStatus: %s groupIsNull: %b", objArr);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(220L, 1L, 1L, false);
        if (!ho.b.q() && !u(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "NotificationConfig.isNewVoipMsgNotification() is false and is not in foreground, now return.", null);
            if (this.F == null) {
                e4 e4Var = this.f141378x0;
                if (e4Var.e()) {
                    this.F = multiTalkGroup;
                    e4Var.c(2000L, 2000L);
                    this.G = System.currentTimeMillis();
                    g0Var.idkeyStat(500L, 6L, 1L, false);
                    return;
                }
                return;
            }
            return;
        }
        String strD = o2.d(multiTalkGroup);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strD, true);
        if (!(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MultitalkBlockReceiver", 0) == 0) || d3VarN == null || d3VarN.r2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "not open multitalk receiver or black user", null);
            x3.i(new r1(this, multiTalkGroup), 1000L);
            u0.e(3, o2.e(multiTalkGroup));
            return;
        }
        if (x() || nd4.p0.f() || nd4.p0.d() || wv0.i.a() || p5.fa() || nd4.p0.e() || !d3VarN.u2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onInviteMultiTalk: exit multitalk: %s", o2.b(multiTalkGroup));
            if (!((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).da(multiTalkGroup.f67484f)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "Get Chatroom When chatroom not in conversation %s", multiTalkGroup.f67484f);
                ((w6) x7.a()).a(multiTalkGroup.f67484f, "", new w0(this));
            }
            x3.i(new x0(this, multiTalkGroup), 1000L);
            u0.e(3, o2.e(multiTalkGroup));
            return;
        }
        if (!((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).da(multiTalkGroup.f67484f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "Get Chatroom When chatroom not in conversation %s", multiTalkGroup.f67484f);
            ((w6) x7.a()).a(multiTalkGroup.f67484f, "", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onInviteMultiTalk: %s", o2.b(multiTalkGroup));
        D(k83.e4.Inviting);
        u0.e(1, o2.e(multiTalkGroup));
        if (d3VarN.u2()) {
            gp.b.r();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onInviteMultiTalk friend show invitingUI inviter=%s,currentuser=%s", strD, nt0.w1.s());
            MultiTalkActionEvent multiTalkActionEvent = new MultiTalkActionEvent();
            multiTalkActionEvent.f51849g.f212324a = 3;
            multiTalkActionEvent.e();
            e(multiTalkGroup, Boolean.FALSE);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onInviteMultiTalk nofriend do not show invitingUI  inviter=%s,currentuser=%s", strD, nt0.w1.s());
        if (c0(multiTalkGroup)) {
            this.f141351d = false;
            t();
            V();
        }
    }

    public final void H() {
        ((HashMap) this.V).clear();
        if (o2.f(this.f141370t)) {
            D(k83.e4.Talking);
            jd4.u uVar = jd4.u.f279538a;
            jd4.u.f279544g = System.currentTimeMillis();
        } else {
            D(k83.e4.Starting);
        }
        z zVar = this.C;
        if (zVar != null) {
            zVar.C();
            n2 n2VarC = o2.c();
            if (n2VarC != this.E) {
                this.E = n2VarC;
                return;
            }
            return;
        }
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) MultiTalkMainUI.class);
        intent.addFlags(268435456);
        ui.d(MultiTalkMainUI.class, 0);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/model/MultiTalkManager", "onMySelfEnterMultiTalk", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/multitalk/model/MultiTalkManager", "onMySelfEnterMultiTalk", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void I() throws JSONException {
        String wxGroupId;
        MultiTalkGroup multiTalkGroup = this.f141370t;
        if (multiTalkGroup == null || (wxGroupId = multiTalkGroup.f67484f) == null) {
            return;
        }
        String roomId = multiTalkGroup.f67483e;
        kotlin.jvm.internal.o.g(wxGroupId, "wxGroupId");
        kotlin.jvm.internal.o.g(roomId, "roomId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("wxGroupId", wxGroupId);
        jSONObject.put("roomId", roomId);
        jSONObject.put("state", 1);
        r4 r4VarH = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        r4VarH.putString("mmkv_multitalk_status", jSONObject.toString());
    }

    public void J(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f141362p0.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        this.f141362p0 = new CopyOnWriteArrayList(arrayList);
    }

    public void K() {
        ((rd5.t0) rd5.t0.f344539d).A("delayChecking");
        this.f141363p1 = null;
        androidx.lifecycle.j0 j0Var = this.f141365q1;
        if (j0Var != null) {
            j0Var.postValue(null);
        }
    }

    public void L() {
        this.f141380y0 = null;
        this.f141379y = false;
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(41);
    }

    public void M(boolean z16) {
        r73.f fVar = this.f141350J;
        ld4.b bVar = this.X;
        if (z16 || (fVar != null && fVar.E())) {
            bVar.a();
        } else if (this.f141368s == k83.e4.Talking) {
            bVar.f297891b.b(bVar.f297892c);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenSensorController", "enable()", null);
        }
    }

    public void N(Activity activity) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lo8));
        r1Var.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lo7));
        r1Var.o();
        i4.INSTANCE.Z = null;
        if (activity != null) {
            activity.finish();
            K();
        }
        f(false, false);
    }

    public void O(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "setCurrentMTSDKMode groupid:%s, mode:%d", str, Integer.valueOf(i16));
        HashMap map = this.W;
        if (map == null) {
            return;
        }
        if (map.containsKey(str) && ((Integer) map.get(str)).intValue() == i16) {
            return;
        }
        map.put(str, Integer.valueOf(i16));
    }

    public void P(boolean z16) {
        this.f141353f = z16;
        if (!e3.sa().y() || this.C == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "setHandFreeEnable: %s", Boolean.valueOf(z16));
        this.C.k3(z16);
    }

    public void Q(boolean z16) {
        i4 i4Var = i4.INSTANCE;
        i4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: set mute record: %b", Boolean.valueOf(z16));
        i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.l3(i4Var, null, z16));
        this.f141352e = z16;
        z zVar = this.C;
        if (zVar != null) {
            zVar.Z(z16);
        }
    }

    public void R(boolean z16) {
        r73.f fVar;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MT.MultiTalkManager", "set multitalk speaker %s", Boolean.valueOf(z16));
        if (i4.INSTANCE.f140824g.f140958a != null && (fVar = e3.sa().f141350J) != null) {
            fVar.C(z16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onSpeakerStateChange %b, status=%s", Boolean.valueOf(z16), this.f141368s.toString());
        this.f141353f = z16;
        z zVar = this.C;
        if (zVar != null) {
            zVar.f0(z16);
        }
        M(z16);
    }

    public final void S() {
        List list = this.f141370t.f67487i;
        LinkedList linkedList = new LinkedList();
        MultiTalkGroupMember multiTalkGroupMember = null;
        for (MultiTalkGroupMember multiTalkGroupMember2 : this.f141370t.f67487i) {
            if (multiTalkGroupMember2.f67488d.equals(nt0.w1.s())) {
                multiTalkGroupMember = multiTalkGroupMember2;
            } else {
                linkedList.add(multiTalkGroupMember2);
            }
        }
        Collections.sort(linkedList, new l1(this));
        Collections.sort(linkedList, new m1(this));
        Collections.sort(linkedList, new n1(this));
        if (multiTalkGroupMember != null) {
            linkedList.add(multiTalkGroupMember);
        }
        this.f141370t.f67487i = linkedList;
    }

    public void T() {
        k83.j jVar;
        MultitalkFrameView multitalkFrameView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "try to startNetworkReceiver", null);
        if (v() && !r83.j.g()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "startNetworkReceiver exit due to ILINK mode!!!", null);
            return;
        }
        if (this.C == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "ui callback is null", null);
            return;
        }
        if (this.f141364q.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "currentVideoUserSet.size() is 0,just return.", null);
            return;
        }
        a2 a2VarN = n();
        if (a2VarN != null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.MultiTalkRenderLogic", "startDecodeVideo", new Object[0]);
            a2VarN.f();
            u73.n nVar = a2VarN.f141075b;
            if (nVar != null) {
                z1 z1Var = new z1(a2VarN);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "startDecodeVideo", null);
                if (e3.sa().v()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "startDecodeVideo: ilink callback mode", null);
                    i4.INSTANCE.P(nVar.f370780f);
                } else if (nVar.f370777c) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MTR.MultiTalkEngineOp", "video decode runner is working", null);
                } else {
                    nVar.f370777c = true;
                    z1Var.invoke(new u73.m(new u73.i(nVar, z1Var)));
                }
            }
        }
        if (!m().j() || (jVar = m().f141206h) == null || (multitalkFrameView = jVar.f287450d) == null) {
            return;
        }
        multitalkFrameView.getF141535m();
    }

    public void U(boolean z16) {
        r73.f fVar;
        if (this.f141351d || (fVar = this.f141350J) == null) {
            return;
        }
        fVar.H(z16, 0);
        this.f141351d = true;
    }

    public final void V() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "startTimeCount", null);
        de5.c cVar = this.D;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f141376w = System.currentTimeMillis();
        this.f141377x = 0;
        nd4.d.b();
        this.D = ((rd5.t0) rd5.t0.f344539d).d(new i1(this), 1000L, 1000L);
    }

    public void W() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "try to stopNetworkDataSource", null);
        if (n() != null) {
            a2 a2VarN = n();
            a2VarN.getClass();
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MTR.MultiTalkRenderLogic", "stopDecodeVideo", new Object[0]);
            u73.n nVar = a2VarN.f141075b;
            if (nVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MTR.MultiTalkEngineOp", "stopDecodeVideo", null);
                i4.INSTANCE.P(null);
                nVar.f370777c = false;
            }
        }
    }

    public void X() {
        r73.f fVar;
        if (!this.f141351d || (fVar = this.f141350J) == null) {
            return;
        }
        fVar.f304750i = null;
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.MULTITALK, bundle);
        this.f141351d = false;
    }

    public void Y(Set set, String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
        i4 i4Var = i4.INSTANCE;
        ArrayList arrayList2 = new ArrayList(set);
        i4Var.getClass();
        i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.f3(i4Var, arrayList2, arrayList));
    }

    public boolean Z(int i16, boolean z16) {
        if (z16) {
            if (!y()) {
                return false;
            }
            this.f141369s1 = true;
            this.f141355h = i16;
            return true;
        }
        if (y()) {
            this.f141369s1 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "try switch to action : " + i16, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "switchMultiTalkVideo result: %b", Boolean.FALSE);
            int i17 = this.f141355h;
            this.f141355h = i16;
            z zVar = this.C;
            if (zVar != null && i17 != i16) {
                zVar.s0(i17, i16);
            }
        }
        return false;
    }

    public void a() {
        if (!x()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "acceptCurrentMultiTalk: Not in MultiTalking", null);
            return;
        }
        e3.ga().I();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "acceptCurrentMultiTalk: %s, wifigateway:%s", o2.b(this.f141370t), v2protocal.y());
        synchronized (this.U) {
            i4.INSTANCE.i();
        }
    }

    public boolean a0(int i16) {
        i4 i4Var = i4.INSTANCE;
        i4Var.getClass();
        i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.q3(i4Var, i16));
        return true;
    }

    public void b() {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "bindSmallServiceIfNeed", null);
            int iD0 = d0();
            if (eo.h.c(26)) {
                if ((this.H && iD0 == this.R) || !y() || iD0 == 0) {
                    return;
                }
                this.R = iD0;
                Intent intent = new Intent();
                if (this.f141359n) {
                    intent.putExtra("enterMainUIScreenProjectOnline", true);
                    intent.putExtra("enterMainUIScreenProjectParams", this.f141360o);
                }
                intent.putExtra("enterMainUiWithPermission", this.R);
                intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, NewMultiTalkingForegroundService.class);
                try {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.startService(intent);
                    this.H = true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "bindSmallService isBindSmallService: true", null);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MT.MultiTalkManager", e16, "using start foreground service to bindVoipForegroundIfNeed error: %s", e16.getMessage());
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MT.MultiTalkManager", e17, "bindSmallServiceIfNeed error: %s", e17.getMessage());
        }
    }

    public final void b0(String str) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String string = context.getString(R.string.h32, nt0.x1.c(str));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((w90.e) xVar).getClass();
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string), 0).show();
    }

    public void c(boolean z16) {
        p3 p3Var = this.N;
        if (p3Var == null) {
            return;
        }
        ArrayList arrayList = p3Var.f141266a;
        if (arrayList != null) {
            arrayList.clear();
        }
        p3Var.f141266a = null;
        p3Var.g(0, "");
        if (!z16) {
            p3Var.f141270e.clear();
        }
        p3Var.f141269d.f141194d = null;
        e0 e0Var = p3Var.f141272g;
        if (e0Var != null) {
            e0Var.f141122i = false;
            e0Var.f141123m = false;
            e0Var.f141125o = 0;
            b3 b3Var = p3Var.f141271f;
            if (b3Var != null) {
                b3Var.a(new w2(b3Var));
                HandlerThread handlerThread = b3Var.f141090d;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
            }
            p3Var.f141271f = null;
        }
        p3Var.f141272g = null;
        if (z16) {
            return;
        }
        this.N = null;
    }

    public boolean c0(MultiTalkGroup multiTalkGroup) {
        if (!x()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "first time update multitalk group: %s", o2.b(multiTalkGroup));
            this.f141370t = multiTalkGroup;
            this.f141377x = 0;
            this.f141355h = 1;
            this.f141364q.clear();
            e0();
            S();
            return true;
        }
        MultiTalkGroup multiTalkGroup2 = this.f141370t;
        if (!((multiTalkGroup == null || multiTalkGroup2 == null || ((x8.K0(multiTalkGroup.f67482d) || x8.K0(multiTalkGroup2.f67482d) || !multiTalkGroup.f67482d.equals(multiTalkGroup2.f67482d)) && (x8.K0(multiTalkGroup.f67483e) || x8.K0(multiTalkGroup2.f67483e) || !multiTalkGroup.f67483e.equals(multiTalkGroup2.f67483e)))) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "updateCurrentMultiTalkGroup: not same multitalk\ncurrentGroup=%s\nchangeGroup=%s", o2.b(this.f141370t), o2.b(multiTalkGroup));
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "update multitalk group: %s", o2.b(multiTalkGroup));
        MultiTalkGroup multiTalkGroup3 = this.f141370t;
        HashMap map = new HashMap();
        for (MultiTalkGroupMember multiTalkGroupMember : multiTalkGroup.f67487i) {
            map.put(multiTalkGroupMember.f67488d, multiTalkGroupMember);
        }
        for (MultiTalkGroupMember multiTalkGroupMember2 : multiTalkGroup3.f67487i) {
            if (!nt0.w1.s().equals(multiTalkGroupMember2.f67488d) && nt0.w1.s().equals(multiTalkGroupMember2.f67489e) && multiTalkGroupMember2.f67490f == 1) {
                if (!map.containsKey(multiTalkGroupMember2.f67488d)) {
                    b0(multiTalkGroupMember2.f67488d);
                } else if (((MultiTalkGroupMember) map.get(multiTalkGroupMember2.f67488d)).f67490f == 20) {
                    b0(multiTalkGroupMember2.f67488d);
                }
            }
        }
        this.f141370t = multiTalkGroup;
        e0();
        S();
        return true;
    }

    public void d(boolean z16) {
        this.f141367r1 = false;
        if (z16) {
            e3.Ca().j();
        } else {
            e3.Ca().g(false);
        }
        ((NotificationManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("notification")).cancel(43);
    }

    public final int d0() {
        int i16;
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.RECORD_AUDIO")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "Permission RECORD_AUDIO granted", null);
            i16 = 128;
        } else {
            i16 = 0;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.CAMERA")) {
            return i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "Permission CAMERA granted", null);
        return i16 | 64;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.modeltalkroom.MultiTalkGroup r18, java.lang.Boolean r19) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.v0.e(com.tencent.mm.modeltalkroom.MultiTalkGroup, java.lang.Boolean):void");
    }

    public final void e0() {
        for (MultiTalkGroupMember multiTalkGroupMember : this.f141370t.f67487i) {
            if (multiTalkGroupMember.f67490f != 10 && this.f141364q.remove(multiTalkGroupMember.f67488d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "remove video user according group %s", multiTalkGroupMember.f67488d);
            }
        }
    }

    public void f(boolean z16, boolean z17) {
        g(z16, z17, false, false, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.tencent.mm.modeltalkroom.MultiTalkGroup, nd4.c, r73.f] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    public void g(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) {
        String str;
        ?? r96;
        ?? r06;
        String str2;
        k83.e4 e4Var;
        boolean z28;
        v0 v0Var = this;
        nh.q0 q0Var = v0Var.Y;
        if (q0Var != null) {
            q0Var.a();
            v0Var.Y = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "exitCurrentMultiTalk: isReject %b isMissCall %b isPhoneCall %b isNetworkError %b", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Boolean.valueOf(z19));
        i4 i4Var = i4.INSTANCE;
        i4Var.Z = null;
        ((rd5.t0) rd5.t0.f344539d).B(new o1(v0Var));
        v0Var.X.a();
        v0Var.f141357l1 = false;
        if (v0Var.L == null) {
            v0Var.L = new k2();
        }
        k2 k2Var = v0Var.L;
        k2Var.f141227b.clear();
        k2Var.f141226a = null;
        ArrayList arrayList = k2Var.f141228c;
        if (arrayList != null) {
            arrayList.clear();
        }
        k2Var.f141228c = null;
        ((rd5.t0) rd5.t0.f344539d).A("delayChecking");
        v0Var.f141363p1 = null;
        androidx.lifecycle.j0 j0Var = v0Var.f141365q1;
        if (j0Var != null) {
            j0Var.postValue(null);
            v0Var.f141365q1 = null;
        }
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(41);
        e3.sa().X();
        boolean zX = x();
        t2 t2Var = t2.f141332a;
        k83.e4 e4Var2 = k83.e4.Init;
        if (zX) {
            RefreshMainUIMultitalkIconEvent refreshMainUIMultitalkIconEvent = new RefreshMainUIMultitalkIconEvent();
            refreshMainUIMultitalkIconEvent.f52019g.f213782a = 2;
            refreshMainUIMultitalkIconEvent.e();
            MultiTalkGroup multiTalkGroup = v0Var.f141370t;
            String strE = o2.e(multiTalkGroup);
            String str3 = multiTalkGroup.f67484f;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(17771, 0, 0, strE, str3);
            g0Var.c(12729, strE, Integer.valueOf(u0.f141335a), Integer.valueOf(u0.f141336b), Integer.valueOf(u0.f141337c), Integer.valueOf(u0.f141338d), Integer.valueOf(u0.f141339e), Integer.valueOf(u0.f141340f), Integer.valueOf(u0.f141341g), Integer.valueOf(u0.f141342h), Integer.valueOf(u0.f141343i));
            u0.b(9, u0.f141335a);
            u0.b(10, u0.f141339e);
            u0.b(11, u0.f141336b);
            u0.b(12, u0.f141337c);
            u0.b(13, u0.f141338d);
            u0.f141335a = 0;
            u0.f141336b = 0;
            u0.f141337c = 0;
            u0.f141338d = 0;
            u0.f141339e = 0;
            u0.f141340f = 0;
            u0.f141341g = 0;
            u0.f141342h = 0;
            u0.f141343i = 0;
            int i16 = 8;
            if (v0Var.f141368s != k83.e4.Talking) {
                boolean zEquals = v0Var.f141370t.f67486h.equals(nt0.w1.s());
                str2 = "MicroMsg.MT.MultiTalkManager";
                long jCurrentTimeMillis = System.currentTimeMillis() - v0Var.f141376w;
                if (zEquals) {
                    i16 = z17 ? 4 : z16 ? 1 : z18 ? 3 : z19 ? 5 : 2;
                } else if (!z17) {
                    i16 = z16 ? 7 : z18 ? 9 : z19 ? 10 : 0;
                } else if (jCurrentTimeMillis >= 45) {
                    i16 = 6;
                }
                g0Var.c(12725, 2, Integer.valueOf(zEquals ? 1 : 2), Long.valueOf(jCurrentTimeMillis), strE, Integer.valueOf(i16));
            } else {
                str2 = "MicroMsg.MT.MultiTalkManager";
                int i17 = v0Var.f141377x;
                ArrayList arrayList2 = new ArrayList();
                IDKey iDKey = new IDKey();
                iDKey.SetID(220);
                iDKey.SetKey(7);
                iDKey.SetValue(i17);
                arrayList2.add(iDKey);
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(220);
                iDKey2.SetKey(8);
                iDKey2.SetValue(1L);
                arrayList2.add(iDKey2);
                g0Var.j(arrayList2, false, false);
                v0Var = this;
                g0Var.c(12726, Long.valueOf(v0Var.f141377x), strE);
                List list = multiTalkGroup.f67487i;
                if (list != null) {
                    int size = list.size();
                    g0Var.idkeyStat(220L, 35L, 1L, false);
                    g0Var.idkeyStat(220L, 36L, size, false);
                }
            }
            r83.g gVar = r83.g.f343355a;
            if (System.currentTimeMillis() - r83.g.f343359e < 200) {
                com.tencent.mm.sdk.platformtools.m2.s("MultitalkFeatureReportH", "has reported", null);
                e4Var = e4Var2;
            } else {
                int i18 = z17 ? 4 : (z16 && r83.g.f343362h) ? 1 : (!z16 || r83.g.f343362h) ? (z16 || !r83.g.f343362h) ? -1 : 2 : 3;
                r83.f fVar = r83.g.f343373s;
                fVar.c();
                r83.f fVar2 = r83.g.f343374t;
                fVar2.c();
                r83.f fVar3 = r83.g.f343375u;
                fVar3.c();
                r83.f fVar4 = r83.g.f343376v;
                fVar4.c();
                MultitalkFeatureReportStruct multitalkFeatureReportStruct = new MultitalkFeatureReportStruct();
                multitalkFeatureReportStruct.f56490d = multitalkFeatureReportStruct.b("multiTalkGroupId", r83.g.f343361g, true);
                multitalkFeatureReportStruct.f56491e = r83.g.f343360f ? 1 : -1;
                multitalkFeatureReportStruct.f56492f = multitalkFeatureReportStruct.b("memberUins", ph5.n0.e0(r83.g.f343366l, ";", null, null, 0, null, null, 62, null), true);
                multitalkFeatureReportStruct.f56493g = r83.g.f343358d;
                e4Var = e4Var2;
                multitalkFeatureReportStruct.f56494h = (System.currentTimeMillis() - multitalkFeatureReportStruct.f56493g) / 1000;
                multitalkFeatureReportStruct.f56495i = r83.g.f343367m;
                multitalkFeatureReportStruct.f56496j = r83.g.f343370p ? 1 : -1;
                multitalkFeatureReportStruct.f56497k = r83.g.f343368n;
                multitalkFeatureReportStruct.f56498l = r83.g.f343371q ? 1 : -1;
                multitalkFeatureReportStruct.f56499m = fVar2.e();
                multitalkFeatureReportStruct.f56500n = r83.g.f343369o;
                multitalkFeatureReportStruct.f56501o = fVar3.e();
                multitalkFeatureReportStruct.f56502p = multitalkFeatureReportStruct.b("subscribeScreenCastOp", fVar3.d(), true);
                multitalkFeatureReportStruct.f56503q = multitalkFeatureReportStruct.b("clickScreenCastBtnOp", ph5.n0.e0(r83.g.f343377w, ";", null, null, 0, null, null, 62, null), true);
                multitalkFeatureReportStruct.f56504r = fVar.e();
                multitalkFeatureReportStruct.f56505s = multitalkFeatureReportStruct.b("openCameraOp", fVar.d(), true);
                multitalkFeatureReportStruct.f56506t = fVar4.e();
                multitalkFeatureReportStruct.f56507u = multitalkFeatureReportStruct.b("subscribeBigVideoOp", fVar4.d(), true);
                multitalkFeatureReportStruct.f56508v = r83.g.f343360f ? r83.g.f343356b : 0L;
                multitalkFeatureReportStruct.f56509w = i18;
                multitalkFeatureReportStruct.f56510x = r83.g.f343363i;
                multitalkFeatureReportStruct.f56511y = r83.j.g() ? 1 : 2;
                multitalkFeatureReportStruct.f56512z = r83.g.f343372r;
                int i19 = r83.g.f343365k;
                if (i19 != 0) {
                    multitalkFeatureReportStruct.A = r83.g.f343364j / i19;
                }
                multitalkFeatureReportStruct.k();
                r83.g.f343359e = System.currentTimeMillis();
                r83.g.f343356b = 0L;
                r83.g.f343362h = false;
            }
            k83.e4 e4Var3 = v0Var.f141368s;
            z zVar = v0Var.C;
            if (zVar != null) {
                zVar.m3();
            }
            v0Var.f141361p = false;
            v0Var.f141372u = false;
            v0Var.f141374v = false;
            v0Var.f141368s = e4Var;
            W();
            v0Var.c(false);
            v0Var.P = null;
            v0Var.d(true);
            de5.c cVar = v0Var.D;
            if (cVar != null) {
                cVar.cancel(false);
                v0Var.D = null;
            }
            nd4.c cVar2 = nd4.d.f310398a;
            if (cVar2 != null) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(cVar2);
            }
            nd4.d.f310398a = null;
            r73.f fVar5 = v0Var.f141350J;
            if (fVar5 != null) {
                fVar5.F();
                v0Var.f141350J.Q();
                v0Var.f141350J = null;
            }
            l2 l2VarFa = e3.Fa();
            l2VarFa.f141236b = false;
            l2VarFa.f141235a = false;
            MultiTalkGroup multiTalkGroup2 = v0Var.f141370t;
            if (multiTalkGroup2 != null) {
                z28 = true;
                j(multiTalkGroup2, e4Var3, z16, z17, z26, z27);
                if (x8.K0(v0Var.f141370t.f67482d)) {
                    String str4 = v0Var.f141370t.f67483e;
                }
                str = str2;
                com.tencent.mm.sdk.platformtools.m2.j(str, "exitCurrentMultiTalk", null);
                i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.c1(i4Var, 1));
                v0Var.f141370t = null;
            } else {
                z28 = true;
                str = str2;
                com.tencent.mm.sdk.platformtools.m2.j(str, "exitCurrentMultiTalk: currentMultiTalkGroup null", null);
            }
            v0Var.f141355h = 0;
            v0Var.f141353f = z28;
            v0Var.f141352e = false;
            v0Var.f141356i = z28;
            v0Var.f141376w = 0L;
            v0Var.f141377x = 0;
            v0Var.f141364q.clear();
            new ExitMultiTalkRoomEvent().e();
            v0Var.f141379y = z28;
            jd4.u.f279538a.a();
            t2Var.b();
            r96 = z28;
        } else {
            str = "MicroMsg.MT.MultiTalkManager";
            r96 = 1;
            com.tencent.mm.sdk.platformtools.m2.j(str, "exitCurrentMultiTalk: not connecting, isHangupMultitalk %b, isOverLoadFail %b", Boolean.valueOf(v0Var.f141379y), Boolean.valueOf(v0Var.f141381z));
            if (!v0Var.f141379y || v0Var.f141381z) {
                W();
                v0Var.d(false);
                de5.c cVar3 = v0Var.D;
                if (cVar3 != null) {
                    cVar3.cancel(false);
                    r06 = 0;
                    v0Var.D = null;
                } else {
                    r06 = 0;
                }
                nd4.c cVar4 = nd4.d.f310398a;
                if (cVar4 != null) {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(cVar4);
                }
                nd4.d.f310398a = r06;
                r73.f fVar6 = v0Var.f141350J;
                if (fVar6 != null) {
                    fVar6.F();
                    v0Var.f141350J.Q();
                    v0Var.f141350J = r06;
                }
                v0Var.f141370t = r06;
                v0Var.f141355h = 0;
                v0Var.f141379y = false;
                v0Var.f141376w = 0L;
                v0Var.f141377x = 0;
                v0Var.f141364q.clear();
            }
            v0Var.f141368s = e4Var2;
            t2Var.b();
        }
        e3.aa().i(r96);
        ((ArrayList) v0Var.f141366r).clear();
        a2 a2Var = v0Var.Q;
        if (a2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "closeMultiTalkRenderLogic null", null);
        } else {
            a2Var.b();
            v0Var.Q = null;
        }
        v0Var.f141362p0.clear();
        r83.i iVar = r83.i.f343381a;
        r83.h[] hVarArr = r83.i.f343382b;
        ArrayList arrayList3 = new ArrayList();
        for (int i26 = 0; i26 < 5; i26++) {
            r83.h hVar = hVarArr[i26];
            if (hVar.f343380c > 5 ? r96 : false) {
                arrayList3.add(hVar);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            r83.h hVar2 = (r83.h) it.next();
            Integer num = (Integer) r83.i.f343383c.get(Integer.valueOf(hVar2.f343378a));
            if (num != null) {
                r83.i.f343381a.c(num.intValue(), hVar2.f343379b / hVar2.f343380c);
            }
        }
        if (r83.i.f343386f > 0) {
            int[] iArr = r83.i.f343384d;
            iVar.c(15, iArr[0]);
            iVar.c(18, iArr[r96]);
            float f16 = 100;
            iVar.c(21, (long) ((r83.i.f343387g / r83.i.f343386f) * f16));
            iVar.c(24, (long) ((r83.i.f343388h / r83.i.f343386f) * f16));
        }
        iVar.d();
        try {
            com.tencent.mm.sdk.platformtools.m2.j(str, "unBindSmallServiceIfNeed", null);
            if (eo.h.c(26) && v0Var.H) {
                v0Var.H = false;
                com.tencent.mm.sdk.platformtools.m2.j(str, "unBindSmallService isBindSmallService: false", null);
                com.tencent.mm.sdk.platformtools.a3.f181960a.stopService(new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) NewMultiTalkingForegroundService.class));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "unBind VoipSmallService error: %s", e16.getMessage());
        }
        ((HashMap) v0Var.V).clear();
        boolean z29 = pb.f197343a;
        pb.f197343a = false;
        ob observer = v0Var.Z;
        kotlin.jvm.internal.o.g(observer, "observer");
        ((ArrayList) pb.f197344b).remove(observer);
        v0Var.R = 0;
    }

    public void h() {
        if (!e3.sa().y() || this.C == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "exitProjectScreen", null);
        this.C.N0();
    }

    public void i(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "generateMsgExitMsg", null);
        i8 i8Var = new i8();
        i8Var.setType(64);
        i8Var.h1(System.currentTimeMillis());
        i8Var.C1(6);
        i8Var.g1(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h37));
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        if (nt0.s1.x(str, false)) {
            i8Var.G1(str);
            i8Var.g1(i8Var.j());
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        }
    }

    public final void j(MultiTalkGroup multiTalkGroup, k83.e4 e4Var, boolean z16, boolean z17, boolean z18, boolean z19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "generateMsgExitMsg", null);
        if (e4Var != k83.e4.Inviting || !z17) {
            if (this.I) {
                k(multiTalkGroup.f67484f, "0");
                return;
            }
            return;
        }
        i8 i8Var = new i8();
        i8Var.setType(64);
        i8Var.h1(System.currentTimeMillis());
        i8Var.C1(6);
        i8Var.g1(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h37));
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String str = multiTalkGroup.f67484f;
        ((hw.a) iVar).getClass();
        if (nt0.s1.x(str, false)) {
            i8Var.G1(multiTalkGroup.f67484f);
            i8Var.g1(i8Var.j());
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "0"
            boolean r1 = r6.equals(r0)
            if (r1 != 0) goto L41
            java.lang.String r1 = com.tencent.mm.plugin.multitalk.model.t2.f141333b
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.H(r1)
            java.lang.String r2 = "getMMKV(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r3 = "mmkv_last_crash_roomId"
            java.lang.String r0 = r1.getString(r3, r0)
            java.lang.String r1 = com.tencent.mm.plugin.multitalk.model.t2.f141333b
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.H(r1)
            kotlin.jvm.internal.o.f(r1, r2)
            r1.remove(r3)
            boolean r6 = kotlin.jvm.internal.o.b(r0, r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.MT.MultiTalkManager"
            java.lang.String r2 = "generateMsgExitMsg %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            if (r6 == 0) goto L41
            r5 = 0
            java.lang.String r6 = "current msg not need to show cause crash is show"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r6, r5)
            return
        L41:
            com.tencent.mm.storage.i8 r6 = new com.tencent.mm.storage.i8
            r6.<init>()
            r0 = 64
            r6.setType(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r6.h1(r0)
            r0 = 6
            r6.C1(r0)
            boolean r0 = r4.I
            r1 = 0
            if (r0 == 0) goto L92
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r2 = iw1.d0.clicfg_multitalk_show_exit_reason_tips
            r3 = 1
            oy1.e r0 = (oy1.e) r0
            boolean r0 = r0.Na(r2, r3)
            if (r0 == 0) goto L92
            r4.I = r1
            com.tencent.mm.plugin.multitalk.model.d2 r0 = com.tencent.mm.plugin.multitalk.model.e3.Ba()
            com.tencent.mm.modeltalkroom.MultiTalkGroup r2 = r4.f141370t
            java.lang.String r2 = r2.f67484f
            boolean r0 = r0.ya(r2)
            if (r0 == 0) goto L88
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2 = 2131772145(0x7f1042f1, float:1.9175641E38)
            java.lang.String r0 = r0.getString(r2)
            goto L9b
        L88:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2 = 2131772146(0x7f1042f2, float:1.9175643E38)
            java.lang.String r0 = r0.getString(r2)
            goto L9b
        L92:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2 = 2131772175(0x7f10430f, float:1.9175702E38)
            java.lang.String r0 = r0.getString(r2)
        L9b:
            r6.g1(r0)
            java.lang.Class<iw.i> r0 = iw.i.class
            bv4.m r0 = bv4.n0.c(r0)
            iw.i r0 = (iw.i) r0
            hw.a r0 = (hw.a) r0
            r0.getClass()
            boolean r0 = nt0.s1.x(r5, r1)
            if (r0 == 0) goto Lcc
            r6.G1(r5)
            java.lang.String r5 = r6.j()
            r6.g1(r5)
            java.lang.Class<r53.i3> r5 = r53.i3.class
            wg0.a r5 = rg0.j1.s(r5)
            r53.i3 r5 = (r53.i3) r5
            com.tencent.mm.plugin.messenger.foundation.u1 r5 = (com.tencent.mm.plugin.messenger.foundation.u1) r5
            com.tencent.mm.storage.k8 r5 = r5.Ka()
            r5.Ka(r6)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.v0.k(java.lang.String, java.lang.String):void");
    }

    public void l(String str, String str2, boolean z16, boolean z17) {
        if (!((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).da(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "Get Chatroom When chatroom not in conversation %s", str);
            ((w6) x7.a()).a(str, "", new p1(this));
        }
        i8 i8Var = new i8();
        i8Var.setType(64);
        i8Var.h1(System.currentTimeMillis());
        i8Var.C1(6);
        i8Var.p1(2);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(str2);
        if (strC != null && !strC.equals("")) {
            str2 = strC;
        }
        String str3 = str2 + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h35);
        i8Var.g1(str3);
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        if (nt0.s1.x(str, false)) {
            i8Var.G1(str);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(str);
            if (p3VarP != null) {
                if (z16) {
                    p3VarP.b2(p3VarP.g1() + 1);
                }
                p3VarP.t1(str3);
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a0(p3VarP, str, true, true) == -1) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "update cvs fail!!! for :".concat(str), null);
                }
                if (z17) {
                    ((f8) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).a(i8Var);
                    return;
                }
                return;
            }
            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
            p3Var.e2(str);
            if (z16) {
                p3Var.b2(1);
            }
            p3Var.t1(str3);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var);
            if (z17) {
                ((f8) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).a(i8Var);
            }
        }
    }

    public j m() {
        if (this.P == null) {
            this.P = new j();
        }
        return this.P;
    }

    public a2 n() {
        if (this.Q == null && r83.j.g()) {
            this.Q = new a2();
        }
        return this.Q;
    }

    public k2 o() {
        if (this.L == null) {
            this.L = new k2();
        }
        return this.L;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public List p() {
        MultiTalkGroup multiTalkGroup = this.f141370t;
        if (multiTalkGroup == null) {
            return null;
        }
        if (x8.K0(multiTalkGroup.f67482d)) {
            String str = this.f141370t.f67483e;
        }
        o2.b(this.f141370t);
        String str2 = this.f141370t.f67484f;
        new ArrayList();
        i4 i4Var = i4.INSTANCE;
        ArrayList arrayListA = i4Var.f140822f.a();
        ArrayList arrayList = new ArrayList();
        if (arrayListA == null || arrayListA.size() == 0 || i4Var.f140832n != 1) {
            return null;
        }
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.multitalk.ilinkservice.w wVar = (com.tencent.mm.plugin.multitalk.ilinkservice.w) it.next();
            if (com.tencent.mm.plugin.multitalk.ilinkservice.g0.f140784c.GetVoiceActivity(wVar.f141039a) > 0) {
                arrayList.add(wVar.f141041c);
            }
        }
        return arrayList;
    }

    public p3 q() {
        if (this.N == null) {
            this.N = new p3();
        }
        return this.N;
    }

    public q3 r() {
        if (this.M == null) {
            this.M = new r3();
        }
        return this.M;
    }

    public List s() {
        MultiTalkGroup multiTalkGroup = this.f141370t;
        if (multiTalkGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MT.MultiTalkManager", "no MultiTalkGroup", null);
            return new ArrayList();
        }
        if (x8.K0(multiTalkGroup.f67482d)) {
            String str = this.f141370t.f67483e;
        }
        boolean zW = w(this.f141370t.f67484f);
        o2.b(this.f141370t);
        String str2 = this.f141370t.f67484f;
        return zW ? i4.INSTANCE.y() : new ArrayList();
    }

    public final void t() {
        if (this.f141368s == k83.e4.Creating) {
            this.f141353f = true;
        } else {
            this.f141353f = (nf1.f.sa() || nf1.f.ma()) ? false : true;
        }
        this.f141352e = false;
        this.E = o2.c();
    }

    public boolean v() {
        MultiTalkGroup multiTalkGroup = this.f141370t;
        if (multiTalkGroup != null) {
            return w(multiTalkGroup.f67484f);
        }
        return false;
    }

    public boolean w(String str) {
        if (x8.K0(str)) {
            str = this.f141370t.f67482d;
            if (x8.K0(str)) {
                str = this.f141370t.f67483e;
            }
        }
        HashMap map = this.W;
        return (map.containsKey(str) ? ((Integer) map.get(str)).intValue() : 0) == 2;
    }

    public boolean x() {
        return (this.f141368s == k83.e4.Init || this.f141370t == null) ? false : true;
    }

    public boolean y() {
        k83.e4 e4Var = this.f141368s;
        return e4Var == k83.e4.Starting || e4Var == k83.e4.Talking;
    }

    public boolean z() {
        return this.f141368s == k83.e4.Talking;
    }
}
