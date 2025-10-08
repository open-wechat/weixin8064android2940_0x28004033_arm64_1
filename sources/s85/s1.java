package s85;

import ad4.b;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import com.tencent.mm.autogen.mmdata.rpt.VoIPShortcutAnswerReportStruct;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.voip.widget.VoipNewForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.voipmp.LifeCycledFrameLayout;
import com.tencent.mm.voipmp.v2.VoIPMPLauncher$smallViewObserver$1;
import ie0.a;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r3;
import nt0.g9;
import oh5.g;
import oh5.h;
import oh5.n;
import s85.r1;
import s85.s1;

/* loaded from: classes13.dex */
public final class s1 implements s95.o {

    /* renamed from: d */
    public static final s1 f353982d = new s1();

    /* renamed from: e */
    public static final kotlinx.coroutines.x0 f353983e;

    /* renamed from: f */
    public static final oh5.g f353984f;

    /* renamed from: g */
    public static bd0.p1 f353985g;

    /* renamed from: h */
    public static q0 f353986h;

    /* renamed from: i */
    public static TextureRegistry f353987i;

    /* renamed from: m */
    public static bd0.r1 f353988m;

    /* renamed from: n */
    public static LifeCycledFrameLayout f353989n;

    /* renamed from: o */
    public static Intent f353990o;

    /* renamed from: p */
    public static final kotlinx.coroutines.sync.d f353991p;

    /* renamed from: q */
    public static final VoIPMPLauncher$smallViewObserver$1 f353992q;

    static {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f353983e = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a.plus(r3.a(null, 1, null)));
        f353984f = oh5.h.a(f1.f353891d);
        new AtomicInteger(0);
        f353991p = kotlinx.coroutines.sync.l.a(false, 1, null);
        f353992q = new androidx.lifecycle.v() { // from class: com.tencent.mm.voipmp.v2.VoIPMPLauncher$smallViewObserver$1

            /* renamed from: d */
            public final g f200428d = h.a(r1.f353976d);

            @Override // androidx.lifecycle.v
            public void onStateChanged(y source, m event) {
                PowerManager.WakeLock wakeLock;
                o oVar;
                kotlin.jvm.internal.o.g(source, "source");
                kotlin.jvm.internal.o.g(event, "event");
                m2.j("MicroMsg.VoIPMP.Launcher", "on Ilink voip small view state changed " + event, null);
                m mVar = m.ON_PAUSE;
                g gVar = this.f200428d;
                if (mVar != event) {
                    if (m.ON_RESUME != event || (wakeLock = (PowerManager.WakeLock) ((n) gVar).getValue()) == null) {
                        return;
                    }
                    a.c(wakeLock, "com/tencent/mm/voipmp/v2/VoIPMPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                    wakeLock.acquire();
                    a.f(wakeLock, "com/tencent/mm/voipmp/v2/VoIPMPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                    return;
                }
                PowerManager.WakeLock wakeLock2 = (PowerManager.WakeLock) ((n) gVar).getValue();
                if (wakeLock2 != null) {
                    a.c(wakeLock2, "com/tencent/mm/voipmp/v2/VoIPMPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock2.release();
                    a.f(wakeLock2, "com/tencent/mm/voipmp/v2/VoIPMPLauncher$smallViewObserver$1", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
                bd0.r1 r1Var = s1.f353988m;
                if (r1Var == null || (oVar = r1Var.f14424e) == null) {
                    return;
                }
                oVar.c(this);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(s85.s1 r6, kotlin.coroutines.Continuation r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof s85.x0
            if (r0 == 0) goto L16
            r0 = r7
            s85.x0 r0 = (s85.x0) r0
            int r1 = r0.f354018f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f354018f = r1
            goto L1b
        L16:
            s85.x0 r0 = new s85.x0
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f354016d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f354018f
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto La2
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            bd0.p1 r7 = s85.s1.f353985g
            if (r7 != 0) goto La2
            java.lang.String r7 = "MicroMsg.VoIPMP.Launcher"
            java.lang.String r2 = "launchFlutter"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r4)
            s85.q0 r7 = s85.s1.f353986h
            if (r7 != 0) goto L4c
            s85.q0 r7 = new s85.q0
            r7.<init>()
            s85.s1.f353986h = r7
        L4c:
            java.lang.Class<b10.y> r7 = b10.y.class
            bv4.m r7 = bv4.n0.c(r7)
            b10.y r7 = (b10.y) r7
            a10.s0 r7 = (a10.s0) r7
            bd0.q r7 = r7.ma()
            bd0.p1 r2 = new bd0.p1
            s85.q0 r4 = s85.s1.f353986h
            kotlin.jvm.internal.o.d(r4)
            java.util.List r4 = ph5.b0.c(r4)
            java.lang.String r5 = "voipmp"
            r2.<init>(r7, r5, r4)
            java.lang.Class<ed0.k> r7 = ed0.k.class
            bv4.m r7 = bv4.n0.c(r7)
            ed0.k r7 = (ed0.k) r7
            ed0.i r7 = (ed0.i) r7
            java.util.List r7 = r7.aa()
            r2.a(r7)
            java.lang.Class<ir2.g> r7 = ir2.g.class
            bv4.m r7 = bv4.n0.c(r7)
            ir2.g r7 = (ir2.g) r7
            hr2.e r7 = (hr2.e) r7
            java.util.List r7 = r7.da()
            r2.a(r7)
            r2.b(r6)
            s85.s1.f353985g = r2
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r0.f354018f = r3
            java.lang.String r7 = "/"
            java.lang.Object r6 = r2.n(r7, r6, r0)
            if (r6 != r1) goto La2
            goto Lb1
        La2:
            io.flutter.view.TextureRegistry r6 = s85.s1.f353987i
            if (r6 == 0) goto Laf
            s85.s1 r7 = s85.s1.f353982d
            s85.p0 r7 = r7.l()
            r7.E0(r6)
        Laf:
            oh5.f0 r1 = oh5.f0.f319900a
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.s1.b(s85.s1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // s95.o
    public void Ag(de4.t roomType) {
        kotlin.jvm.internal.o.g(roomType, "roomType");
        kotlinx.coroutines.l.d(f353983e, null, null, new w0(roomType, null), 3, null);
    }

    @Override // s95.o
    public void B0() {
        z85.b.f442850a.c(true);
    }

    @Override // s95.o
    public void B2() {
        m2.j("MicroMsg.VoIPMP.Launcher", "releaseFlutterTextureRegister", null);
        p0 p0VarL = l();
        p0VarL.f353958r = false;
        m2.j("MicroMsg.VoIPMP.CoreV2", "release engine", null);
        p0VarL.f353948h.e();
    }

    @Override // s95.o
    public boolean E8() {
        boolean zG = com.tencent.mm.plugin.voipmp.platform.f0.f167272b.g();
        m2.j("MicroMsg.VoIPImplUtil", "checkCanUseImpl ret = " + zG, null);
        return zG;
    }

    @Override // s95.o
    public void Ea() {
        p0 p0VarL = l();
        if (p0VarL == null || p0VarL.G == null) {
            return;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "checkUnLaunchInComingCard, hasAttachEngine:" + p0VarL.f353958r + ", handlerSubCallParam:" + p0VarL.H, null);
        if (p0VarL.f353958r && !p0VarL.H) {
            m2.s("MicroMsg.VoIPMP.CoreV2", "skip handle execution due to engine attached", null);
            p0VarL.H(p0VarL.f353942b, p0VarL.f353943c == de4.s.MP_ROOM_ROLE_CALLER);
            p0VarL.G = null;
        } else {
            m2.j("MicroMsg.VoIPMP.CoreV2", "delay launch incoming card due to resume", null);
            di5.a aVar = p0VarL.G;
            if (aVar != null) {
            }
            p0VarL.G = null;
            p0VarL.H = false;
        }
    }

    @Override // s95.o
    public boolean Kc() {
        de4.n nVar;
        p0 p0VarL = l();
        return (p0VarL == null || (nVar = p0VarL.f353945e) == null || nVar == de4.n.MAIN_UI_CALL_END) ? false : true;
    }

    @Override // s95.o
    public void Lc() {
        m2.j("MicroMsg.VoIPMP.Launcher", "dismissSmallWindow: ", null);
        LifeCycledFrameLayout lifeCycledFrameLayout = f353989n;
        if (lifeCycledFrameLayout != null) {
            ad4.b.f2556a.i2(lifeCycledFrameLayout);
        }
        f353989n = null;
        bd0.r1 r1Var = f353988m;
        if (r1Var != null) {
            r1Var.a();
        }
    }

    @Override // s95.o
    public void Lf(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlinx.coroutines.l.d(f353983e, null, null, new z0(z16, context, null), 3, null);
    }

    @Override // s95.o
    public void Lg() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - acceptByShortCut", null);
            if (p0VarL.A0()) {
                p0VarL.B = true;
                long j16 = p0VarL.f353964x;
                long j17 = p0VarL.f353965y;
                long j18 = p0VarL.f353942b.f210766d;
                boolean zG = p0VarL.g();
                boolean z16 = p0VarL.B;
                VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
                voIPShortcutAnswerReportStruct.f58752d = j16;
                voIPShortcutAnswerReportStruct.f58753e = j17;
                voIPShortcutAnswerReportStruct.f58754f = (int) j18;
                voIPShortcutAnswerReportStruct.f58755g = zG ? 1 : 0;
                voIPShortcutAnswerReportStruct.f58756h = z16 ? 1 : 0;
                voIPShortcutAnswerReportStruct.f58757i = 0;
                voIPShortcutAnswerReportStruct.o();
                voIPShortcutAnswerReportStruct.k();
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new i(p0VarL, null), 3, null);
        }
    }

    @Override // s95.o
    public void M3(String createUser, ArrayList inviteUser, boolean z16) {
        kotlin.jvm.internal.o.g(createUser, "createUser");
        kotlin.jvm.internal.o.g(inviteUser, "inviteUser");
        o();
        m2.j("MicroMsg.VoIPMP.Launcher", "launhc voip " + createUser + " and " + z16, null);
        kotlinx.coroutines.l.d(f353983e, null, null, new c1(createUser, null), 3, null);
        com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
        f0Var.k(n(), d1.f353875a);
        f0Var.h(createUser, inviteUser, z16, "", (long) z75.u.f442664a.f(), false, e1.f353882a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    @Override // s95.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object O3(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof s85.s0
            if (r0 == 0) goto L13
            r0 = r8
            s85.s0 r0 = (s85.s0) r0
            int r1 = r0.f353981g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f353981g = r1
            goto L18
        L13:
            s85.s0 r0 = new s85.s0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f353979e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f353981g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r0 = r0.f353978d
            s85.s1 r0 = (s85.s1) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "MicroMsg.VoIPMP.Launcher"
            java.lang.String r2 = "callEnd release flutter"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r4)
            r7.stopContinuousTask()
            s85.p0 r8 = r7.l()
            boolean r2 = r8.I
            if (r2 != 0) goto L6d
            java.lang.ref.WeakReference r2 = r8.f353953m
            if (r2 == 0) goto L6d
            java.lang.Object r2 = r2.get()
            android.app.Activity r2 = (android.app.Activity) r2
            if (r2 == 0) goto L6d
            boolean r5 = r2.isFinishing()
            if (r5 != 0) goto L6b
            boolean r5 = r2.isDestroyed()
            if (r5 != 0) goto L6b
            java.lang.String r5 = "MicroMsg.VoIPMP.CoreV2"
            java.lang.String r6 = "checkAndFinishActivity finishActivity"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            r2.finish()
        L6b:
            r8.f353953m = r4
        L6d:
            bd0.p1 r8 = s85.s1.f353985g
            if (r8 == 0) goto L7c
            r0.f353978d = r7
            r0.f353981g = r3
            java.lang.Object r8 = r8.h(r7, r0)
            if (r8 != r1) goto L7c
            return r1
        L7c:
            s85.s1.f353985g = r4
            s85.s1.f353987i = r4
            s85.s1.f353986h = r4
            com.tencent.mm.autogen.events.VoipCustomEvent r8 = new com.tencent.mm.autogen.events.VoipCustomEvent
            r8.<init>()
            dl.w00 r0 = r8.f52285g
            java.lang.String r1 = "Voip_End"
            r0.f214435a = r1
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r8.b(r0)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.s1.O3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // s95.o
    public boolean P2() {
        return E8();
    }

    @Override // s95.o
    public void Pe() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            boolean z16 = p0VarL.f353954n.f421547c.f14646b;
            boolean zX4 = ((s95.o) bv4.n0.c(s95.o.class)).x4();
            StringBuilder sb6 = new StringBuilder("on resume page, hasInComingCard:");
            sb6.append(p0VarL.G != null);
            sb6.append(", isCardModeShow:");
            sb6.append(z16);
            sb6.append(", isFloatUIVisible:");
            sb6.append(zX4);
            sb6.append(", resumingPage:");
            sb6.append(p0VarL.f353957q);
            m2.j("MicroMsg.VoIPMP.CoreV2", sb6.toString(), null);
            if (z16 || zX4 || p0VarL.f353957q) {
                return;
            }
            bv4.m mVarC = bv4.n0.c(s95.o.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s95.o.Rc((s95.o) mVarC, context, false, 2, null);
            p0VarL.f353957q = true;
        }
    }

    @Override // s95.o
    public void Pg(String toUser, boolean z16, int i16, long j16, long j17, long j18, int i17) {
        String string;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("MicroMsg.VoIPMP.Launcher", "insertMsg() called with: toUser = " + toUser + ", caller = " + z16 + ", roomType = " + i16 + ", timeInSec = " + j16 + ", inviteId = " + j17 + ", roomId = " + j18 + ", msgType = " + i17, null);
        SparseArray sparseArray = u85.b.f371552a;
        int i18 = (int) j16;
        long j19 = (long) i17;
        u85.a aVar = (u85.a) u85.b.f371552a.get((int) j19);
        if (aVar == null) {
            m2.e("MicroMsg.VoIPMPBubbleHelper", "insertMsg: can not get msgInfo for type " + j19, null);
            return;
        }
        if (i16 > 2) {
            m2.s("MicroMsg.VoIPMPBubbleHelper", "insertMsg: unknown room type", null);
            return;
        }
        boolean z17 = false;
        boolean z18 = i16 == 1;
        i8 i8Var = new i8();
        i8Var.h1(g9.o(toUser));
        i8Var.setType(50);
        i8Var.g1(z18 ? "voip_content_video" : "voip_content_voice");
        i8Var.G1(toUser);
        i8Var.p1(z16 ? 1 : 0);
        i8Var.C1(aVar.f371550d ? 3 : 6);
        if (aVar.f371551e && i18 > 0) {
            z17 = true;
        }
        if (z17) {
            Context context = a3.f181960a;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i18 / 60), Integer.valueOf(i18 % 60)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            string = context.getString(aVar.f371548b, str);
        } else {
            string = a3.f181960a.getString(aVar.f371549c);
        }
        i8Var.r3(string);
        m2.j("MicroMsg.VoIPMPBubbleHelper", "innerInsertMsg: insert msg result " + com.tencent.mm.plugin.voip.model.j0.f166632a.l(new com.tencent.mm.plugin.voip.model.k0(j18, 0L, j17, toUser, z18, z16), i8Var), null);
    }

    @Override // s95.o
    public void S() {
        if (l() != null) {
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.t(x.f354015a);
        }
    }

    @Override // s95.o
    public void U9() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - rejectByShortCut", null);
            if (p0VarL.A0()) {
                p0VarL.B = true;
                if (p0VarL.f353966z) {
                    if (p0VarL.f353963w >= 4) {
                        long j16 = p0VarL.f353964x;
                        long j17 = p0VarL.f353965y;
                        long j18 = p0VarL.f353942b.f210766d;
                        boolean zG = p0VarL.g();
                        boolean z16 = p0VarL.B;
                        boolean z17 = p0VarL.f353966z;
                        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
                        voIPShortcutAnswerReportStruct.f58752d = j16;
                        voIPShortcutAnswerReportStruct.f58753e = j17;
                        voIPShortcutAnswerReportStruct.f58754f = (int) j18;
                        voIPShortcutAnswerReportStruct.f58755g = zG ? 1 : 0;
                        voIPShortcutAnswerReportStruct.f58756h = z16 ? 1 : 0;
                        voIPShortcutAnswerReportStruct.f58757i = z17 ? 6 : 1;
                        voIPShortcutAnswerReportStruct.o();
                        voIPShortcutAnswerReportStruct.k();
                    } else {
                        long j19 = p0VarL.f353964x;
                        long j26 = p0VarL.f353965y;
                        long j27 = p0VarL.f353942b.f210766d;
                        boolean zG2 = p0VarL.g();
                        boolean z18 = p0VarL.B;
                        VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct2 = new VoIPShortcutAnswerReportStruct();
                        voIPShortcutAnswerReportStruct2.f58752d = j19;
                        voIPShortcutAnswerReportStruct2.f58753e = j26;
                        voIPShortcutAnswerReportStruct2.f58754f = (int) j27;
                        voIPShortcutAnswerReportStruct2.f58755g = zG2 ? 1 : 0;
                        voIPShortcutAnswerReportStruct2.f58756h = z18 ? 1 : 0;
                        voIPShortcutAnswerReportStruct2.f58757i = 5;
                        voIPShortcutAnswerReportStruct2.o();
                        voIPShortcutAnswerReportStruct2.k();
                    }
                } else if (p0VarL.f353963w >= 4) {
                    long j28 = p0VarL.f353964x;
                    long j29 = p0VarL.f353965y;
                    long j36 = p0VarL.f353942b.f210766d;
                    boolean zG3 = p0VarL.g();
                    boolean z19 = p0VarL.B;
                    boolean z26 = p0VarL.f353966z;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct3 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct3.f58752d = j28;
                    voIPShortcutAnswerReportStruct3.f58753e = j29;
                    voIPShortcutAnswerReportStruct3.f58754f = (int) j36;
                    voIPShortcutAnswerReportStruct3.f58755g = zG3 ? 1 : 0;
                    voIPShortcutAnswerReportStruct3.f58756h = z19 ? 1 : 0;
                    voIPShortcutAnswerReportStruct3.f58757i = z26 ? 6 : 1;
                    voIPShortcutAnswerReportStruct3.o();
                    voIPShortcutAnswerReportStruct3.k();
                } else {
                    long j37 = p0VarL.f353964x;
                    long j38 = p0VarL.f353965y;
                    long j39 = p0VarL.f353942b.f210766d;
                    boolean zG4 = p0VarL.g();
                    boolean z27 = p0VarL.B;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct4 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct4.f58752d = j37;
                    voIPShortcutAnswerReportStruct4.f58753e = j38;
                    voIPShortcutAnswerReportStruct4.f58754f = (int) j39;
                    voIPShortcutAnswerReportStruct4.f58755g = zG4 ? 1 : 0;
                    voIPShortcutAnswerReportStruct4.f58756h = z27 ? 1 : 0;
                    voIPShortcutAnswerReportStruct4.f58757i = 2;
                    voIPShortcutAnswerReportStruct4.o();
                    voIPShortcutAnswerReportStruct4.k();
                }
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new j0(p0VarL, null), 3, null);
        }
    }

    @Override // s95.o
    public void V0() {
        m2.j("vqm", "release account ...", null);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.D();
        z75.j0.f442609b.a().a();
    }

    @Override // s95.o
    public void Wf(String sgSubType, String newxmlMsg, long j16) {
        kotlin.jvm.internal.o.g(sgSubType, "sgSubType");
        kotlin.jvm.internal.o.g(newxmlMsg, "newxmlMsg");
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.c(newxmlMsg, sgSubType, j16, r0.f353975a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006b  */
    @Override // s95.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Wg(java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r13, r0)
            s85.p0 r0 = r12.l()
            if (r0 == 0) goto Lad
            w85.c r1 = r0.f353952l
            r1.getClass()
            fd4.f r1 = fd4.f.f227957a
            boolean r1 = r1.b()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L21
            boolean r1 = fd4.f.f227962f
            if (r1 != 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = r3
        L22:
            r4 = 0
            if (r1 == 0) goto L74
            fd4.e r1 = fd4.e.f227951a
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.a3.e()
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r5, r3)
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.k2.n(r1, r5)
            if (r1 == 0) goto L60
            int r5 = r1.length()
            if (r5 <= 0) goto L41
            r5 = r2
            goto L42
        L41:
            r5 = r3
        L42:
            if (r5 == 0) goto L60
            java.lang.String r5 = "zh_CN"
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L61
            java.lang.String r5 = "zh_TW"
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L61
            java.lang.String r5 = "zh_HK"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L60
            goto L61
        L60:
            r2 = r3
        L61:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L74
            java.lang.String r13 = "MicroMsg.VoIPMP.CoreV2"
            java.lang.String r14 = "use bluetooth quick connect, block ring"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r14, r4)
            goto Lad
        L74:
            r8 = 0
            t85.t r1 = r0.f353946f
            boolean r11 = r1.a(r14, r3)
            p95.e r5 = r0.f353947g
            r5.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "startRingWithFloatCard() called with: username = "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = ", videoCall = "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = ", outCall = false"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.VoIPMPRingtoneController"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            boolean r0 = r5.f325897e
            if (r0 == 0) goto La6
            goto Lad
        La6:
            long r9 = z85.b.f442854e
            r6 = r13
            r7 = r14
            r5.a(r6, r7, r8, r9, r11)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.s1.Wg(java.lang.String, boolean):void");
    }

    @Override // s95.o
    public boolean X0() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            return p0VarL.f353954n.f421547c.f14646b;
        }
        return false;
    }

    @Override // s95.o
    public boolean a1() {
        de4.n nVar;
        p0 p0VarL = l();
        return (p0VarL == null || (nVar = p0VarL.f353945e) == null || nVar != de4.n.MAIN_UI_TALKING) ? false : true;
    }

    @Override // s95.o
    public void a2(int i16) {
        kotlinx.coroutines.l.d(f353983e, null, null, new j1(i16, null), 3, null);
    }

    @Override // s95.o
    public void bg(int i16) {
        kotlinx.coroutines.l.d(f353983e, null, null, new n1(i16, null), 3, null);
    }

    @Override // s95.o
    public void c6(int i16) {
        kotlinx.coroutines.l.d(f353983e, null, null, new h1(i16, null), 3, null);
    }

    @Override // s95.o
    public void d2(Context context, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.o("MicroMsg.VoIPMP.Launcher", "launchNotify", new Object[0]);
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        flutterPageStyle.f64121e = -1;
        flutterPageStyle.a(FlutterActivityLaunchConfigs.BackgroundMode.opaque);
        flutterPageStyle.f64128o = false;
        kotlinx.coroutines.l.d(f353983e, null, null, new t0(callback, context, flutterPageStyle, this, null), 3, null);
    }

    public final boolean f() {
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        StringBuilder sb6 = new StringBuilder("floatWindowPermissionCheck: ");
        sb6.append(zYa);
        sb6.append('-');
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        sb6.append(xVar.f51246n);
        sb6.append('-');
        kotlin.jvm.internal.o.e(a3.f181960a.getSystemService("power"), "null cannot be cast to non-null type android.os.PowerManager");
        sb6.append(!(!((PowerManager) r4).isInteractive()));
        sb6.append('-');
        kotlin.jvm.internal.o.e(a3.f181960a.getSystemService("keyguard"), "null cannot be cast to non-null type android.app.KeyguardManager");
        sb6.append(!((KeyguardManager) r2).inKeyguardRestrictedInputMode());
        m2.j("MicroMsg.VoIPMP.Launcher", sb6.toString(), null);
        if (zYa && xVar.f51246n) {
            kotlin.jvm.internal.o.e(a3.f181960a.getSystemService("power"), "null cannot be cast to non-null type android.os.PowerManager");
            if (!(!((PowerManager) r0).isInteractive())) {
                Object systemService = a3.f181960a.getSystemService("keyguard");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
                if (!((KeyguardManager) systemService).inKeyguardRestrictedInputMode()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // s95.o
    public boolean f9(String caller, boolean z16) {
        kotlin.jvm.internal.o.g(caller, "caller");
        z75.u uVar = z75.u.f442664a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!uVar.a(context, caller)) {
            m2.e("MicroMsg.VoIPMP.Launcher", "createNew: freq or balck list blocked", null);
            return false;
        }
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a);
        m2.j("MicroMsg.VoIPMP.Launcher", "floatWindowPermissionCheck: " + zYa, null);
        if (!zYa) {
            return false;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context2 = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context2, "android.permission.RECORD_AUDIO", true)) {
            return false;
        }
        if (!z16) {
            return true;
        }
        h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
        Context context3 = a3.f181960a;
        ((g70.f) jVar2).getClass();
        return pp4.u.d(context3, "android.permission.CAMERA", true);
    }

    @Override // s95.o
    public Object fh(Continuation continuation) {
        l().f353959s.decrementAndGet();
        return oh5.f0.f319900a;
    }

    @Override // s95.o
    public void h5(boolean z16) {
        kotlinx.coroutines.l.d(f353983e, null, null, new p1(z16, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0050  */
    @Override // s95.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void hd() {
        /*
            Method dump skipped, instructions count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.s1.hd():void");
    }

    @Override // s95.o
    public void jb(TextureRegistry flutterTextureRegisterHelper) {
        kotlin.jvm.internal.o.g(flutterTextureRegisterHelper, "flutterTextureRegisterHelper");
        m2.j("MicroMsg.VoIPMP.Launcher", "registerFlutterTextureRegister", null);
        f353987i = flutterTextureRegisterHelper;
        l().f353948h.f1931j = 0;
        l().E0(flutterTextureRegisterHelper);
    }

    @Override // s95.o
    public void jc() {
        de4.n nVar;
        p0 p0VarL = l();
        if (p0VarL == null || (nVar = p0VarL.f353945e) == null) {
            return;
        }
        p0VarL.f353952l.getClass();
        int iOrdinal = nVar.ordinal();
        if (iOrdinal == 0) {
            fd4.f.f227957a.f();
            return;
        }
        if (iOrdinal == 1) {
            fd4.f.f227957a.c();
        } else if (iOrdinal == 2) {
            fd4.f.f227957a.d();
        } else {
            if (iOrdinal != 3) {
                return;
            }
            fd4.f.f227957a.e();
        }
    }

    @Override // s95.o
    public void k2() {
        m2.j("MicroMsg.VoIPMP.Launcher", "closeReceiverBanner", null);
        p0 p0VarL = l();
        if (p0VarL != null) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new q(p0VarL, null), 3, null);
        }
    }

    @Override // s95.o
    public boolean kc() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            return p0VarL.f353948h.c();
        }
        return false;
    }

    public final p0 l() {
        return (p0) f353984f.getValue();
    }

    public final de4.a0 n() {
        de4.k kVar = de4.k.MP_UNKOWN;
        d3 d3VarH = nt0.w1.h();
        boolean z16 = false;
        int i16 = d3VarH != null ? d3VarH.I : 0;
        if (i16 == 1) {
            kVar = de4.k.MP_MALE;
        } else if (i16 == 2) {
            kVar = de4.k.MP_FEMALE;
        }
        de4.a0 a0Var = new de4.a0();
        a0Var.f210616f = nt0.w1.d();
        boolean[] zArr = a0Var.f210620m;
        zArr[3] = true;
        a0Var.f210617g = kVar;
        zArr[4] = true;
        a0Var.f210614d = nt0.w1.s();
        zArr[1] = true;
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String strS = nt0.w1.s();
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        a0Var.f210615e = com.tencent.mm.modelavatar.g.c(strS, true, false);
        zArr[2] = true;
        if (d3.d4(nt0.w1.h().h1()) && nt0.w1.h().B1 != 0) {
            z16 = true;
        }
        a0Var.f210618h = z16;
        zArr[5] = true;
        return a0Var;
    }

    @Override // s95.o
    public void n1() {
        p0 p0VarL = l();
        if (p0VarL != null) {
            p0VarL.f353953m = null;
        }
        f353990o = null;
    }

    public final void o() {
        ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
        com.tencent.mm.plugin.voipmp.platform.i0 i0Var = i2.f353904a;
        p0 service = l();
        kotlin.jvm.internal.o.g(service, "service");
        i2.f353906c = service;
        m2.j("voipmp.systemauth", "VoIPMPSystemAuthNativeServiceAndroid launchOnAccountInitialized ...", null);
        com.tencent.mm.plugin.voipmp.platform.p0.f167284a = z75.l0.f442617a;
        com.tencent.mm.plugin.voipmp.platform.k0.f167280a = z75.m0.f442622a;
        z75.j0.f442609b.a().getClass();
        kotlin.jvm.internal.o.f(com.tencent.mm.plugin.vqm.a.f167286b, "getInstance(...)");
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.l();
        m2.j("MicroMsg.VoIPMP.Launcher", "blackscreen: initVoIPMPService: " + this + ", " + l(), null);
    }

    @Override // s95.o
    public void qa(String username, de4.t roomType) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(roomType, "roomType");
        z85.b bVar = z85.b.f442850a;
        boolean z16 = true;
        boolean z17 = roomType == de4.t.MP_ROOM_TYPE_VIDEO;
        if (roomType != de4.t.MP_ROOM_TYPE_TRANS_MUTLTI && roomType != de4.t.MP_ROOM_TYPE_MULTI_TALK) {
            z16 = false;
        }
        bVar.d(username, z17, z16, false);
    }

    @Override // s95.o
    public void s6(boolean z16) {
        m2.j("MicroMsg.VoIPMP.Launcher", "switchAudioPlayerMute " + z16, null);
        p0 p0VarL = l();
        if (p0VarL != null && js4.d.b() && js4.d.g()) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "switchAudioPlayerMute " + z16, null);
            t85.t tVar = p0VarL.f353946f;
            tVar.getClass();
            m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "switchAudioPlayerMute " + z16, null);
            tVar.f362417g = z16;
            ((t85.y) tVar.b()).f362430c = z16;
        }
    }

    @Override // s95.o
    public void showFinishCallFloatCard(String caller) {
        kotlin.jvm.internal.o.g(caller, "caller");
        m2.j("MicroMsg.VoIPMP.Launcher", "showFinishCallFloatCard() called with: callerUsername = ".concat(caller), null);
        if (f()) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new q1(caller, null), 3, null);
        } else {
            m2.s("MicroMsg.VoIPMP.Launcher", "showFinishCallFloatCard: no float card permission", null);
        }
    }

    @Override // s95.o
    public void stopContinuousTask() {
        Object objM311constructorimpl;
        z85.b bVar = z85.b.f442850a;
        m2.o("MicroMsg.VoIPMPVoIPNotificationHelper", "unbindService: isBindVoIPForegroundService " + z85.b.f442851b, new Object[0]);
        if (eo.h.c(26)) {
            z85.b.f442853d = null;
            z85.b.f442852c = 0;
            try {
                Result.Companion companion = Result.INSTANCE;
                a3.f181960a.stopService(new Intent(a3.f181960a, (Class<?>) VoipNewForegroundService.class));
                objM311constructorimpl = Result.m311constructorimpl(Boolean.FALSE);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.e("MicroMsg.VoIPMPVoIPNotificationHelper", "unbindService: unbind error ", thM314exceptionOrNullimpl);
                objM311constructorimpl = Boolean.TRUE;
            }
            z85.b.f442851b = ((Boolean) objM311constructorimpl).booleanValue();
        }
    }

    @Override // s95.o
    public boolean u1() {
        de4.t tVar;
        p0 p0VarL = l();
        return p0VarL == null || (tVar = p0VarL.f353942b) == de4.t.MP_ROOM_TYPE_MULTI_TALK || tVar == de4.t.MP_ROOM_TYPE_TRANS_MUTLTI;
    }

    @Override // s95.o
    public void u2(long j16, long j17, long j18) {
        m2.j("MicroMsg.VoIPMP.Launcher", "reportIDKey() called with: id = " + j16 + ", key = " + j17 + ", value = " + j18, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j16, j17, j18, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s95.o
    public void v4(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        kotlin.jvm.internal.o.g(binding, "binding");
        final p0 p0VarL = l();
        if (p0VarL != null) {
            WeakReference weakReference = new WeakReference(binding.getActivity());
            p0VarL.f353953m = weakReference;
            final Activity activity = (Activity) weakReference.get();
            if (activity != 0) {
                activity.getIntent();
                androidx.lifecycle.y yVar = activity instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) activity : null;
                if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
                    lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.mm.voipmp.v2.VoIPMPCoreV2$onActivityInit$1

                        /* renamed from: d, reason: collision with root package name */
                        public boolean f200425d;

                        @l0(m.ON_CREATE)
                        public final void onCreate() {
                            this.f200425d = true;
                        }

                        @l0(m.ON_DESTROY)
                        public final void onDestroy() {
                            this.f200425d = false;
                            p0VarL.I = false;
                        }

                        @l0(m.ON_PAUSE)
                        public final void onPause() {
                            b.f2556a.F1();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
                        @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final void onResume() {
                            /*
                                Method dump skipped, instructions count: 235
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.voipmp.v2.VoIPMPCoreV2$onActivityInit$1.onResume():void");
                        }
                    });
                }
            }
        }
        f353990o = binding.getActivity().getIntent();
    }

    @Override // s95.o
    public boolean x4() {
        return f353989n != null;
    }

    @Override // s95.o
    public void x5(String msgSubType, String newxmlMsg, long j16, String username, de4.b notifyFrom) {
        kotlin.jvm.internal.o.g(msgSubType, "msgSubType");
        kotlin.jvm.internal.o.g(newxmlMsg, "newxmlMsg");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(notifyFrom, "notifyFrom");
        o();
        l().B0();
        com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
        f0Var.k(n(), k1.f353915a);
        f0Var.x(newxmlMsg, msgSubType, j16, username, notifyFrom, l1.f353920a);
    }

    @Override // s95.o
    public void yh(Context context, int i16, de4.t roomType, long j16, long j17, String username, ArrayList arrayList, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(roomType, "roomType");
        kotlin.jvm.internal.o.g(username, "username");
        kotlinx.coroutines.l.d(f353983e, null, null, new b1(username, z16, context, roomType, i16, j17, j16, arrayList, null), 3, null);
    }

    @Override // s95.o
    public void zd(boolean z16) {
        z85.b bVar = z85.b.f442850a;
        z85.b.f442851b = z16;
        if (z16) {
            z85.b.f442852c |= 1;
        }
    }
}
