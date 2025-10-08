package qb2;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Size;
import bv4.m;
import bv4.n0;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.autogen.events.FinderLiveStateActionEvent;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;
import com.tencent.mm.live.view.BaseLivePluginLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.widget.ov;
import com.tencent.mm.plugin.finder.live.widget.qv;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveNetWorkPayload;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import dl.zb;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import o82.d;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import qb2.nc;
import rg0.j1;
import vh0.p;
import wq4.al2;
import wq4.jp1;
import wq4.lg1;
import wq4.mz3;
import wq4.ps;
import wq4.qz3;
import wq4.rz3;
import wq4.su1;
import wq4.tz3;
import wq4.uz3;
import wq4.vz3;
import x52.nl;
import yc2.p0;
import yc2.t3;
import zd2.d4;
import zd2.k4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class nc implements sh0.i, TXAudioEffectManager.TXMusicPlayObserver {
    public static boolean A;
    public static Integer B;
    public static Integer C;
    public static xd2.n D;
    public static tb2.e E;
    public static LiveRoomControllerStore F;
    public static long H;
    public static long I;

    /* renamed from: J */
    public static com.tencent.mm.protobuf.g f334680J;
    public static final boolean M;
    public static final boolean N;
    public static final boolean O;
    public static final boolean P;
    public static final oh5.g Q;
    public static boolean R;
    public static ja S;
    public static ka T;
    public static final boolean U;
    public static p62.j0 V;
    public static boolean W;
    public static final IListener X;
    public static final IListener Y;
    public static final Runnable Z;

    /* renamed from: a0 */
    public static final Runnable f334682a0;

    /* renamed from: b0 */
    public static final HashMap f334684b0;

    /* renamed from: c */
    public static ei0.v0 f334685c;

    /* renamed from: c0 */
    public static final Runnable f334686c0;

    /* renamed from: d */
    public static com.tencent.mm.plugin.finder.live.view.k0 f334687d;

    /* renamed from: d0 */
    public static de f334688d0;

    /* renamed from: e */
    public static boolean f334689e;

    /* renamed from: e0 */
    public static de f334690e0;

    /* renamed from: f0 */
    public static de f334692f0;

    /* renamed from: g0 */
    public static int f334694g0;

    /* renamed from: h0 */
    public static final long f334696h0;

    /* renamed from: i */
    public static f0 f334697i;

    /* renamed from: j */
    public static com.tencent.mm.plugin.finder.live.view.w8 f334698j;

    /* renamed from: k */
    public static vb5.r f334699k;

    /* renamed from: m */
    public static ho4.j0 f334701m;

    /* renamed from: n */
    public static String f334702n;

    /* renamed from: o */
    public static boolean f334703o;

    /* renamed from: p */
    public static boolean f334704p;

    /* renamed from: s */
    public static long f334707s;

    /* renamed from: t */
    public static long f334708t;

    /* renamed from: w */
    public static ri0.b f334711w;

    /* renamed from: y */
    public static dd f334713y;

    /* renamed from: a */
    public static final nc f334681a = new nc();

    /* renamed from: b */
    public static final long f334683b = SystemClock.elapsedRealtime();

    /* renamed from: f */
    public static final sd2.r f334691f = new sd2.r();

    /* renamed from: g */
    public static final n5 f334693g = new n5();

    /* renamed from: h */
    public static final p9 f334695h = new p9();

    /* renamed from: l */
    public static String f334700l = "";

    /* renamed from: q */
    public static com.tencent.mm.plugin.finder.live.widget.gd f334705q = new com.tencent.mm.plugin.finder.live.widget.gd(com.tencent.mm.plugin.finder.live.widget.id.f112078i, "");

    /* renamed from: r */
    public static ov f334706r = new ov(qv.f112959i, "");

    /* renamed from: u */
    public static final HashMap f334709u = new HashMap();

    /* renamed from: v */
    public static final HashMap f334710v = new HashMap();

    /* renamed from: x */
    public static final HashMap f334712x = new HashMap();

    /* renamed from: z */
    public static final com.tencent.mm.sdk.platformtools.c0 f334714z = new com.tencent.mm.sdk.platformtools.c0(20);
    public static int G = 1000;
    public static int K = -1;
    public static int L = -1;

    static {
        M = ((Number) ((o32.g) ((oh5.n) nl.f420413b2).getValue()).p()).intValue() == 0;
        N = ((Number) ((o32.g) ((oh5.n) nl.f420421c2).getValue()).p()).intValue() == 0;
        O = ((Number) ((o32.g) ((oh5.n) nl.H2).getValue()).p()).intValue() == 0;
        P = ((Number) ((o32.g) ((oh5.n) nl.T2).getValue()).p()).intValue() == 0;
        Q = oh5.h.a(lb.f334598d);
        U = ((Number) ((o32.g) ((oh5.n) nl.f420455g4).getValue()).p()).intValue() == 0;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        X = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.model.FinderLiveService$voipCallEvent$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                nc ncVar = nc.f334681a;
                if (nc.E == null) {
                    return false;
                }
                if (event.f52286g.f214525b == 3 && !nc.f334689e) {
                    p0 p0Var = (p0) n0.c(p0.class);
                    t3 t3Var = t3.f434557o;
                    p0Var.zf(t3Var);
                    nc.R(ncVar, false, null, 3, null);
                    if (((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_data_report_live_voip_replenish_break, false)) {
                        m mVarC = n0.c(p0.class);
                        o.f(mVarC, "getService(...)");
                        p0 p0Var2 = (p0) mVarC;
                        k0 k0Var = nc.f334687d;
                        p0.Qe(p0Var2, k0Var != null ? k0Var.getContext() : null, t3Var, null, false, null, 28, null);
                    }
                }
                return true;
            }
        };
        Y = new IListener<MultiTalkActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.model.FinderLiveService$multiTalkActionListener$1
            {
                this.__eventId = 1177822575;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiTalkActionEvent event = (MultiTalkActionEvent) iEvent;
                o.g(event, "event");
                if (j1.a()) {
                    nc ncVar = nc.f334681a;
                    if (nc.E != null && event.f51849g.f212324a == 3 && !nc.f334689e) {
                        nc.R(ncVar, false, null, 3, null);
                    }
                }
                return false;
            }
        };
        IListener<FinderLiveStateActionEvent> iListener = new IListener<FinderLiveStateActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.model.FinderLiveService$checkDeviceLsn$1
            {
                this.__eventId = 35180853;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                p pVar;
                zb zbVar;
                List list;
                String strK5;
                d dVar;
                List list2;
                FinderLiveStateActionEvent event = (FinderLiveStateActionEvent) iEvent;
                o.g(event, "event");
                zb zbVar2 = event.f51641g;
                boolean z16 = false;
                if (zbVar2 != null) {
                    zbVar2.f214729a = false;
                }
                if (zbVar2 != null) {
                    zbVar2.f214730b = false;
                }
                if (zbVar2 != null) {
                    zbVar2.f214731c = false;
                }
                if (zbVar2 != null) {
                    zbVar2.f214734f = false;
                }
                nc ncVar = nc.f334681a;
                x0 x0Var = (x0) ncVar.i(x0.class);
                if (x0Var != null) {
                    if (x0Var.f444317q.getLong(0) != 0 && !((v0) x0Var.business(v0.class)).Q4()) {
                        zb zbVar3 = event.f51641g;
                        if (zbVar3 != null) {
                            zbVar3.f214730b = nc.f334689e;
                        }
                        if (zbVar3 != null) {
                            zbVar3.f214729a = true;
                        }
                        d4 d4Var = (d4) ncVar.i(d4.class);
                        int size = (d4Var == null || (list2 = d4Var.f443714w) == null) ? 0 : list2.size();
                        k4 k4Var = (k4) ncVar.i(k4.class);
                        boolean zB = (k4Var == null || (dVar = k4Var.f443879m) == null) ? false : o.b(dVar.getValue(), Boolean.TRUE);
                        zb zbVar4 = event.f51641g;
                        if (zbVar4 != null) {
                            ei0.v0 v0Var = nc.f334685c;
                            if (v0Var != null && v0Var.V()) {
                                z16 = true;
                            }
                            zbVar4.f214732d = z16;
                        }
                        zb zbVar5 = event.f51641g;
                        if (zbVar5 != null) {
                            zbVar5.f214733e = zB;
                        }
                        xd2.p pVar2 = null;
                        m2.j("Finder.FinderLiveService", "audienceLinkMicUserList size = " + size + ", micIntercomEnable = " + zB, null);
                        d4 d4Var2 = (d4) ncVar.i(d4.class);
                        if (d4Var2 != null && (list = d4Var2.f443714w) != null) {
                            synchronized (list) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    String str = ((xd2.p) next).f422719a;
                                    v0 v0Var2 = (v0) nc.f334681a.i(v0.class);
                                    if (v0Var2 == null || (strK5 = v0Var2.k5()) == null) {
                                        strK5 = "";
                                    }
                                    if (x8.D0(str, strK5)) {
                                        pVar2 = next;
                                        break;
                                    }
                                }
                            }
                            pVar2 = pVar2;
                        }
                        if (pVar2 != null) {
                            int i16 = pVar2.f422723e;
                            if (i16 == 2) {
                                zb zbVar6 = event.f51641g;
                                if (zbVar6 != null) {
                                    zbVar6.f214731c = true;
                                }
                            } else if (i16 == 1 && (zbVar = event.f51641g) != null) {
                                zbVar.f214731c = true;
                            }
                        }
                    } else if (nc.f334689e && x0Var.f444317q.getLong(0) == 0 && ((v0) x0Var.business(v0.class)).P4()) {
                        ei0.v0 v0Var3 = nc.f334685c;
                        if (v0Var3 != null && (pVar = v0Var3.D) != null && pVar.f()) {
                            z16 = true;
                        }
                        if (z16) {
                            zb zbVar7 = event.f51641g;
                            if (zbVar7 != null) {
                                zbVar7.f214730b = nc.f334689e;
                            }
                            if (zbVar7 != null) {
                                zbVar7.f214734f = true;
                            }
                        }
                    }
                }
                return true;
            }
        };
        oh5.h.a(wb.f335089d);
        Z = nb.f334679d;
        f334682a0 = qb.f334829d;
        f334684b0 = new HashMap();
        f334686c0 = zb.f335195d;
        iListener.alive();
        f334696h0 = 1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:799:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:933:0x08ee  */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v70, types: [java.lang.Integer, java.lang.Object, java.lang.Object[], qb2.f0] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [qb2.nc] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void Q(qb2.nc r50, java.lang.String r51, boolean r52, boolean r53, java.lang.Boolean r54, boolean r55, int r56, java.lang.Object r57) {
        /*
            Method dump skipped, instructions count: 2611
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.Q(qb2.nc, java.lang.String, boolean, boolean, java.lang.Boolean, boolean, int, java.lang.Object):void");
    }

    public static void R(nc ncVar, boolean z16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        ncVar.getClass();
        ah0.v.V(new ec(z16, aVar));
    }

    public static final String d() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        kotlin.jvm.internal.o.d(stackTrace);
        int length = stackTrace.length - 8;
        if (length < 2) {
            length = 2;
        }
        String strE0 = ph5.n0.e0(ph5.n0.I0(ph5.z.o0(stackTrace, length), 7), "|", null, null, 0, null, ya.f335165d, 30, null);
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "finderLiveAssistant stacktrace: ".concat(strE0), null);
        return strE0;
    }

    public static /* synthetic */ void h(nc ncVar, tb2.e eVar, LiveRoomControllerStore liveRoomControllerStore, com.tencent.mm.plugin.finder.live.view.k0 k0Var, int i16, al2 al2Var, int i17, Object obj) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = (i17 & 4) != 0 ? null : k0Var;
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        ncVar.g(eVar, liveRoomControllerStore, k0Var2, i16, (i17 & 16) != 0 ? null : al2Var);
    }

    public static /* synthetic */ void o0(nc ncVar, int i16, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, int i17, Object obj) {
        JSONObject jSONObject4 = (i17 & 2) != 0 ? null : jSONObject;
        JSONObject jSONObject5 = (i17 & 4) != 0 ? null : jSONObject2;
        JSONObject jSONObject6 = (i17 & 8) != 0 ? null : jSONObject3;
        if ((i17 & 16) != 0) {
            z16 = true;
        }
        ncVar.n0(i16, jSONObject4, jSONObject5, jSONObject6, z16);
    }

    public final boolean A() {
        tb2.e eVar = E;
        return (eVar == null || ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) == 0 || ((zd2.v0) eVar.a(zd2.v0.class)).Q4() || f334689e) ? false : true;
    }

    public final void B(long j16) {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("keepAlive delay:");
        sb6.append(j16);
        sb6.append(" curLive:");
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        sb6.append((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        de deVar = f334690e0;
        if (deVar != null) {
            deVar.b();
        }
        de deVar2 = f334690e0;
        if (deVar2 != null) {
            deVar2.c(Long.valueOf(j16));
        }
    }

    public final void C() {
        de5.c cVar = z6.f335188b;
        if (cVar != null) {
            cVar.cancel(false);
        }
        de5.c cVar2 = z6.f335190d;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        c();
        de deVar = f334688d0;
        if (deVar != null) {
            deVar.b();
        }
        de deVar2 = f334690e0;
        if (deVar2 != null) {
            deVar2.b();
        }
        de deVar3 = f334692f0;
        if (deVar3 != null) {
            deVar3.b();
        }
        aa.f334165f.d();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "removeBattleEndDelayTimer", null);
        com.tencent.mm.sdk.platformtools.x3.l(S);
        Iterator it = f334684b0.entrySet().iterator();
        while (it.hasNext()) {
            yb2.f fVar = (yb2.f) ((Map.Entry) it.next()).getValue();
            fVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("LoopTask", "stopTaskLoop task: activeMicHeartBeat", null);
            fVar.f433613d.b();
        }
    }

    public final void D() {
        S(false);
        aa aaVar = aa.f334160a;
        aa.f334161b = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.e4 e4Var = aa.f334165f;
        e4Var.d();
        e4Var.c(60000L, 60000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(qb2.pa r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.E(qb2.pa, java.lang.String):void");
    }

    public final int F() {
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.Y0).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "mirroMode:" + iIntValue, null);
        return iIntValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G() {
        /*
            r6 = this;
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.v2()
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            java.lang.Class<zd2.x0> r0 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r6.i(r0)
            zd2.x0 r2 = (zd2.x0) r2
            r3 = 0
            if (r2 == 0) goto L18
            vh0.i r2 = r2.f444319s
            goto L19
        L18:
            r2 = r3
        L19:
            java.lang.String r4 = "Finder.FinderLiveService"
            r5 = 1
            if (r2 == 0) goto L3e
            androidx.lifecycle.c1 r2 = r6.i(r0)
            zd2.x0 r2 = (zd2.x0) r2
            if (r2 == 0) goto L34
            vh0.i r2 = r2.f444319s
            if (r2 == 0) goto L34
            vh0.f r2 = r2.f381706d
            if (r2 == 0) goto L34
            boolean r2 = r2.f381677b
            if (r2 != r5) goto L34
            r2 = r5
            goto L35
        L34:
            r2 = r1
        L35:
            if (r2 == 0) goto L38
            goto L3e
        L38:
            java.lang.String r0 = "use back camera, finalMirror:false"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            goto L64
        L3e:
            androidx.lifecycle.c1 r0 = r6.i(r0)
            zd2.x0 r0 = (zd2.x0) r0
            if (r0 == 0) goto L52
            vh0.i r0 = r0.f444319s
            if (r0 == 0) goto L52
            vh0.f r0 = r0.f381706d
            if (r0 == 0) goto L52
            boolean r0 = r0.f381680e
            r1 = r0
            goto L53
        L52:
            r1 = r5
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "use front camera, finalMirror:"
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.G():boolean");
    }

    public final void H(boolean z16) {
        p62.j0 j0VarQ = q();
        if (z16) {
            if (j0VarQ != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "playComplete", null);
                ah0.v.V(new p62.y0((p62.p1) j0VarQ));
                return;
            }
            return;
        }
        if (j0VarQ != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "playStart", null);
            ah0.v.V(new p62.d1((p62.p1) j0VarQ));
        }
    }

    public final void I(int i16) {
        dd ddVar;
        StringBuilder sb6 = new StringBuilder("pauseLive: liveStarted:");
        zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
        sb6.append(v0Var != null ? Boolean.valueOf(v0Var.W4()) : null);
        sb6.append(", scene:");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        zd2.v0 v0Var2 = (zd2.v0) i(zd2.v0.class);
        boolean z16 = false;
        if (v0Var2 != null && v0Var2.W4()) {
            z16 = true;
        }
        if (z16 && (ddVar = f334713y) != null) {
            ((e4) ddVar).Y(1, i16, new tb());
        }
    }

    public final void J(be musicItem, int i16, boolean z16, di5.a aVar) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        StringBuilder sb6 = new StringBuilder("playMusic ");
        sb6.append(musicItem);
        sb6.append(", forcePlay:");
        sb6.append(z16);
        sb6.append(", stack:");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        su1 su1Var = musicItem.f334206a;
        h0Var.f292782d = su1Var.getString(7);
        String string = su1Var.getString(9);
        ei0.v0 v0VarF = f();
        zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
        if (v0Var != null) {
            Boolean boolValueOf = v0VarF != null ? Boolean.valueOf(v0VarF.N) : null;
            if (z16 || !kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
                v0Var.N3().j(musicItem, i16);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "playMusic error curLiveRoomData is null!", null);
        }
        if (!q.f(su1Var)) {
            K(z16, musicItem, aVar, (String) h0Var.f292782d);
        } else {
            ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).aa(string == null ? "" : string, true, false, new xb(musicItem, h0Var, z16, aVar, string));
        }
    }

    public final void K(boolean z16, be beVar, di5.a aVar, String str) {
        ei0.v0 v0VarF = f();
        Boolean boolValueOf = v0VarF != null ? Boolean.valueOf(v0VarF.N) : null;
        if (z16 || !kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            if (v0VarF != null) {
                lg1 lg1VarG = q.g(beVar.f334206a);
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "playBgMusic path:" + str2 + ", publish:true, loopCount:0, listener:" + this, null);
                TXAudioEffectManager.AudioMusicParam audioMusicParam = v0VarF.L;
                if (audioMusicParam != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "already has playing music [" + audioMusicParam.path + ", " + audioMusicParam.publish + ", " + audioMusicParam.loopCount + "], stop it firstly.", null);
                    v0VarF.R().getAudioEffectManager().stopPlayMusic(audioMusicParam.f27776id);
                    v0VarF.R().getAudioEffectManager().setMusicObserver(audioMusicParam.f27776id, null);
                }
                TXAudioEffectManager.AudioMusicParam audioMusicParamF = ei0.v0.F(v0VarF, lg1VarG.getInteger(0), str2, false, 0, 12, null);
                v0VarF.L = audioMusicParamF;
                v0VarF.M = lg1VarG;
                v0VarF.R().getAudioEffectManager().setMusicObserver(audioMusicParamF.f27776id, new ei0.i(this, v0VarF));
                v0VarF.R().getAudioEffectManager().startPlayMusic(audioMusicParamF);
            }
        }
    }

    public final void L(boolean z16) {
        oh5.f0 f0Var;
        p pVarN3;
        oh5.f0 f0Var2;
        be beVar;
        p62.j0 j0VarQ;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        p pVarN32;
        zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
        be beVarD = (v0Var == null || (pVarN32 = v0Var.N3()) == null) ? null : pVarN32.d();
        tb2.e eVar = E;
        if (eVar == null || beVarD == null) {
            f0Var = null;
        } else {
            p pVarN33 = ((zd2.v0) eVar.a(zd2.v0.class)).N3();
            oh5.l lVarC = pVarN33 != null ? pVarN33.c(beVarD, ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334753d) : null;
            f0Var = oh5.f0.f319900a;
            nc ncVar = f334681a;
            if (lVarC == null || (beVar = (be) lVarC.f319907d) == null) {
                f0Var2 = null;
            } else {
                md2.k4 k4Var = md2.k4.f304092a;
                if (k4Var.w1(eVar) && (j0VarQ = ncVar.q()) != null) {
                    p62.p1 p1Var = (p62.p1) j0VarQ;
                    p1Var.f325037m = beVar.f334206a;
                    if ((k4Var.w1(p1Var.f325032e) || p1Var.e()) && (k0VarX0 = p1Var.f325034g.X0()) != null) {
                        ld2.u.o(k0VarX0, null, null, new p62.u0(p1Var, beVar, null), 3, null);
                    }
                }
                ncVar.J(beVar, ((Number) lVarC.f319908e).intValue(), true, null);
                ncVar.H(z16);
                f0Var2 = f0Var;
            }
            if (f0Var2 == null) {
                ((zd2.v0) eVar.a(zd2.v0.class)).N3().k(beVarD, ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334753d);
                ncVar.H(z16);
                th0.q qVarE = ncVar.e();
                if (qVarE != null) {
                    qVarE.N = false;
                }
            }
        }
        if (f0Var == null) {
            H(z16);
            th0.q qVarE2 = e();
            if (qVarE2 != null) {
                qVarE2.N = false;
            }
            StringBuilder sb6 = new StringBuilder("playNext error curMusicItem:");
            zd2.v0 v0Var2 = (zd2.v0) i(zd2.v0.class);
            sb6.append((v0Var2 == null || (pVarN3 = v0Var2.N3()) == null) ? null : pVarN3.d());
            sb6.append(",curLiveRoomData:");
            sb6.append(E);
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", sb6.toString(), null);
        }
    }

    public final void M(uz3 uz3Var, TRTCCloudDef.TRTCParams tRTCParams, vh0.g gVar) {
        Boolean bool;
        vz3 vz3Var;
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        if (x0Var != null && (vz3Var = uz3Var.f412114d) != null) {
            x0Var.b4(vz3Var);
        }
        N(uz3Var.f412114d);
        qz3 qz3Var = uz3Var.f412115e;
        if (qz3Var != null) {
            if (qz3Var.f408595d > 0) {
                gi0.b.f247236a.a().f270146g = qz3Var.f408595d;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "processLiveAudioSdkParam audioQuality:" + qz3Var.f408595d, null);
        }
        rz3 rz3Var = uz3Var.f412116f;
        if (rz3Var == null || tRTCParams == null || gVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "userDefineRecordId:" + rz3Var.f409424d + ',' + rz3Var.f409425e, null);
        String str = rz3Var.f409425e;
        String str2 = rz3Var.f409424d;
        int i16 = rz3Var.f409437q;
        String str3 = rz3Var.Q;
        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
        if (!mu0.r.ga(5)) {
            i16 = rz3Var.f409439r;
        }
        gVar.f381689i = rz3Var.f409439r;
        if (i16 < 100) {
            gVar.f381687g = vh0.a.f381640d;
            gVar.f381688h = i16;
        } else {
            sh0.a[] aVarArr = sh0.a.f356094d;
            if (i16 == 101) {
                gVar.f381687g = vh0.a.f381641e;
            } else if (i16 == 102) {
                gVar.f381687g = vh0.a.f381642f;
            }
        }
        LinkedList<ps> cdn_trans_info = rz3Var.f409431m;
        if (!(cdn_trans_info == null || cdn_trans_info.isEmpty())) {
            kotlin.jvm.internal.o.f(cdn_trans_info, "cdn_trans_info");
            for (ps psVar : cdn_trans_info) {
                HashMap map = gVar.f381691k;
                Integer numValueOf = Integer.valueOf(psVar.f407594f);
                String str4 = psVar.f407593e;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                int i17 = psVar.f407598m;
                String str6 = psVar.f407599n;
                String str7 = psVar.f407601p;
                if (str7 != null) {
                    str5 = str7;
                }
                map.put(numValueOf, new vh0.r(str4, i17, str6, str5));
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) || !com.tencent.mm.sdk.platformtools.x8.K0(str2) || !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            lf0.g gVar2 = new lf0.g();
            zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
            boolean zBooleanValue = (v0Var == null || (bool = v0Var.f444133d2) == null) ? false : bool.booleanValue();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !zBooleanValue) {
                gVar2.h("userdefine_streamid_main", str);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                gVar2.h("userdefine_record_id", str2);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                gVar2.h("userdefine_push_args", str3);
            }
            lf0.g gVar3 = new lf0.g();
            gVar3.h("Str_uc_params", gVar2);
            tRTCParams.businessInfo = gVar3.toString();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "processLiveSdkParams cdnQualitySvrcfg" + gVar.f381688h + " cdnSwitchMode:" + gVar.f381687g + " cdn_quality_h265backcfg:" + gVar.f381689i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:331:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N(wq4.vz3 r18) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.N(wq4.vz3):void");
    }

    public final void O(long j16) {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("refreshMic delay:");
        sb6.append(j16);
        sb6.append(" curLive:");
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        sb6.append((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" curLinkUser:");
        zd2.d4 d4Var = (zd2.d4) i(zd2.d4.class);
        sb6.append(d4Var != null ? d4Var.V3() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        de deVar = f334692f0;
        if (deVar != null) {
            deVar.c(Long.valueOf(j16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x011a  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.P():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.x()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L24
            ei0.v0 r0 = qb2.nc.f334685c
            boolean r4 = r0 instanceof ni0.s
            if (r4 == 0) goto L12
            ni0.s r0 = (ni0.s) r0
            goto L13
        L12:
            r0 = r3
        L13:
            if (r0 == 0) goto L1d
            boolean r0 = r0.V()
            if (r0 != r1) goto L1d
            r0 = r1
            goto L1e
        L1d:
            r0 = r2
        L1e:
            if (r0 == 0) goto L21
            goto L24
        L21:
            ho4.k r0 = ho4.k.f263803c
            goto L26
        L24:
            ho4.l r0 = ho4.l.f263804c
        L26:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "requestAudioFocus audioFocusSession:"
            r4.<init>(r5)
            ho4.j0 r5 = qb2.nc.f334701m
            r4.append(r5)
            java.lang.String r5 = ", skipResume:"
            r4.append(r5)
            r4.append(r7)
            java.lang.String r5 = ", gainFocus:"
            r4.append(r5)
            ho4.j0 r5 = qb2.nc.f334701m
            if (r5 == 0) goto L4c
            io4.e r5 = (io4.e) r5
            boolean r5 = r5.f271784c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L4d
        L4c:
            r5 = r3
        L4d:
            r4.append(r5)
            java.lang.String r5 = ", requestScene: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "Finder.FinderLiveService"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r3)
            ho4.j0 r4 = qb2.nc.f334701m
            if (r4 == 0) goto L7d
            if (r4 == 0) goto L6c
            io4.e r4 = (io4.e) r4
            ho4.i0 r4 = r4.f271783b
            goto L6d
        L6c:
            r4 = r3
        L6d:
            boolean r4 = kotlin.jvm.internal.o.b(r0, r4)
            if (r4 != 0) goto L7c
            java.lang.String r4 = "LiveAudioFocus requestAudioFocus abandonFocus"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r3)
            r6.c()
            goto L7d
        L7c:
            return
        L7d:
            java.lang.Class<ho4.k0> r3 = ho4.k0.class
            bv4.m r3 = bv4.n0.c(r3)
            ho4.k0 r3 = (ho4.k0) r3
            qb2.fc r4 = new qb2.fc
            r4.<init>(r0)
            ho4.j0 r0 = r3.ig(r0, r4)
            qb2.nc.f334701m = r0
            if (r0 == 0) goto L99
            io4.e r0 = (io4.e) r0
            boolean r0 = r0.f271784c
            if (r0 != r1) goto L99
            goto L9a
        L99:
            r1 = r2
        L9a:
            if (r1 != 0) goto La4
            qb2.pa r7 = qb2.pa.f334797f
            java.lang.String r0 = "not gain focus"
            r6.E(r7, r0)
            goto La9
        La4:
            java.lang.String r0 = "requestAudioFocus"
            r6.p(r0, r7)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.S(boolean):void");
    }

    public final void T() {
        Integer num;
        ei0.v0 v0Var = f334685c;
        boolean z16 = v0Var instanceof ni0.s;
        if (z16) {
            ni0.s sVar = z16 ? (ni0.s) v0Var : null;
            if (sVar != null) {
                vh0.p pVar = sVar.D;
                pVar.getClass();
                pVar.f381729c = vh0.j.f381708d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreMic", "[sdk]stop link mic", null);
                gi0.e eVar = sVar.f221491m;
                if (!(eVar != null && eVar.f247247c == 21)) {
                    gi0.c cVar = gi0.b.f247236a;
                    cVar.a().getClass();
                    cVar.d().getClass();
                    gi0.e eVar2 = sVar.f221491m;
                    if (eVar2 != null) {
                        int i16 = eVar2.f247247c != 20 ? 20 : 21;
                        TRTCCloud tRTCCloud = eVar2.f247245a;
                        if (tRTCCloud != null) {
                            tRTCCloud.switchRole(i16);
                        }
                        eVar2.f247247c = i16;
                    }
                    gi0.e eVar3 = sVar.f221491m;
                    if (eVar3 != null) {
                        eVar3.f247245a.stopLocalAudio();
                    }
                    sVar.C0();
                    sVar.f221499r.i(null);
                    sVar.B(false);
                    sVar.E = false;
                }
                num = 0;
            } else {
                num = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "requestLinkMic ret:" + num, null);
        }
        zd2.k4 k4Var = (zd2.k4) i(zd2.k4.class);
        if (k4Var == null) {
            return;
        }
        k4Var.f443884r = false;
    }

    public final void U() {
        FinderLiveMiniView finderLiveMiniView = f334691f.f354897a;
        tb2.e eVar = E;
        if (finderLiveMiniView == null || eVar == null) {
            return;
        }
        FinderLiveMiniView.j(finderLiveMiniView, false, eVar, sd2.a0.A, new JSONObject(), new JSONObject(), null, null, 96, null);
    }

    public final void V(vz3 it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (f334689e) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "setAnchorMicCloudVideoConfig encBR: " + it.f412985g + " encResEnum: " + it.f412982d + " encResEnum_HEVC: " + it.f412994s + " capFps_HEVC: " + it.f412995t + " capFps: " + it.f412984f, null);
            int i16 = it.f412985g;
            gi0.c cVar = gi0.b.f247236a;
            if (i16 > 0) {
                cVar.c().f270170f = it.f412985g;
            }
            if (it.f412982d > 0) {
                cVar.c().f270168d = it.f412982d;
            }
            if (it.f412994s > 0) {
                cVar.c().f270172h = it.f412994s;
            }
            if (it.f412995t > 0) {
                cVar.c().f270173i = it.f412995t;
            }
            if (it.f412984f > 0) {
                cVar.c().f270169e = it.f412984f;
            }
        }
    }

    public final void W() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "setAnchorPauseMiniView", null);
        ei0.v0 v0Var = f334685c;
        if (v0Var != null) {
            v0Var.w(2);
        }
    }

    public final void X(LiveRoomControllerStore liveRoomControllerStore) {
        StringBuilder sb6 = new StringBuilder("write curControllerStore to :");
        sb6.append(liveRoomControllerStore != null ? liveRoomControllerStore.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        F = liveRoomControllerStore;
    }

    public final void Y(tb2.e eVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "write curLiveRoomData to :" + eVar, null);
        E = eVar;
        MMCrashReportContents.D.e(Boolean.valueOf(eVar != null));
        MMBugReportContents.f50582k.f50789r.e(Boolean.valueOf(eVar != null));
    }

    public final void Z(String str) {
        if (!kotlin.jvm.internal.o.b(str, f334702n)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "customGiftCodeVersion from " + f334702n + " to " + str, null);
        }
        f334702n = str;
    }

    public final Size a0(int i16, int i17, boolean z16, boolean z17) {
        Size size;
        Size size2;
        gi0.c cVar = gi0.b.f247236a;
        if (z17 && ((Boolean) ((oh5.n) Q).getValue()).booleanValue()) {
            md2.k4 k4Var = md2.k4.f304092a;
            int i18 = cVar.d().f270168d;
            if (i18 == 3) {
                size = new Size(160, 160);
            } else if (i18 != 7) {
                if (i18 == 56) {
                    size2 = z16 ? new Size(240, km.f31538e) : new Size(km.f31538e, 240);
                } else if (i18 == 62) {
                    size = z16 ? new Size(480, 640) : new Size(640, 480);
                } else if (i18 == 104) {
                    size2 = z16 ? new Size(192, 336) : new Size(336, 192);
                } else if (i18 == 108) {
                    size = z16 ? new Size(368, 640) : new Size(640, 368);
                } else if (i18 == 110) {
                    size2 = z16 ? new Size(544, TAVPlayer.VIDEO_PLAYER_HEIGHT) : new Size(TAVPlayer.VIDEO_PLAYER_HEIGHT, 544);
                } else if (i18 != 112) {
                    size = i18 != 114 ? z16 ? new Size(1088, 1920) : new Size(1920, 1088) : z16 ? new Size(1088, 1920) : new Size(1920, 1088);
                } else {
                    size2 = z16 ? new Size(TAVExporter.VIDEO_EXPORT_WIDTH, 1280) : new Size(1280, TAVExporter.VIDEO_EXPORT_WIDTH);
                }
                size = size2;
            } else {
                size = new Size(480, 480);
            }
            if (size.getWidth() > 0 && size.getHeight() > 0 && (i16 > size.getWidth() || i17 > size.getHeight())) {
                float f16 = i16;
                float width = f16 / size.getWidth();
                float f17 = i17;
                float height = f17 / size.getHeight();
                if (width < height) {
                    width = height;
                }
                int i19 = (int) (f16 / width);
                int i26 = (int) (f17 / width);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "setCustomResolution(hevc:" + cVar.d().f270181t + ") isVertical:" + z16 + ", but resolution too large,scale:" + width + ",oriSize:" + i16 + '*' + i17 + ",newSize:" + i19 + '*' + i26 + ";maxSize:" + size + '!', null);
                i16 = i19;
                i17 = i26;
            }
        }
        cVar.d().f270186y = i16;
        cVar.d().f270187z = i17;
        cVar.d().f270178q = z16;
        cVar.c().f270178q = z16;
        ei0.v0 v0Var = f334685c;
        if (v0Var != null) {
            v0Var.L0();
        }
        return new Size(i16, i17);
    }

    @Override // sh0.i
    public void b(int i16, mz3 mz3Var) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = f334687d;
        if (k0Var != null) {
            k0Var.callbackSEIData(i16, mz3Var);
        }
    }

    public final void b0(com.tencent.mm.plugin.finder.live.widget.gd value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (!kotlin.jvm.internal.o.b(value.f111892a.getString(0), f334705q.f111892a.getString(0))) {
            f334707s = System.currentTimeMillis();
        }
        f334705q = value;
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "LiveAudioFocus abandonFocus " + f334701m, null);
        ho4.j0 j0Var = f334701m;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        f334701m = null;
    }

    public final void c0(Integer num) {
        B = num;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "#floatWindowEnterMode set:" + num, null);
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) {
        tb2.e eVar;
        int i17;
        UserVolumeInfo userVolumeInfo;
        ArrayList parcelableArrayList;
        Object next;
        vh0.p pVar;
        int i18;
        if (i16 == 31) {
            tb2.e eVar2 = E;
            if (eVar2 != null) {
                com.tencent.mm.plugin.finder.assist.z8 z8Var = com.tencent.mm.plugin.finder.assist.z8.f97262a;
                if (eVar2 != null) {
                    md2.k4 k4Var = md2.k4.f304092a;
                    i18 = k4Var.X1(eVar2) ? 2 : k4Var.D1(eVar2) ? 3 : 1;
                } else {
                    i18 = 0;
                }
                z8Var.b(eVar2, i18, i16, "connectionLost", "0-vBitrate:" + sh0.w.f356156c);
            }
        } else if (i16 == 32 && (eVar = E) != null) {
            com.tencent.mm.plugin.finder.assist.z8 z8Var2 = com.tencent.mm.plugin.finder.assist.z8.f97262a;
            if (eVar != null) {
                md2.k4 k4Var2 = md2.k4.f304092a;
                i17 = k4Var2.X1(eVar) ? 2 : k4Var2.D1(eVar) ? 3 : 1;
            } else {
                i17 = 0;
            }
            z8Var2.b(eVar, i17, i16, "connectionRecovery", "0-vBitrate:" + sh0.w.f356156c);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = f334687d;
        if (k0Var != null) {
            k0Var.onLiveEventCallback(i16, bundle);
        }
        if (f334689e) {
            zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
            if (v0Var != null && v0Var.O4) {
                n5 n5Var = f334693g;
                tb2.e eVar3 = E;
                ei0.v0 v0Var2 = f334685c;
                String str = (v0Var2 == null || (pVar = v0Var2.D) == null) ? null : pVar.f381732f;
                n5Var.getClass();
                if (i16 != 19) {
                    if (i16 != 3) {
                        if (i16 == 4) {
                            com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
                            com.tencent.mm.plugin.finder.assist.s8.f97066b = 0;
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.u8.f97115d, 1143L);
                            if (eVar3 != null) {
                                com.tencent.mm.plugin.finder.assist.z8.f97262a.b(eVar3, 1144, i16, "externalErrorBackgroundReport", "0-vBitrate:" + sh0.w.f356156c);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (v0Var2 == null) {
                        return;
                    }
                    List<vb5.n> externalLiveCallbacks = n5Var.f334661a;
                    kotlin.jvm.internal.o.f(externalLiveCallbacks, "externalLiveCallbacks");
                    synchronized (externalLiveCallbacks) {
                        for (vb5.n nVar : externalLiveCallbacks) {
                            int i19 = v0Var2.Q;
                            int i26 = n5Var.f334663c;
                            ((qw2.d1) nVar).getClass();
                            com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(j20.l.H, null, 0, new GameLiveAppbrandEventService$LiveNetWorkPayload(i19, i26), 6, null), j20.q.class, null);
                        }
                    }
                    return;
                }
                if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("live_user_volume_info")) == null) {
                    userVolumeInfo = null;
                } else {
                    synchronized (parcelableArrayList) {
                        Iterator it = parcelableArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (com.tencent.mm.sdk.platformtools.x8.D0(((UserVolumeInfo) next).f64559d, str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                    }
                    userVolumeInfo = (UserVolumeInfo) next;
                }
                if (userVolumeInfo != null) {
                    List<vb5.n> externalLiveCallbacks2 = n5Var.f334661a;
                    kotlin.jvm.internal.o.f(externalLiveCallbacks2, "externalLiveCallbacks");
                    synchronized (externalLiveCallbacks2) {
                        for (vb5.n nVar2 : externalLiveCallbacks2) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "onLiveVoiceVolume user:" + userVolumeInfo.f64559d + " volume:" + userVolumeInfo.f64560e, null);
                            ((qw2.d1) nVar2).b(userVolumeInfo.f64560e);
                        }
                    }
                }
            }
        }
    }

    public final void d0(xd2.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "FinderLiveDataModel set " + nVar, null);
        D = nVar;
    }

    public final th0.q e() {
        ei0.v0 v0Var = f334685c;
        if (v0Var == null || !(v0Var instanceof th0.q)) {
            return null;
        }
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.live.core.core.anchor.LiveAnchorTRTCCore");
        return (th0.q) v0Var;
    }

    public final void e0(ov value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (!kotlin.jvm.internal.o.b(value.f112759a.getString(0), f334706r.f112759a.getString(0))) {
            f334708t = System.currentTimeMillis();
        }
        f334706r = value;
    }

    public final ei0.v0 f() {
        th0.q qVarE = e();
        if (qVarE != null) {
            return qVarE;
        }
        ei0.v0 v0Var = f334685c;
        if (v0Var == null || !(v0Var instanceof di0.b)) {
            return null;
        }
        return (di0.b) v0Var;
    }

    public final void f0() {
        f334688d0 = new de("heartBeatLooper", null, Z, 2, null);
        f334690e0 = new de("keepLiveLooper", null, f334682a0, 2, null);
        f334692f0 = new de("refreshMicLooper", null, f334686c0, 2, null);
        f334684b0.put("activeMicHeartBeat", new yb2.e());
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(tb2.e r35, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r36, com.tencent.mm.plugin.finder.live.view.k0 r37, int r38, wq4.al2 r39) {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.g(tb2.e, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore, com.tencent.mm.plugin.finder.live.view.k0, int, wq4.al2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g0(androidx.appcompat.app.AppCompatActivity r13, android.os.Bundle r14, di5.a r15) {
        /*
            r12 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "failCallback"
            kotlin.jvm.internal.o.g(r15, r0)
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r12.i(r0)
            zd2.v0 r1 = (zd2.v0) r1
            if (r1 == 0) goto L61
            com.tencent.mm.protocal.protobuf.FinderObject r1 = r1.f444180m
            if (r1 == 0) goto L61
            java.lang.Class<dz0.na> r2 = dz0.na.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r4 = r2
            dz0.na r4 = (dz0.na) r4
            com.tencent.mm.plugin.finder.storage.o30 r2 = com.tencent.mm.plugin.finder.storage.FinderItem.Companion
            r3 = 16384(0x4000, float:2.2959E-41)
            com.tencent.mm.plugin.finder.storage.FinderItem r6 = r2.a(r1, r3)
            r1 = 9
            r6.setMediaType(r1)
            if (r14 != 0) goto L3a
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L3a:
            r7 = r14
            qb2.nc r14 = qb2.nc.f334681a
            androidx.lifecycle.c1 r14 = r14.i(r0)
            zd2.v0 r14 = (zd2.v0) r14
            r0 = 0
            if (r14 == 0) goto L4c
            boolean r14 = r14.O4
            r1 = 1
            if (r14 != r1) goto L4c
            goto L4d
        L4c:
            r1 = r0
        L4d:
            if (r1 == 0) goto L54
            java.lang.String r14 = "Retr_show_success_tips"
            r7.putBoolean(r14, r0)
        L54:
            r8 = 0
            qb2.ic r9 = new qb2.ic
            r9.<init>(r13, r15)
            r10 = 8
            r11 = 0
            r5 = r13
            dz0.na.E2(r4, r5, r6, r7, r8, r9, r10, r11)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.g0(androidx.appcompat.app.AppCompatActivity, android.os.Bundle, di5.a):void");
    }

    public final void h0(Bundle bundle, Context context) {
        vh0.p pVar;
        vh0.p pVar2;
        boolean z16 = bundle.getBoolean("PARAM_FINDER_LIVE_FORCE_TASK", false);
        int i16 = bundle.getInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 0);
        StringBuilder sb6 = new StringBuilder("showMiniWindowWithoutPermissionCheck: forceMoveTask:");
        sb6.append(z16);
        sb6.append(", generateType:");
        sb6.append(i16);
        sb6.append(", isFloatMode:");
        ei0.v0 v0Var = f334685c;
        sb6.append((v0Var == null || (pVar2 = v0Var.D) == null) ? null : Boolean.valueOf(pVar2.f()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        ei0.v0 v0Var2 = f334685c;
        if ((v0Var2 == null || (pVar = v0Var2.D) == null || pVar.f()) ? false : true) {
            yc2.r4.f434488a.b();
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(false);
            ((rd5.t0) rd5.t0.f344539d).h(qd.f334839d, "Finder.LiveExceptionMonitor");
            ei0.v0 v0Var3 = f334685c;
            if (v0Var3 != null) {
                zd2.v0 v0Var4 = (zd2.v0) i(zd2.v0.class);
                v0Var3.E(new uh0.a(context, z16, true, i16, 0, v0Var4 != null ? v0Var4.A4 : null, false, null, false, null, false, 2000, null));
            }
            LiveRoomControllerStore liveRoomControllerStore = F;
            if (liveRoomControllerStore != null) {
                d72.y.f208552a.b(liveRoomControllerStore);
            }
            zd2.v0 v0Var5 = (zd2.v0) i(zd2.v0.class);
            if (ah0.v.y(v0Var5 != null ? v0Var5.W1 : 0, 524288)) {
                W();
            }
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h0.f433913i.T.f434259l++;
    }

    public final androidx.lifecycle.c1 i(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e eVar = E;
        if (eVar != null) {
            return eVar.a(bu5);
        }
        return null;
    }

    public final void i0() {
        tb2.e eVar;
        vh0.p pVar;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "trtc startLinkMic liveCore: " + f334685c + " instance: " + (f334685c instanceof ni0.s), null);
        ei0.v0 v0Var = f334685c;
        boolean z16 = v0Var instanceof ni0.s;
        if (z16) {
            ni0.s sVar = z16 ? (ni0.s) v0Var : null;
            if (sVar != null) {
                vh0.p pVar2 = sVar.D;
                pVar2.getClass();
                pVar2.f381729c = vh0.j.f381709e;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreMic", "[sdk]start link mic", null);
                gi0.e eVar2 = sVar.f221491m;
                if (!(eVar2 != null && eVar2.f247247c == 20)) {
                    gi0.b.f247236a.a().getClass();
                    gi0.e eVar3 = sVar.f221491m;
                    if (eVar3 != null) {
                        eVar3.g(pVar2.e());
                    }
                    gi0.e eVar4 = sVar.f221491m;
                    if (eVar4 != null) {
                        int i16 = eVar4.f247247c == 20 ? 21 : 20;
                        TRTCCloud tRTCCloud = eVar4.f247245a;
                        if (tRTCCloud != null) {
                            tRTCCloud.switchRole(i16);
                        }
                        eVar4.f247247c = i16;
                    }
                    gi0.e eVar5 = sVar.f221491m;
                    if (eVar5 != null) {
                        eVar5.h();
                    }
                }
            }
            ei0.v0 v0Var2 = f334685c;
            if (v0Var2 != null) {
                v0Var2.b0(false);
            }
            zd2.v0 v0Var3 = (zd2.v0) i(zd2.v0.class);
            if (v0Var3 != null) {
                v0Var3.p6(false);
            }
        }
        f334691f.getClass();
        ei0.v0 v0Var4 = f334685c;
        if (((v0Var4 == null || (pVar = v0Var4.D) == null || pVar.f()) ? false : true) || (eVar = E) == null) {
            return;
        }
        ah0.v.V(new sd2.q(eVar));
    }

    public final dd j(BaseLivePluginLayout baseLivePluginLayout) {
        if (!(baseLivePluginLayout instanceof com.tencent.mm.plugin.finder.live.view.k0)) {
            ah0.z.a(np2.b.f313277b, "Finder.FinderLiveService_wrongPlugin", false, ah0.w.f3298e, null, false, false, va.f335028d, 56, null);
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "A FinderBaseLivePluginLayout is needed to check assistant. Got " + baseLivePluginLayout + " instead. Will skip check.", null);
            return f334713y;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) baseLivePluginLayout;
        dd tempFinderLiveAssistant = k0Var.getTempFinderLiveAssistant();
        dd ddVar = f334713y;
        if (ddVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "Null FinderLiveService finderLiveAssistant", null);
        } else if (tempFinderLiveAssistant == null) {
            ah0.z.a(np2.b.f313277b, "Finder.FinderLiveService_nullPluginAssistant", false, ah0.w.f3298e, null, false, false, wa.f335088d, 56, null);
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "Null plugin finderLiveAssistant: FinderLiveService finderLiveAssistant " + ed.a(ddVar), null);
        } else if (kotlin.jvm.internal.o.b(tempFinderLiveAssistant, ddVar)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "check finderLiveAssistant ok. " + ed.a(ddVar), null);
        } else {
            ah0.z.a(np2.b.f313277b, "Finder.FinderLiveService_incorrectAssistant", false, ah0.w.f3298e, null, false, false, xa.f335126d, 56, null);
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveService", "Incorrect finderLiveAssistant: expected " + k0Var.getTempRoomLog() + ", actual " + ed.a(ddVar), null);
        }
        return ddVar;
    }

    public final void j0() {
        tb2.e eVar;
        vh0.p pVar;
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("stopRefreshMic curLive:");
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        boolean z16 = false;
        sb6.append((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" curLinkUser:");
        zd2.d4 d4Var = (zd2.d4) i(zd2.d4.class);
        sb6.append(d4Var != null ? d4Var.V3() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        de deVar = f334692f0;
        if (deVar != null) {
            deVar.b();
        }
        sd2.r rVar = f334691f;
        rVar.getClass();
        ei0.v0 v0Var = f334685c;
        if (v0Var != null && (pVar = v0Var.D) != null && !pVar.f()) {
            z16 = true;
        }
        if (z16 || (eVar = E) == null) {
            return;
        }
        ah0.v.V(new sd2.p(eVar, rVar));
    }

    public final dd k(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        WeakReference weakReference = ((zd2.d2) buContext.a(zd2.d2.class)).f443686f;
        return j(weakReference != null ? (BaseLivePluginLayout) weakReference.get() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tb2.e k0(xd2.m r24) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.k0(xd2.m):tb2.e");
    }

    public final boolean l() {
        String lowerCase = vn.w0.m().toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        boolean z16 = !wk5.n0.A(f334700l, lowerCase, false, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "enableDynamicVideoParam notSupportDynamicVideoParamDevice:" + f334700l + " model:" + lowerCase + " result:" + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0376  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0(tb2.e r18, boolean r19, aj0.b r20, android.os.Bundle r21, long r22) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.l0(tb2.e, boolean, aj0.b, android.os.Bundle, long):void");
    }

    public final void m(di5.s callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ei0.v0 v0Var = f334685c;
        tb2.e eVar = E;
        dd ddVar = f334713y;
        n5 n5Var = f334693g;
        n5Var.getClass();
        oh5.f0 f0Var = null;
        vh0.i iVar = eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444319s : null;
        if (v0Var != null && iVar != null && eVar != null) {
            sh0.h.j(v0Var, iVar, false, false, 6, null);
            com.tencent.mm.plugin.finder.assist.u8.c(com.tencent.mm.plugin.finder.assist.u8.f97112a, com.tencent.mm.plugin.finder.assist.y8.f97233y.f97187b, null, false, false, 14, null);
            md2.k4.f304092a.c3(v0Var);
            v0Var.C(new f5(eVar, ddVar, callback, n5Var));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            callback.v(Boolean.FALSE, -1, -1, null, null);
        }
    }

    public final void m0() {
        String key;
        int i16;
        HashMap map = f334712x;
        if (map.isEmpty()) {
            vi0.t0 t0Var = vi0.t0.f382084a;
            oh5.g gVar = vi0.t0.f382093j;
            String str = "";
            String string = ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) gVar).getValue()).getString(rg0.j1.b().h() + "_select_which", "");
            if (string == null) {
                string = "";
            }
            vi0.i0 i0VarB = t0Var.b(string);
            if (i0VarB != null) {
                key = i0VarB.f382021a;
                kotlin.jvm.internal.o.g(key, "key");
                i16 = ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) gVar).getValue()).getInt(rg0.j1.b().h() + "_filter_value_" + key, 40);
                str = i0VarB.f382022b;
            } else {
                key = vi0.t0.f382089f;
                i16 = 0;
            }
            f334711w = new ri0.b(key, str, i16);
            map.clear();
            Iterator it = ((ArrayList) t0Var.c()).iterator();
            while (it.hasNext()) {
                vi0.i0 i0Var = (vi0.i0) it.next();
                if (kotlin.jvm.internal.o.b(i0Var.f382021a, key)) {
                    i0Var.f382024d = i16;
                }
                map.put(i0Var.f382021a, i0Var);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "final beautyConfig:[" + i16 + ", " + str + ", " + key + ']', null);
        }
    }

    public final void n(boolean z16, int i16) {
        List<vb5.n> externalLiveCallbacks = f334693g.f334661a;
        kotlin.jvm.internal.o.f(externalLiveCallbacks, "externalLiveCallbacks");
        synchronized (externalLiveCallbacks) {
            for (vb5.n nVar : externalLiveCallbacks) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveExternalHelper", "onPostResult result:" + z16 + " errType:" + i16, null);
                ((qw2.d1) nVar).d(z16, i16);
            }
        }
    }

    public final void n0(int i16, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16) {
        Point size;
        vh0.p pVar;
        sd2.r rVar = f334691f;
        rVar.getClass();
        ei0.v0 v0Var = f334685c;
        boolean z17 = true;
        if ((v0Var == null || (pVar = v0Var.D) == null || !pVar.i()) ? false : true) {
            sd2.a0.A = i16;
            sd2.a0.B = jSONObject2;
            sd2.a0.C = jSONObject;
            sd2.a0.D = jSONObject3;
            return;
        }
        if (i16 == 3 && jSONObject2 == null) {
            return;
        }
        FinderLiveMiniView finderLiveMiniView = rVar.f354897a;
        tb2.e eVar = E;
        if (finderLiveMiniView == null || eVar == null) {
            return;
        }
        ei0.v0 v0Var2 = f334685c;
        if (v0Var2 != null) {
            qi0.q qVar = v0Var2.M().f337211g;
            if (qVar == null || (size = qVar.f337222b) == null) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                size = v0Var2.x(context, ((zd2.v0) eVar.a(zd2.v0.class)).E4());
            }
            kotlin.jvm.internal.o.g(size, "size");
            qi0.c.f337183a.getClass();
            qi0.c.f337184b.a(size);
        }
        ei0.v0 v0Var3 = f334685c;
        ni0.s sVar = v0Var3 instanceof ni0.s ? (ni0.s) v0Var3 : null;
        if (sVar != null) {
            vh0.p pVar2 = sVar.D;
            if (!pVar2.g(null) && !pVar2.h()) {
                z17 = false;
            }
            qi0.n nVar = sVar.f221494p;
            if (nVar.f337215k != z17) {
                nVar.f337215k = z17;
                ah0.v.V(new qi0.k(z17));
            }
        }
        if (!finderLiveMiniView.f109675s || ((zd2.x0) eVar.a(zd2.x0.class)).S3()) {
            FinderLiveMiniView.j(finderLiveMiniView, z16, eVar, i16, jSONObject, jSONObject2, jSONObject3, null, 64, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            r4 = this;
            ei0.v0 r0 = qb2.nc.f334685c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            vh0.p r0 = r0.D
            if (r0 == 0) goto L12
            boolean r0 = r0.f()
            if (r0 != r1) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            if (r0 != 0) goto L4a
            ei0.v0 r0 = qb2.nc.f334685c
            if (r0 == 0) goto L29
            vh0.p r0 = r0.D
            if (r0 == 0) goto L29
            vh0.m r0 = r0.f381730d
            vh0.m r3 = vh0.m.f381722g
            if (r0 != r3) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 != r1) goto L29
            goto L2a
        L29:
            r1 = r2
        L2a:
            if (r1 == 0) goto L2d
            goto L4a
        L2d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "fullScreen liveStatus:"
            r0.<init>(r1)
            ei0.v0 r1 = qb2.nc.f334685c
            r2 = 0
            if (r1 == 0) goto L3c
            vh0.p r1 = r1.D
            goto L3d
        L3c:
            r1 = r2
        L3d:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.FinderLiveService"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            goto L65
        L4a:
            rd5.u0 r0 = rd5.t0.f344539d
            qb2.rd r1 = qb2.rd.f334876d
            java.lang.String r2 = "Finder.LiveExceptionMonitor"
            rd5.t0 r0 = (rd5.t0) r0
            r0.h(r1, r2)
            ei0.v0 r0 = qb2.nc.f334685c
            if (r0 == 0) goto L5c
            r0.e0()
        L5c:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r0 = qb2.nc.F
            if (r0 == 0) goto L65
            d72.y r1 = d72.y.f208552a
            r1.e(r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.o():void");
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onComplete(int i16, int i17) {
        L(true);
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    public void onPlayProgress(int i16, long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "[onPlayBgmProgress], " + i16 + " , " + j16 + " ," + j17, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x003f  */
    @Override // com.tencent.liteav.audio.TXAudioEffectManager.TXMusicPlayObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onStart(int r9, int r10) {
        /*
            r8 = this;
            com.tencent.mm.plugin.finder.live.view.k0 r0 = qb2.nc.f334687d
            tb2.e r1 = qb2.nc.E
            java.lang.String r2 = "Finder.FinderLiveService"
            r3 = 0
            if (r0 == 0) goto Laa
            if (r1 == 0) goto Laa
            if (r10 == 0) goto La7
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.s(r0)
            qb2.nc r1 = qb2.nc.f334681a
            if (r0 == 0) goto L3f
            ei0.v0 r0 = qb2.nc.f334685c
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L28
            vh0.p r6 = r0.D
            if (r6 == 0) goto L28
            int r6 = r6.f381736j
            r7 = 2
            if (r6 != r7) goto L28
            r6 = r4
            goto L29
        L28:
            r6 = r5
        L29:
            if (r6 != 0) goto L3f
            if (r0 == 0) goto L37
            vh0.p r0 = r0.D
            if (r0 == 0) goto L37
            int r0 = r0.f381736j
            r6 = 3
            if (r0 != r6) goto L37
            goto L38
        L37:
            r4 = r5
        L38:
            if (r4 == 0) goto L3b
            goto L3f
        L3b:
            r1.L(r5)
            goto La7
        L3f:
            p62.j0 r0 = r1.q()
            if (r0 == 0) goto L91
            p62.p1 r0 = (p62.p1) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "playError songId:"
            r1.<init>(r4)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "FinderLiveAnchorMusicPresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            tb2.e r1 = r0.f325032e
            java.lang.Class<zd2.v0> r4 = zd2.v0.class
            androidx.lifecycle.c1 r5 = r1.a(r4)
            zd2.v0 r5 = (zd2.v0) r5
            qb2.p r5 = r5.N3()
            java.lang.String r6 = java.lang.String.valueOf(r9)
            oh5.l r5 = r5.b(r6)
            androidx.lifecycle.c1 r1 = r1.a(r4)
            zd2.v0 r1 = (zd2.v0) r1
            qb2.p r1 = r1.N3()
            java.lang.Object r4 = r5.f319907d
            qb2.be r4 = (qb2.be) r4
            java.lang.Object r5 = r5.f319908e
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r1.k(r4, r5)
            p62.z0 r1 = new p62.z0
            r1.<init>(r0)
            ah0.v.V(r1)
        L91:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onStart:"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = " error,but network error!"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r3)
        La7:
            oh5.f0 r9 = oh5.f0.f319900a
            goto Lab
        Laa:
            r9 = r3
        Lab:
            if (r9 != 0) goto Lca
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "onStart error curLiveLayout:"
            r9.<init>(r0)
            com.tencent.mm.plugin.finder.live.view.k0 r0 = qb2.nc.f334687d
            r9.append(r0)
            java.lang.String r0 = ",curLiveRoomData:"
            r9.append(r0)
            tb2.e r0 = qb2.nc.E
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r3)
        Lca:
            if (r10 == 0) goto Ld1
            qb2.rb r9 = qb2.rb.f334873d
            ah0.v.V(r9)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.nc.onStart(int, int):void");
    }

    public final void p(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", str + " AudioFocus gain skipResume: " + z16, null);
        zd2.w wVar = (zd2.w) i(zd2.w.class);
        boolean z17 = (wVar != null && wVar.B3()) || z();
        zd2.v0 v0Var = (zd2.v0) i(zd2.v0.class);
        boolean zY = ah0.v.y(v0Var != null ? v0Var.W1 : 0, 524288);
        ei0.v0 v0Var2 = f334685c;
        ni0.s sVar = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
        if (sVar != null) {
            sVar.a1(z17 || zY);
            if (!zY) {
                sh0.u uVar = sVar.G1;
                if (!uVar.f() && !z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCdnPlayerManager", "resumePlay", null);
                    xh0.w wVar2 = uVar.f356126a;
                    if (wVar2 != null) {
                        ((xh0.t) wVar2).B();
                    }
                }
            }
        }
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        if (!(x0Var != null && x0Var.N3())) {
            ei0.v0 v0Var3 = f334685c;
            th0.q qVar = v0Var3 instanceof th0.q ? (th0.q) v0Var3 : null;
            if (qVar != null) {
                qVar.c0(z17 || zY);
            }
        }
        W = true;
    }

    public final void p0(tz3 tz3Var) {
        zd2.x0 x0Var;
        if (!f334689e || (x0Var = (zd2.x0) i(zd2.x0.class)) == null) {
            return;
        }
        try {
            com.tencent.mm.protobuf.f from = new uz3().parseFrom(tz3Var.f411177m.f181696a);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LiveSdkParams");
            uz3 uz3Var = (uz3) from;
            nc ncVar = f334681a;
            vh0.i iVar = x0Var.f444319s;
            ncVar.M(uz3Var, iVar != null ? iVar.f381703a : null, iVar != null ? iVar.f381704b : null);
            ei0.v0 v0Var = f334685c;
            if (v0Var != null) {
                v0Var.L0();
            }
            StringBuilder sb6 = new StringBuilder("updateSdkParam lastFps:");
            ei0.v0 v0Var2 = f334685c;
            sb6.append(v0Var2 != null ? Integer.valueOf(v0Var2.P) : null);
            sb6.append(" new Fps:");
            gi0.c cVar = gi0.b.f247236a;
            sb6.append(cVar.d().f270169e);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
            ei0.v0 v0Var3 = f334685c;
            if (v0Var3 == null || !(v0Var3 instanceof th0.q)) {
                return;
            }
            boolean z16 = true;
            if ((v0Var3 != null && v0Var3.P == cVar.d().f270169e) || !ncVar.l()) {
                return;
            }
            zd2.v0 v0Var4 = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var4 == null || !v0Var4.O4) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            ah0.v.V(mc.f334647d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveService", "updateSdkParam fail:" + e16.getMessage(), null);
        }
    }

    public final p62.j0 q() {
        com.tencent.mm.plugin.finder.live.plugin.j8 j8Var;
        p62.j0 j0Var = V;
        if (j0Var != null) {
            return j0Var;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = f334687d;
        if (k0Var == null || (j8Var = (com.tencent.mm.plugin.finder.live.plugin.j8) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.j8.class)) == null) {
            return null;
        }
        return j8Var.f107057q;
    }

    public final ni0.s q0() {
        ei0.v0 v0Var = f334685c;
        if (v0Var != null && (v0Var instanceof ni0.s)) {
            kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.live.core.core.visitor.LiveVisitorTRTCCore");
            return (ni0.s) v0Var;
        }
        if (v0Var == null || !(v0Var instanceof di0.b)) {
            return null;
        }
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.live.core.core.secdevice.LiveSecondaryDeviceTRTCCore");
        return (di0.b) v0Var;
    }

    public final com.tencent.mm.plugin.finder.live.view.k0 r() {
        return f334687d;
    }

    public final boolean s() {
        return M;
    }

    public final yb2.f t(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return (yb2.f) f334684b0.get(key);
    }

    public final p9 u() {
        return f334695h;
    }

    public final void v(long j16, long j17) {
        ah0.v.V(new pb(j17, j16));
    }

    public final void w() {
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420492l1).getValue()).p()).intValue() == 1;
        if (z16 != f334703o) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "enableCustomGift from " + f334703o + " to " + z16, null);
        }
        f334703o = z16;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) nl.f420500m1).getValue()).p()).intValue() == 1;
        if (z17 != f334704p) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "lazyLoadCustomGiftPagResource from " + f334704p + " to " + z17, null);
        }
        f334704p = z17;
        Z(((kk2.x) ((yb5.f) bv4.n0.c(yb5.f.class))).fa());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "initCustomGiftSwitch enableCustomGift:" + f334703o + ",customGiftCodeVersion:" + f334702n + ",lazyLoadCustomGiftPagResource:" + f334704p + '!', null);
    }

    public final boolean x() {
        tb2.e eVar = E;
        return (eVar == null || ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) == 0 || ((zd2.v0) eVar.a(zd2.v0.class)).Q4() || !f334689e) ? false : true;
    }

    public final boolean y(String str) {
        zd2.x0 x0Var = (zd2.x0) i(zd2.x0.class);
        return (str == null || str.length() == 0) || !com.tencent.mm.sdk.platformtools.x8.D0(str, x0Var != null ? x0Var.f444324x : null);
    }

    public final boolean z() {
        return xj2.k1.f424159r.a().f424164c != null;
    }
}
