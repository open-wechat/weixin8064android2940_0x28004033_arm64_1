package u75;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import bd0.r1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPSystemAuthEnable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.LifeCycledFrameLayout;
import ie0.a;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.g;
import oh5.h;
import oh5.n;
import u75.r2;
import u75.t2;

/* loaded from: classes13.dex */
public final class t2 implements s95.m {

    /* renamed from: e */
    public static bd0.p1 f371181e;

    /* renamed from: h */
    public static j85.f f371184h;

    /* renamed from: i */
    public static o6 f371185i;

    /* renamed from: m */
    public static LifeCycledFrameLayout f371186m;

    /* renamed from: n */
    public static bd0.r1 f371187n;

    /* renamed from: o */
    public static final kotlinx.coroutines.x0 f371188o;

    /* renamed from: p */
    public static boolean f371189p;

    /* renamed from: q */
    public static boolean f371190q;

    /* renamed from: r */
    public static boolean f371191r;

    /* renamed from: s */
    public static boolean f371192s;

    /* renamed from: t */
    public static String f371193t;

    /* renamed from: u */
    public static volatile boolean f371194u;

    /* renamed from: v */
    public static final androidx.lifecycle.v f371195v;

    /* renamed from: d */
    public static final t2 f371180d = new t2();

    /* renamed from: f */
    public static final kotlinx.coroutines.sync.d f371182f = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: g */
    public static final j85.e f371183g = new j85.e(new y1(), new z1());

    static {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f371188o = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        f371192s = true;
        f371193t = "";
        f371195v = new androidx.lifecycle.v() { // from class: com.tencent.mm.voipmp.ILinkVoIPLauncher$smallViewObserver$1

            /* renamed from: d, reason: collision with root package name */
            public final g f200402d = h.a(r2.f371149d);

            @Override // androidx.lifecycle.v
            public void onStateChanged(y source, m event) {
                PowerManager.WakeLock wakeLock;
                o oVar;
                PowerManager.WakeLock wakeLock2;
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                m2.j("MicroMsg.ILinkVoIPLauncher", "on Ilink voip small view state changed " + event, null);
                m mVar = m.ON_PAUSE;
                g gVar = this.f200402d;
                if (mVar != event) {
                    if (m.ON_RESUME == event && ((PowerManager.WakeLock) ((n) gVar).getValue()).isHeld() && (wakeLock = (PowerManager.WakeLock) ((n) gVar).getValue()) != null) {
                        a.c(wakeLock, "com/tencent/mm/voipmp/ILinkVoIPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                        wakeLock.acquire();
                        a.f(wakeLock, "com/tencent/mm/voipmp/ILinkVoIPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                        return;
                    }
                    return;
                }
                if (((PowerManager.WakeLock) ((n) gVar).getValue()).isHeld() && (wakeLock2 = (PowerManager.WakeLock) ((n) gVar).getValue()) != null) {
                    a.c(wakeLock2, "com/tencent/mm/voipmp/ILinkVoIPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock2.release();
                    a.f(wakeLock2, "com/tencent/mm/voipmp/ILinkVoIPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
                r1 r1Var = t2.f371187n;
                if (r1Var == null || (oVar = r1Var.f14424e) == null) {
                    return;
                }
                oVar.c(this);
            }
        };
        com.tencent.mm.sdk.platformtools.m2.j("voipmp.systemauth", "VoIPMPSystemAuthNativeServiceAndroid launchOnAccountInitialized ...", null);
        com.tencent.mm.plugin.voipmp.platform.p0.f167284a = z75.l0.f442617a;
        com.tencent.mm.plugin.voipmp.platform.k0.f167280a = z75.m0.f442622a;
        q85.d dVar = q85.d.f333703a;
        q85.c cVar = q85.c.f333702a;
        q85.b bVar = q85.b.f333701a;
        dVar.w("MicroMsg.ILinkVoIPLogDelegate", "set logimpl", new Object[0]);
        n85.c.f309425a = dVar;
        dVar.i("MicroMsg.ILinkVoIPHost", "setImpl", new Object[0]);
        m85.a.f303587a = cVar;
        l85.c cVar2 = l85.c.f296746a;
        n85.c.f309425a.i("MicroMsg.GLEnvOp", "setImpl", new Object[0]);
        l85.c.f296747b = bVar;
    }

    public static final Object l(t2 t2Var, Continuation continuation) {
        t2Var.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d2(null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object n(u75.t2 r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.t2.n(u75.t2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void u(u75.t2 r23, android.content.Context r24, boolean r25, boolean r26, boolean r27, int r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.t2.u(u75.t2, android.content.Context, boolean, boolean, boolean, int, java.lang.Object):void");
    }

    @Override // s95.m
    public void Qa(Context context, List inviteUserList, boolean z16, String wxGroupId, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(inviteUserList, "inviteUserList");
        kotlin.jvm.internal.o.g(wxGroupId, "wxGroupId");
        if (v55.c1.f378898a.g(new RepairerConfigVoIPMPSystemAuthEnable()) != 1) {
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voipmp_systemauth_enable, false)) {
                z75.u uVar = z75.u.f442664a;
                if (!uVar.b(context)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "createNew: network error", null);
                    return;
                }
                String str = (String) ph5.n0.X(inviteUserList);
                if (str == null) {
                    str = "";
                }
                if (!uVar.a(context, str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "createNew: freq or balck list blocked", null);
                    return;
                }
                boolean zFa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new p1(context));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "checkMicroPhonePermission: " + zFa, null);
                if (zFa) {
                    if (z16) {
                        boolean zFa2 = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.CAMERA", 19, "", "", new m1(context));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "checkCameraPermission: " + zFa2, null);
                        if (!zFa2) {
                            return;
                        }
                    }
                    f371189p = z16;
                    f371190q = inviteUserList.size() > 2;
                    if (z18) {
                        f371192s = true;
                    }
                    kotlinx.coroutines.l.d(f371188o, null, null, new d1(inviteUserList, z16, wxGroupId, z17, null), 3, null);
                    return;
                }
                return;
            }
        }
        com.tencent.mm.plugin.voipmp.platform.e.f167270b.a(de4.x.VoIPMPSystemAuthRequestTypeMicrophone, new v1(context, z16, inviteUserList, wxGroupId, z17, z18));
    }

    @Override // s95.m
    public void S() {
        kotlinx.coroutines.l.d(f371188o, null, null, new k2(null), 3, null);
    }

    @Override // s95.m
    public void Wb() {
        j85.h hVar = j85.h.f278564a;
        j85.h.f278565b = false;
    }

    @Override // s95.m
    public boolean X0() {
        return f371183g.f14646b;
    }

    @Override // s95.m
    public boolean a1() {
        z75.c cVar = z75.c.f442578a;
        return z75.c.f442582e;
    }

    public final void b(Context context, List inviteUserList, boolean z16, String wxGroupId, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(inviteUserList, "inviteUserList");
        kotlin.jvm.internal.o.g(wxGroupId, "wxGroupId");
        z75.u uVar = z75.u.f442664a;
        if (!uVar.b(context)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "createNew: network error", null);
            return;
        }
        String str = (String) ph5.n0.X(inviteUserList);
        if (str == null) {
            str = "";
        }
        if (!uVar.a(context, str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "createNew: freq or balck list blocked", null);
            return;
        }
        f371189p = z16;
        f371190q = inviteUserList.size() > 2;
        if (z18) {
            f371192s = true;
        }
        kotlinx.coroutines.l.d(f371188o, null, null, new h1(inviteUserList, z16, wxGroupId, z17, null), 3, null);
    }

    @Override // s95.m
    public void cg(Context context, String toUser, boolean z16, boolean z17, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ILinkVoIPLauncher", "launchNotify", new Object[0]);
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = -1;
        flutterPageStyle.a(FlutterActivityLaunchConfigs.BackgroundMode.opaque);
        flutterPageStyle.f64128o = false;
        kotlinx.coroutines.l.d(f371188o, null, null, new a2(z17, context, flutterPageStyle, callback, null), 3, null);
    }

    public final void f(boolean z16, boolean z17) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "acceptCall: " + z17 + " and " + z16, null);
        o6 o6Var = f371185i;
        if (o6Var != null) {
            o6Var.stopRing();
        }
        o6 o6Var2 = f371185i;
        if (o6Var2 != null) {
            o6Var2.c(new j1(z16, z17));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "acceptCall: flutter plugin is null", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(android.content.Context r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "android.permission.RECORD_AUDIO"
            int r0 = u3.j.a(r6, r0)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L16
            if (r7 == 0) goto L14
            java.lang.String r7 = "android.permission.CAMERA"
            int r6 = u3.j.a(r6, r7)
            if (r6 != 0) goto L16
        L14:
            r6 = r1
            goto L17
        L16:
            r6 = r2
        L17:
            java.lang.Class<yt4.n0> r7 = yt4.n0.class
            bv4.m r0 = bv4.n0.c(r7)
            yt4.n0 r0 = (yt4.n0) r0
            yt4.h0 r3 = yt4.h0.CAMERA
            yt4.g0 r4 = yt4.g0.f439599g
            yt4.e1 r0 = (yt4.e1) r0
            boolean r0 = r0.sa(r3, r4)
            if (r0 == 0) goto L3d
            bv4.m r7 = bv4.n0.c(r7)
            yt4.n0 r7 = (yt4.n0) r7
            yt4.h0 r0 = yt4.h0.MICRO_PHONE
            yt4.e1 r7 = (yt4.e1) r7
            boolean r7 = r7.sa(r0, r4)
            if (r7 == 0) goto L3d
            r7 = r1
            goto L3e
        L3d:
            r7 = r2
        L3e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "businessPermissionCheck: vaPermission "
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r3 = " business "
            r0.append(r3)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.ILinkVoIPLauncher"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            if (r6 == 0) goto L5f
            if (r7 == 0) goto L5f
            goto L60
        L5f:
            r1 = r2
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.t2.o(android.content.Context, boolean):boolean");
    }

    public final void p(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "dismissAll: dismissPage " + z16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "dismissFloatCard: ", null);
        bd4.z0.c(f371183g, false, false, false, 7, null);
        q();
    }

    public final void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "dismissSmallWindow: ", null);
        LifeCycledFrameLayout lifeCycledFrameLayout = f371186m;
        if (lifeCycledFrameLayout != null) {
            ad4.b.f2556a.i2(lifeCycledFrameLayout);
        }
        f371186m = null;
        kotlinx.coroutines.l.d(f371188o, null, null, new x1(null), 3, null);
    }

    @Override // s95.m
    public void q7(byte[] buffer, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "receiveNotify: cancel " + z16 + ", autoBusy " + i16, null);
        kotlinx.coroutines.l.d(f371188o, null, null, new q2(z16, z17, buffer, i16, null), 3, null);
    }

    public final boolean r(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context);
        StringBuilder sb6 = new StringBuilder("floatWindowPermissionCheck: ");
        sb6.append(zYa);
        sb6.append('-');
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        sb6.append(xVar.f51246n);
        sb6.append('-');
        kotlin.jvm.internal.o.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power"), "null cannot be cast to non-null type android.os.PowerManager");
        sb6.append(!(!((PowerManager) r3).isInteractive()));
        sb6.append('-');
        kotlin.jvm.internal.o.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("keyguard"), "null cannot be cast to non-null type android.app.KeyguardManager");
        sb6.append(!((KeyguardManager) r1).inKeyguardRestrictedInputMode());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", sb6.toString(), null);
        if (zYa && xVar.f51246n) {
            kotlin.jvm.internal.o.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power"), "null cannot be cast to non-null type android.os.PowerManager");
            if (!(!((PowerManager) r10).isInteractive())) {
                Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("keyguard");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
                if (!((KeyguardManager) systemService).inKeyguardRestrictedInputMode()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Size s() {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int i16 = width > height ? height : width;
        if (width < height) {
            width = height;
        }
        return new Size(i16, width);
    }

    public final void t(boolean z16) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "hangupCall:" + z16 + ' ', null);
        o6 o6Var = f371185i;
        if (o6Var != null) {
            o6Var.stopRing();
        }
        o6 o6Var2 = f371185i;
        if (o6Var2 != null) {
            o6Var2.endRing(true);
        }
        o6 o6Var3 = f371185i;
        if (o6Var3 != null) {
            o6Var3.c(new c2(z16));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ILinkVoIPLauncher", "hangupCall: flutter plugin is null", null);
        }
    }

    public final void v(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "launchSmallWindow, videoCall: " + z16 + "\uff0cmultitalk:" + f371190q, null);
        ad4.c cVar = ad4.b.f2556a;
        cVar.getClass();
        if (cVar.B1() && cVar.f87720d.H == (z16 ? 4 : 8)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "voip small window is already shown, skip launch small window", null);
            return;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        kotlinx.coroutines.l.d(f371188o, null, null, new h2(new LifeCycledFrameLayout(context2, null, 2, null), z16, null), 3, null);
    }

    public final void w(String username, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(username, "username");
        o6 o6Var = f371185i;
        if (o6Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "startRingWithFloatCard() called with: username = " + username + ", videoCall = " + z16 + ", outCall = " + z17, null);
            if (o6Var.K.f166484d) {
                return;
            }
            if (o6Var.d().y0() && !z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "use bluetooth quick connect, block ring", null);
                return;
            }
            com.tencent.mm.plugin.voip.model.g2 g2Var = o6Var.K;
            long j16 = j85.h.f278568e;
            int i16 = o6Var.d().f371053c;
            g2Var.b(username, z16, z17, j16, i16 != -1 ? i16 == 1 : !(!z16 && z17));
        }
    }
}
