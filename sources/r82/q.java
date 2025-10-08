package r82;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;
import com.tencent.mm.live.core.mini.AbsLiveMiniView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import md2.k4;
import od2.x4;
import org.json.JSONException;
import qb2.nc;
import qb2.p9;
import wq4.ej1;
import wq4.g21;
import wq4.hu1;
import wq4.ly3;
import wq4.n42;
import wq4.o42;
import wq4.pz3;
import wq4.qf1;
import wq4.v61;
import wq4.w61;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class q extends d72.b implements h72.c, q82.b, ei0.w0 {

    /* renamed from: m */
    public final oh5.g f343284m;

    /* renamed from: n */
    public kotlinx.coroutines.x0 f343285n;

    /* renamed from: o */
    public boolean f343286o;

    /* renamed from: p */
    public long f343287p;

    /* renamed from: q */
    public int f343288q;

    /* renamed from: r */
    public long f343289r;

    /* renamed from: s */
    public boolean f343290s;

    /* renamed from: t */
    public q2 f343291t;

    /* renamed from: u */
    public q2 f343292u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f343284m = oh5.h.a(new p(this));
        this.f343288q = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(r82.q r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.q.N3(r82.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ei0.w0
    public void E0(int i16, int i17, String str) {
        ae2.e eVar;
        kotlinx.coroutines.flow.i2 i2Var;
        x4 x4Var;
        gi0.e eVar2;
        ei0.v0 v0VarD3 = D3();
        int iB = (v0VarD3 == null || (eVar2 = v0VarD3.f221491m) == null) ? -1 : eVar2.b();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "onSwitchRole currentRole: " + i16 + " audioRouteType: " + iB, null);
        k72.r0 r0Var = (k72.r0) getStore().controller(k72.r0.class);
        if (r0Var != null) {
            if (i16 != 20 || (x4Var = r0Var.f286877q) == null) {
                r0Var.f286877q = null;
                r0Var.f286878r = null;
            } else {
                Integer num = r0Var.f286878r;
                if (num != null) {
                    ld2.u.d(this, null, null, new j(r0Var, x4Var, num.intValue(), null), 3, null);
                }
            }
        }
        if (iB == -1 || (eVar = (ae2.e) business(ae2.e.class)) == null || (i2Var = eVar.f2606q) == null) {
            return;
        }
        ((g3) i2Var).i(Integer.valueOf(iB));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x004c  */
    @Override // q82.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H(java.lang.String r9, int r10) {
        /*
            r8 = this;
            java.lang.String r10 = "songUniqueId"
            kotlin.jvm.internal.o.g(r9, r10)
            android.content.Context r9 = r8.B3()
            boolean r10 = r9 instanceof android.app.Activity
            r0 = 0
            if (r10 == 0) goto L11
            android.app.Activity r9 = (android.app.Activity) r9
            goto L12
        L11:
            r9 = r0
        L12:
            if (r9 != 0) goto L16
            goto Ld6
        L16:
            java.lang.Class<ae2.j> r10 = ae2.j.class
            androidx.lifecycle.c1 r10 = r8.business(r10)
            ae2.j r10 = (ae2.j) r10
            wq4.dp1 r10 = r10.f2645h
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r2 = r8.business(r1)
            zd2.v0 r2 = (zd2.v0) r2
            boolean r2 = r2.Q
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L3f
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.ld0> r2 = com.tencent.mm.plugin.finder.live.plugin.ld0.class
            com.tencent.mm.plugin.finder.live.plugin.i r2 = r8.E3(r2)
            com.tencent.mm.plugin.finder.live.plugin.ld0 r2 = (com.tencent.mm.plugin.finder.live.plugin.ld0) r2
            if (r2 == 0) goto L4c
            rc2.j2 r2 = r2.G
            if (r2 == 0) goto L4c
            android.view.ViewGroup r2 = r2.f344228d
            goto L4d
        L3f:
            java.lang.Class<y62.xu> r2 = y62.xu.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r2 = r8.controller(r2)
            y62.xu r2 = (y62.xu) r2
            if (r2 == 0) goto L4c
            android.view.View r2 = r2.f432195n
            goto L4d
        L4c:
            r2 = r0
        L4d:
            com.tencent.mm.plugin.finder.live.view.kc r4 = r8.f208501e
            boolean r5 = r4 instanceof com.tencent.mm.plugin.finder.live.view.k0
            if (r5 == 0) goto L56
            com.tencent.mm.plugin.finder.live.view.k0 r4 = (com.tencent.mm.plugin.finder.live.view.k0) r4
            goto L57
        L56:
            r4 = r0
        L57:
            if (r10 == 0) goto Ld6
            if (r2 == 0) goto Ld6
            if (r4 == 0) goto Ld6
            r5 = 4
            int r5 = r10.getInteger(r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "checkKTVGuideShareShow limit: "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = " title: "
            r6.append(r5)
            r5 = 2
            java.lang.String r7 = r10.getString(r5)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "FinderLiveKTVController"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r0)
            java.lang.String r0 = r10.getString(r5)
            r6 = 0
            if (r0 == 0) goto L95
            int r0 = r0.length()
            if (r0 != 0) goto L91
            r0 = r3
            goto L92
        L91:
            r0 = r6
        L92:
            if (r0 != r3) goto L95
            r6 = r3
        L95:
            if (r6 == 0) goto L98
            goto Ld6
        L98:
            com.tencent.mm.plugin.finder.live.widget.bc r0 = new com.tencent.mm.plugin.finder.live.widget.bc
            r0.<init>(r9)
            r6 = 10000(0x2710, double:4.9407E-320)
            r0.f111333k = r6
            java.lang.String r9 = r10.getString(r5)
            if (r9 != 0) goto La9
            java.lang.String r9 = ""
        La9:
            r0.f111330h = r9
            androidx.lifecycle.c1 r9 = r8.business(r1)
            zd2.v0 r9 = (zd2.v0) r9
            boolean r9 = r9.Q
            r9 = r9 ^ r3
            if (r9 == 0) goto Lb9
            com.tencent.mm.plugin.finder.live.widget.cc r9 = com.tencent.mm.plugin.finder.live.widget.cc.f111428e
            goto Lbb
        Lb9:
            com.tencent.mm.plugin.finder.live.widget.cc r9 = com.tencent.mm.plugin.finder.live.widget.cc.f111427d
        Lbb:
            r0.f111332j = r9
            r0.f111334l = r3
            java.lang.String r9 = "KTVGuideShareShow"
            r0.f111331i = r9
            r82.a r9 = new r82.a
            r9.<init>(r8)
            r0.f111327e = r9
            com.tencent.mm.plugin.finder.live.widget.ic r9 = new com.tencent.mm.plugin.finder.live.widget.ic
            r9.<init>(r0)
            n82.b r10 = r4.getViewScope()
            r9.b(r2, r10)
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.q.H(java.lang.String, int):void");
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        if (k4.f304092a.A1()) {
            return;
        }
        hu1 hu1Var = ((zd2.x0) business(zd2.x0.class)).f444318r;
        int i16 = micInfoData.f296814g;
        if (hu1Var != null) {
            hu1Var.set(1, Integer.valueOf(i16));
        }
        int i17 = micInfoData.f296813f;
        if (i17 == 0) {
            return;
        }
        if (i17 == 2 && i16 == 8) {
            Q3();
        } else {
            S3("onMicInfoChanged");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(long r27, wq4.qf1 r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.q.O3(long, wq4.qf1):void");
    }

    public final b92.k1 P3() {
        return (b92.k1) ((oh5.n) this.f343284m).getValue();
    }

    public final void Q3() {
        ei0.v0 v0VarD3;
        gi0.e eVar;
        ei0.v0 v0VarD32;
        if (this.f343286o) {
            return;
        }
        this.f343286o = true;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "initKTVRoomLive", null);
        o2 o2Var = (o2) controller(o2.class);
        if (o2Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onKTVInit", null);
            TRTCCloudDef.TRTCSpeedTestParams tRTCSpeedTestParams = new TRTCCloudDef.TRTCSpeedTestParams();
            tRTCSpeedTestParams.sdkAppId = o2Var.W3().f444316p.f411171d;
            tRTCSpeedTestParams.userId = o2Var.W3().f444316p.f411172e;
            tRTCSpeedTestParams.userSig = yy0.j1.b(o2Var.W3().f444316p.f411175h);
            tRTCSpeedTestParams.expectedUpBandwidth = 1000;
            tRTCSpeedTestParams.expectedDownBandwidth = 10;
            tRTCSpeedTestParams.scene = 3;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "startSpeedTest result: " + TRTCCloud.sharedInstance(o2Var.B3()).startSpeedTest(tRTCSpeedTestParams), null);
            TRTCCloud.sharedInstance(o2Var.B3()).addListener(new k2(o2Var));
            ei0.v0 v0VarD33 = o2Var.D3();
            if (v0VarD33 != null) {
                g0 listener = (g0) ((oh5.n) o2Var.E).getValue();
                kotlin.jvm.internal.o.g(listener, "listener");
                LinkedList linkedList = v0VarD33.f221496p1;
                if (!linkedList.contains(listener)) {
                    linkedList.add(listener);
                }
            }
            q2 q2Var = o2Var.f343266J;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new d1(o2Var, null), 3, null);
            q2 q2Var2 = o2Var.K;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new a1(o2Var, null), 3, null);
            q2 q2Var3 = o2Var.F;
            if (q2Var3 != null) {
                kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new u0(o2Var, null), 3, null);
            q2 q2Var4 = o2Var.L;
            if (q2Var4 != null) {
                kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new g1(o2Var, null), 3, null);
            q2 q2Var5 = o2Var.M;
            if (q2Var5 != null) {
                kotlinx.coroutines.o2.a(q2Var5, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new r0(o2Var, null), 3, null);
            q2 q2Var6 = o2Var.N;
            if (q2Var6 != null) {
                kotlinx.coroutines.o2.a(q2Var6, null, 1, null);
            }
            ld2.u.d(o2Var, null, null, new x0(o2Var, null), 3, null);
            p9 p9Var = nc.f334695h;
            p9Var.f(37);
            n42 n42VarU3 = o2Var.U3();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "startKTVSync", null);
            p9Var.e(37, n42VarU3, new x1(o2Var, o42.class), true);
            if (o2Var.k4() && (v0VarD32 = o2Var.D3()) != null) {
                v0VarD32.A(true);
            }
        }
        k4 k4Var = k4.f304092a;
        if (!k4Var.B1() && !((zd2.v0) business(zd2.v0.class)).W4()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "checkLoadKTVBackground visitor, live not start", null);
        } else if (ld2.w1.f297839c.size() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "checkLoadKTVBackground had data", null);
        } else if (((zd2.x0) business(zd2.x0.class)).N3()) {
            ld2.u.p(this, kotlinx.coroutines.p1.f293216c, null, new b(this, null), 2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "checkLoadKTVBackground no ktv room", null);
        }
        if (!k4Var.A1()) {
            ld2.u.p(this, null, null, new h(this, null), 3, null);
        }
        if (((ae2.j) business(ae2.j.class)).D3() == 3) {
            gi0.b.f247236a.a().f270143d = 1;
            if (!R3() || (v0VarD3 = D3()) == null || (eVar = v0VarD3.f221491m) == null) {
                return;
            }
            eVar.f(1);
        }
    }

    public final boolean R3() {
        if (k4.f304092a.B1()) {
            return true;
        }
        ei0.v0 v0VarD3 = D3();
        return v0VarD3 != null && v0VarD3.V();
    }

    @Override // ei0.w0
    public void S1(ArrayList userList) {
        Object next;
        kotlin.jvm.internal.o.g(userList, "userList");
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            Iterator it = userList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((UserVolumeInfo) next).f64559d, ((zd2.v0) business(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
            UserVolumeInfo userVolumeInfo = (UserVolumeInfo) next;
            if (userVolumeInfo != null) {
                if ((((zd2.v0) business(zd2.v0.class)).G4 || ((d4) business(d4.class)).o4()) && userVolumeInfo.f64561f > 0) {
                    q2 q2Var = this.f343292u;
                    boolean z16 = false;
                    if (q2Var != null && q2Var.a()) {
                        z16 = true;
                    }
                    if (z16) {
                        return;
                    }
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    this.f343292u = ld2.u.p(this, kotlinx.coroutines.internal.b0.f293133a, null, new k(this, null), 2, null);
                }
            }
        }
    }

    public final void S3(String scene) throws Resources.NotFoundException {
        ei0.v0 v0VarD3;
        gi0.e eVar;
        if (this.f343286o) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "unInitKTVRoomLive", null);
            this.f343286o = false;
            q2 q2Var = this.f343291t;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            o2 o2Var = (o2) controller(o2.class);
            if (o2Var != null) {
                kotlin.jvm.internal.o.g(scene, "scene");
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "onKTVUnInit scene: ".concat(scene), null);
                q2 q2Var2 = o2Var.F;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                q2 q2Var3 = o2Var.f343266J;
                if (q2Var3 != null) {
                    kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
                }
                q2 q2Var4 = o2Var.K;
                if (q2Var4 != null) {
                    kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                }
                q2 q2Var5 = o2Var.L;
                if (q2Var5 != null) {
                    kotlinx.coroutines.o2.a(q2Var5, null, 1, null);
                }
                q2 q2Var6 = o2Var.M;
                if (q2Var6 != null) {
                    kotlinx.coroutines.o2.a(q2Var6, null, 1, null);
                }
                q2 q2Var7 = o2Var.N;
                if (q2Var7 != null) {
                    kotlinx.coroutines.o2.a(q2Var7, null, 1, null);
                }
                o2Var.r4();
                ei0.v0 v0VarD32 = o2Var.D3();
                if (v0VarD32 != null) {
                    g0 listener = (g0) ((oh5.n) o2Var.E).getValue();
                    kotlin.jvm.internal.o.g(listener, "listener");
                    v0VarD32.f221496p1.remove(listener);
                }
                o2Var.R3(scene);
                nc.f334695h.f(37);
                if (o2Var.k4()) {
                    ei0.v0 v0VarD33 = o2Var.D3();
                    if (v0VarD33 != null) {
                        v0VarD33.A(false);
                    }
                    ei0.v0 v0VarD34 = o2Var.D3();
                    if (v0VarD34 != null) {
                        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
                        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
                        v0VarD34.I0(ah0.v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 5);
                    }
                }
                o2Var.f343280z.d();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "stopTRTCSEITimer", null);
                o2Var.n4(o2Var.e4().f2620u, false);
            }
            if (((ae2.j) business(ae2.j.class)).D3() == 3) {
                gi0.b.f247236a.a().f270143d = 0;
                if (!R3() || (v0VarD3 = D3()) == null || (eVar = v0VarD3.f221491m) == null) {
                    return;
                }
                eVar.f(0);
            }
        }
    }

    @Override // h72.c
    public void b(boolean z16) {
        vh0.p pVar;
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            ei0.v0 v0VarD3 = D3();
            boolean z17 = false;
            if (v0VarD3 != null && (pVar = v0VarD3.D) != null && !pVar.i()) {
                z17 = true;
            }
            if (z17) {
                P3().f(z16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() {
        qi0.n nVarM;
        AbsLiveMiniView absLiveMiniView;
        super.onFloatMode();
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            ei0.v0 v0VarD3 = D3();
            if (v0VarD3 != null) {
                v0VarD3.f221505u = null;
            }
            ei0.v0 v0VarD32 = D3();
            ViewGroup viewGroup = (v0VarD32 == null || (nVarM = v0VarD32.M()) == null || (absLiveMiniView = nVarM.f337209e) == null) ? null : (ViewGroup) absLiveMiniView.findViewById(R.id.rt3);
            if (((zd2.x0) business(zd2.x0.class)).N3() && viewGroup != null) {
                Object objA = r3.a(null, 1, null);
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                this.f343285n = kotlinx.coroutines.y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
                View view = P3().f13216b;
                kotlin.jvm.internal.o.d(view);
                ViewParent parent = view.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    View view2 = P3().f13216b;
                    kotlin.jvm.internal.o.d(view2);
                    viewGroup2.removeView(view2);
                }
                View view3 = P3().f13216b;
                kotlin.jvm.internal.o.d(view3);
                viewGroup.addView(view3, new ViewGroup.LayoutParams(-1, -1));
                kotlinx.coroutines.x0 x0Var = this.f343285n;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new m(this, null), 3, null);
                }
            }
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() throws Resources.NotFoundException {
        super.onLiveDeactivate();
        S3("onLiveDeactivate");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) throws JSONException {
        super.onLiveMsg(g21Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "onLiveMsg", null);
        if (g21Var != null) {
            ej1 ej1Var = (ej1) g21Var.getCustom(33);
            O3(ej1Var != null ? ej1Var.getLong(0) : 0L, (qf1) g21Var.getCustom(46));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) throws JSONException {
        ei0.v0 v0VarD3;
        gi0.e eVar;
        super.onLiveStart(v61Var);
        gi0.c cVar = gi0.b.f247236a;
        cVar.a().f270143d = 0;
        ae2.j jVar = (ae2.j) business(ae2.j.class);
        boolean zY = ah0.v.y(v61Var != null ? v61Var.getInteger(12) : 0, 16);
        jVar.f2644g = zY;
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVSlice", "set enableShowKTVMemberPanel " + zY, null);
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            Q3();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "onLiveStart", null);
            if (v61Var != null) {
                ej1 ej1Var = (ej1) v61Var.getCustom(68);
                long j16 = ej1Var != null ? ej1Var.getLong(0) : 0L;
                w61 w61Var = (w61) v61Var.getCustom(85);
                O3(j16, w61Var != null ? (qf1) w61Var.getCustom(15) : null);
            }
        }
        if (((zd2.x0) business(zd2.x0.class)).S3() && ((ae2.j) business(ae2.j.class)).D3() == 2) {
            cVar.a().f270143d = 1;
            if (!R3() || (v0VarD3 = D3()) == null || (eVar = v0VarD3.f221491m) == null) {
                return;
            }
            eVar.f(1);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onNormalMode() {
        kotlinx.coroutines.x0 x0Var;
        super.onNormalMode();
        if (((zd2.x0) business(zd2.x0.class)).N3() && (x0Var = this.f343285n) != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewMount(android.view.ViewGroup r8) {
        /*
            r7 = this;
            java.lang.String r0 = "pluginLayout"
            kotlin.jvm.internal.o.g(r8, r0)
            super.onViewMount(r8)
            java.lang.String r0 = "FinderLiveKTVController"
            java.lang.String r1 = "onViewMount"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            android.content.Context r8 = r8.getContext()
            boolean r1 = r8 instanceof android.app.Activity
            if (r1 == 0) goto L1b
            android.app.Activity r8 = (android.app.Activity) r8
            goto L1c
        L1b:
            r8 = r2
        L1c:
            if (r8 == 0) goto Ld3
            android.content.Intent r8 = r8.getIntent()
            if (r8 == 0) goto Ld3
            java.lang.String r1 = "CURRENT_FEED_ID"
            r3 = 0
            long r5 = r8.getLongExtra(r1, r3)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "feedId: "
            r8.<init>(r1)
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r2)
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 == 0) goto Ld3
            k62.c r8 = k62.c.f286602a
            boolean r8 = r8.a(r5)
            if (r8 != 0) goto L4b
            r8 = r2
            goto L57
        L4b:
            java.util.Map r8 = k62.c.f286604c
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Object r8 = r8.remove(r1)
            k62.d r8 = (k62.d) r8
        L57:
            if (r8 == 0) goto L5c
            wq4.th1 r1 = r8.f286608b
            goto L5d
        L5c:
            r1 = r2
        L5d:
            if (r8 == 0) goto L62
            wq4.ly3 r8 = r8.f286607a
            goto L63
        L62:
            r8 = r2
        L63:
            if (r1 == 0) goto Lcb
            if (r8 == 0) goto Lcb
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ktvSeiData: "
            r3.<init>(r4)
            org.json.JSONObject r4 = ah0.b0.g(r8)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r3 = r7.business(r3)
            zd2.x0 r3 = (zd2.x0) r3
            wq4.hu1 r4 = new wq4.hu1
            r4.<init>()
            r5 = 0
            r6 = 2
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.set(r5, r6)
            r5 = 1
            r6 = 8
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.set(r5, r6)
            r3.Y3(r4)
            r7.Q3()
            java.lang.Class<r82.o2> r3 = r82.o2.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r3 = r7.controller(r3)
            r82.o2 r3 = (r82.o2) r3
            if (r3 == 0) goto Lcb
            wq4.pz3 r4 = r8.f404513i
            if (r4 == 0) goto Lc8
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "handleSEIKTVInfoWhenJump sing_state: "
            r5.<init>(r6)
            int r6 = r4.f407822i
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "FinderLiveKTVSingController"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            r3.i4(r4, r1, r8)
        Lc8:
            oh5.f0 r8 = oh5.f0.f319900a
            goto Lcc
        Lcb:
            r8 = r2
        Lcc:
            if (r8 != 0) goto Ld3
            java.lang.String r8 = "ktvChannelData is null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r2)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.q.onViewMount(android.view.ViewGroup):void");
    }

    @Override // h72.c
    public void t1() {
        ly3 ly3Var;
        pz3 pz3Var;
        String str;
        l92.f fVarF3;
        vh0.p pVar;
        if (((zd2.x0) business(zd2.x0.class)).N3()) {
            ei0.v0 v0VarD3 = D3();
            boolean z16 = false;
            if (v0VarD3 != null && (pVar = v0VarD3.D) != null && !pVar.i()) {
                z16 = true;
            }
            if (!z16 || (ly3Var = ((ae2.g) business(ae2.g.class)).f2615p) == null || (pz3Var = ly3Var.f404513i) == null || (str = pz3Var.f407819f) == null || (fVarF3 = ((p2) business(p2.class)).F3(str, k4.f304092a.A1())) == null) {
                return;
            }
            P3().f(!fVarF3.f296828a);
        }
    }
}
