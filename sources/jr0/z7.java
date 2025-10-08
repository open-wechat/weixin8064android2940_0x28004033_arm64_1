package jr0;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.maas.MJMaasVersion;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.camstudio.MJAIGCBridgeService;
import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.camstudio.MJCamLyricsStyle;
import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.camstudio.MJCaptureSession;
import com.tencent.maas.camstudio.MJRecordingResultTraits;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJSpatialInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingTextureMode;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import js0.k8;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.ul5;
import wq4.v76;
import wq4.vt2;
import wq4.za6;

/* loaded from: classes6.dex */
public final class z7 implements ki3.r2 {
    public static final ReentrantLock P1;
    public static final Condition Q1;
    public static final MJCamLyricsStyle R1;
    public final oh5.g A;
    public volatile boolean A1;
    public final oh5.g B;
    public Long B1;
    public final oh5.g C;
    public volatile vt2 C1;
    public final oh5.g D;
    public volatile String D1;
    public final oh5.g E;
    public volatile xq0.a4 E1;
    public final com.tencent.maas.camstudio.b0 F;
    public int F1;
    public final oh5.g G;
    public final oh5.g G1;
    public volatile zj0.p0 H;
    public final er0.k H1;
    public final kotlinx.coroutines.x0 I;
    public di5.l I1;

    /* renamed from: J */
    public final kotlinx.coroutines.x0 f283093J;
    public di5.p J1;
    public final Object K;
    public volatile MJTime K1;
    public final HashMap L;
    public final q L1;
    public volatile MJCamTemplateInfo M;
    public xq0.e1 M1;
    public volatile boolean N;
    public kotlinx.coroutines.q2 N1;
    public vj2.c O1;
    public volatile cr0.h P;
    public volatile MJCamMusicDesc Q;
    public volatile u R;
    public MJBeautyAdjustmentDesc S;
    public yq0.j2 T;
    public yq0.y U;
    public yq0.c3 V;
    public yq0.s1 W;
    public n X;
    public RecordConfigProvider Y;
    public final cr0.i Z;

    /* renamed from: d */
    public final xq0.z f283094d;

    /* renamed from: e */
    public final xq0.z3 f283095e;

    /* renamed from: f */
    public final WeakReference f283096f;

    /* renamed from: g */
    public di5.a f283097g;

    /* renamed from: h */
    public di5.p f283098h;

    /* renamed from: i */
    public di5.a f283099i;

    /* renamed from: l1 */
    public si3.s0 f283100l1;

    /* renamed from: m */
    public di5.p f283101m;

    /* renamed from: n */
    public di5.r f283102n;

    /* renamed from: o */
    public di5.l f283103o;

    /* renamed from: p */
    public volatile di5.p f283104p;

    /* renamed from: p0 */
    public fr0.d f283105p0;

    /* renamed from: p1 */
    public final a8 f283106p1;

    /* renamed from: q */
    public volatile di5.l f283107q;

    /* renamed from: q1 */
    public MJTime f283108q1;

    /* renamed from: r */
    public volatile di5.l f283109r;

    /* renamed from: r1 */
    public volatile int f283110r1;

    /* renamed from: s */
    public volatile v f283111s;

    /* renamed from: s1 */
    public String f283112s1;

    /* renamed from: t */
    public final ReentrantLock f283113t;

    /* renamed from: t1 */
    public volatile long f283114t1;

    /* renamed from: u */
    public volatile kotlinx.coroutines.q2 f283115u;

    /* renamed from: u1 */
    public volatile long f283116u1;

    /* renamed from: v */
    public volatile kotlinx.coroutines.q2 f283117v;

    /* renamed from: v1 */
    public volatile boolean f283118v1;

    /* renamed from: w */
    public volatile kotlinx.coroutines.q2 f283119w;

    /* renamed from: w1 */
    public volatile boolean f283120w1;

    /* renamed from: x */
    public final androidx.lifecycle.j0 f283121x;

    /* renamed from: x0 */
    public boolean f283122x0;

    /* renamed from: x1 */
    public volatile boolean f283123x1;

    /* renamed from: y */
    public final androidx.lifecycle.g0 f283124y;

    /* renamed from: y0 */
    public boolean f283125y0;

    /* renamed from: y1 */
    public boolean f283126y1;

    /* renamed from: z */
    public final oh5.g f283127z;

    /* renamed from: z1 */
    public volatile ir0.i f283128z1;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        P1 = reentrantLock;
        Q1 = reentrantLock.newCondition();
        R1 = new MJCamLyricsStyle("publisher_text_389", new MJSpatialInfo(1.0f, 0.0f, new Vec2(0.5f, 0.2f)));
    }

    public z7(ViewGroup parent, xq0.z controller, xq0.z3 z3Var) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f283094d = controller;
        this.f283095e = z3Var;
        this.f283096f = new WeakReference(parent);
        this.f283111s = v.f282942d;
        this.f283113t = new ReentrantLock();
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        this.f283121x = j0Var;
        this.f283124y = j0Var;
        this.f283127z = oh5.h.a(new z(this));
        this.A = oh5.h.a(new e2(this));
        this.B = oh5.h.a(new k0(this));
        this.C = oh5.h.a(new j0(this));
        this.D = oh5.h.a(new y(this));
        this.E = oh5.h.a(new x(this));
        this.F = new c0(this);
        this.G = oh5.h.a(new e0(this));
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        kotlinx.coroutines.x0 x0VarA = kotlinx.coroutines.y0.a(o0Var.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.I = x0VarA;
        this.f283093J = kotlinx.coroutines.y0.a(o0Var.y(1).plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.K = new Object();
        this.L = new HashMap();
        this.N = true;
        this.P = cr0.g.f205485a;
        this.R = r.f282859a;
        this.S = new MJBeautyAdjustmentDesc();
        yq0.j2 j2Var = yq0.j2.f438544b;
        this.T = yq0.j2.f438544b;
        yq0.y yVar = yq0.y.f438666b;
        this.U = yq0.y.f438666b;
        yq0.c3 c3Var = yq0.c3.f438488b;
        this.V = yq0.c3.f438488b;
        yq0.s1 s1Var = yq0.s1.f438624b;
        this.W = yq0.s1.f438624b;
        this.X = n.f282738d;
        this.Z = new cr0.i(null, null, 0, 0, 0, 31, null);
        this.f283106p1 = new a8();
        this.f283110r1 = 2;
        this.f283112s1 = "";
        this.f283120w1 = true;
        this.f283123x1 = true;
        this.f283126y1 = true;
        this.G1 = oh5.h.a(o3.f282788d);
        this.H1 = new er0.k(x0VarA);
        this.K1 = new MJTime();
        this.L1 = new q(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(jr0.z7 r5, kotlinx.coroutines.q2 r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof jr0.f0
            if (r0 == 0) goto L16
            r0 = r8
            jr0.f0 r0 = (jr0.f0) r0
            int r1 = r0.f282566h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f282566h = r1
            goto L1b
        L16:
            jr0.f0 r0 = new jr0.f0
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r5 = r0.f282564f
            uh5.a r8 = uh5.a.f373049d
            int r1 = r0.f282566h
            r2 = 1
            java.lang.String r3 = "MicroMsg.ShootComposingCorePlugin"
            r4 = 0
            if (r1 == 0) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r6 = r0.f282563e
            kotlinx.coroutines.q2 r6 = (kotlinx.coroutines.q2) r6
            java.lang.Object r7 = r0.f282562d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L6e
            goto L69
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "cancelAndJoinSafely begin "
            r5.<init>(r1)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L6e
            if (r6 == 0) goto L68
            boolean r5 = r6.a()     // Catch: java.lang.Throwable -> L6e
            if (r5 == 0) goto L69
            r0.f282562d = r7     // Catch: java.lang.Throwable -> L6e
            r0.f282563e = r6     // Catch: java.lang.Throwable -> L6e
            r0.f282566h = r2     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r5 = kotlinx.coroutines.u2.d(r6, r0)     // Catch: java.lang.Throwable -> L6e
            if (r5 != r8) goto L69
            goto Lc6
        L68:
            r6 = r4
        L69:
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> L6e
            goto L79
        L6e:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r5)
        L79:
            java.lang.Throwable r5 = kotlin.Result.m314exceptionOrNullimpl(r5)
            if (r5 == 0) goto Lb3
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L98
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            java.lang.String r6 = " cancelAndJoinSafely"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            goto Lb3
        L98:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            java.lang.String r8 = " cancelAndJoinSafely error: "
            r6.append(r8)
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r4)
        Lb3:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "cancelAndJoinSafely end "
            r5.<init>(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            oh5.f0 r8 = oh5.f0.f319900a
        Lc6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.a(jr0.z7, kotlinx.coroutines.q2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(jr0.z7 r16, java.lang.String r17, boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.b(jr0.z7, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0143 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #2 {all -> 0x0036, blocks: (B:173:0x0031, B:241:0x0155, B:238:0x0143), top: B:291:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0197 A[Catch: all -> 0x004b, TRY_ENTER, TryCatch #4 {all -> 0x004b, blocks: (B:178:0x0046, B:260:0x01a8, B:257:0x0197), top: B:291:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:270:0x01d8 -> B:271:0x01e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x0208 -> B:279:0x020d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(jr0.z7 r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.c(jr0.z7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0303 A[Catch: all -> 0x02e5, TryCatch #1 {all -> 0x02e5, blocks: (B:302:0x03ae, B:306:0x0405, B:303:0x03d9, B:304:0x03fa, B:275:0x0329, B:281:0x034c, B:286:0x0357, B:288:0x035b, B:290:0x035f, B:292:0x0365, B:271:0x0303, B:260:0x02c4), top: B:338:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0357 A[Catch: all -> 0x02e5, TryCatch #1 {all -> 0x02e5, blocks: (B:302:0x03ae, B:306:0x0405, B:303:0x03d9, B:304:0x03fa, B:275:0x0329, B:281:0x034c, B:286:0x0357, B:288:0x035b, B:290:0x035f, B:292:0x0365, B:271:0x0303, B:260:0x02c4), top: B:338:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03ae A[Catch: all -> 0x02e5, TRY_ENTER, TryCatch #1 {all -> 0x02e5, blocks: (B:302:0x03ae, B:306:0x0405, B:303:0x03d9, B:304:0x03fa, B:275:0x0329, B:281:0x034c, B:286:0x0357, B:288:0x035b, B:290:0x035f, B:292:0x0365, B:271:0x0303, B:260:0x02c4), top: B:338:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03d9 A[Catch: all -> 0x02e5, TryCatch #1 {all -> 0x02e5, blocks: (B:302:0x03ae, B:306:0x0405, B:303:0x03d9, B:304:0x03fa, B:275:0x0329, B:281:0x034c, B:286:0x0357, B:288:0x035b, B:290:0x035f, B:292:0x0365, B:271:0x0303, B:260:0x02c4), top: B:338:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(jr0.z7 r36, zj0.p0 r37, java.lang.String r38, long r39, int r41, long r42, com.tencent.mm.protobuf.g r44, int r45, em0.h r46, boolean r47, boolean r48, java.util.List r49, kotlin.coroutines.Continuation r50) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.d(jr0.z7, zj0.p0, java.lang.String, long, int, long, com.tencent.mm.protobuf.g, int, em0.h, boolean, boolean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ad A[PHI: r0 r3 r5
  0x01ad: PHI (r0v10 boolean) = (r0v5 boolean), (r0v7 boolean), (r0v13 boolean) binds: [B:116:0x0134, B:135:0x01ab, B:133:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01ad: PHI (r3v8 jr0.z7) = (r3v5 jr0.z7), (r3v6 jr0.z7), (r3v9 jr0.z7) binds: [B:116:0x0134, B:135:0x01ab, B:133:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01ad: PHI (r5v8 java.util.List) = (r5v5 java.util.List), (r5v6 java.util.List), (r5v10 java.util.List) binds: [B:116:0x0134, B:135:0x01ab, B:133:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(jr0.z7 r22, em0.h r23, java.util.List r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.e(jr0.z7, em0.h, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final long f(z7 z7Var) {
        z7Var.getClass();
        int i16 = xk5.a.f424571f;
        double dMa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_finder_maas_mj_aigc_timeout, 30.0f);
        xk5.d unit = xk5.d.f424575g;
        kotlin.jvm.internal.o.g(unit, "unit");
        double dA = xk5.e.a(dMa, unit, xk5.d.f424573e);
        if (!(!Double.isNaN(dA))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jC = fi5.d.c(dA);
        return -4611686018426999999L <= jC && jC < 4611686018427000000L ? xk5.c.c(jC) : xk5.c.b(fi5.d.c(xk5.e.a(dMa, unit, xk5.d.f424574f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object g(jr0.z7 r9, kotlin.coroutines.Continuation r10) {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof jr0.o2
            if (r0 == 0) goto L16
            r0 = r10
            jr0.o2 r0 = (jr0.o2) r0
            int r1 = r0.f282787h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f282787h = r1
            goto L1b
        L16:
            jr0.o2 r0 = new jr0.o2
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r9 = r0.f282785f
            uh5.a r10 = uh5.a.f373049d
            int r1 = r0.f282787h
            java.lang.Class<com.tencent.mm.udr.e0> r2 = com.tencent.mm.udr.e0.class
            r3 = 1
            java.lang.String r4 = "MicroMsg.ShootComposingCorePlugin"
            r5 = 0
            if (r1 == 0) goto L3f
            if (r1 != r3) goto L37
            java.lang.Object r10 = r0.f282784e
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r0.f282783d
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8e
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            bv4.m r9 = bv4.n0.c(r2)
            com.tencent.mm.udr.e0 r9 = (com.tencent.mm.udr.e0) r9
            com.tencent.mm.udr.r0 r9 = (com.tencent.mm.udr.r0) r9
            java.lang.String r1 = "ilinkres_d7d2cdfe"
            java.lang.String r6 = "weslam"
            com.tencent.mm.udr.api.WxUdrResource r9 = r9.ma(r1, r6)
            if (r9 == 0) goto L72
            java.lang.String r7 = r9.getPath()
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            if (r7 == 0) goto L72
            java.lang.String r10 = r9.getPath()
            java.lang.String r0 = "weslam path: "
            java.lang.String r10 = r0.concat(r10)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
            java.lang.String r10 = r9.getPath()
            goto Lc1
        L72:
            java.lang.String r9 = "weslam not found, will check"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r9, r5)
            jr0.q2 r9 = new jr0.q2
            r9.<init>(r1, r6, r5)
            r0.f282783d = r1
            r0.f282784e = r6
            r0.f282787h = r3
            r7 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r9 = kotlinx.coroutines.y3.c(r7, r9, r0)
            if (r9 != r10) goto L8c
            goto Lc1
        L8c:
            r0 = r1
            r10 = r6
        L8e:
            bv4.m r9 = bv4.n0.c(r2)
            com.tencent.mm.udr.e0 r9 = (com.tencent.mm.udr.e0) r9
            com.tencent.mm.udr.r0 r9 = (com.tencent.mm.udr.r0) r9
            com.tencent.mm.udr.api.WxUdrResource r9 = r9.ma(r0, r10)
            if (r9 == 0) goto Lba
            java.lang.String r10 = r9.getPath()
            boolean r10 = com.tencent.mm.vfs.w6.k(r10)
            if (r10 == 0) goto Lba
            java.lang.String r10 = r9.getPath()
            java.lang.String r0 = "weslam, check get path: "
            java.lang.String r10 = r0.concat(r10)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
            java.lang.String r9 = r9.getPath()
            r10 = r9
            goto Lc1
        Lba:
            java.lang.String r9 = "weslam, check failed"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)
            r10 = r5
        Lc1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.g(jr0.z7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object h(jr0.z7 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.h(jr0.z7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x001a  */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object i(jr0.z7 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.i(jr0.z7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object j(jr0.z7 r6, java.lang.String r7, zj0.p0 r8, kotlin.coroutines.Continuation r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof jr0.s4
            if (r0 == 0) goto L16
            r0 = r9
            jr0.s4 r0 = (jr0.s4) r0
            int r1 = r0.f282901h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f282901h = r1
            goto L1b
        L16:
            jr0.s4 r0 = new jr0.s4
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.f282899f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282901h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)
            goto L85
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.f282898e
            jr0.z7 r6 = (jr0.z7) r6
            java.lang.Object r7 = r0.f282897d
            r8 = r7
            zj0.p0 r8 = (zj0.p0) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L76
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            jr0.u r9 = r6.R
            jr0.t r2 = jr0.t.f282907a
            boolean r2 = kotlin.jvm.internal.o.b(r9, r2)
            if (r2 == 0) goto L61
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r6 = new com.tencent.maas.camstudio.MJCamTemplateOverridingParams
            r6.<init>()
            com.tencent.maas.camstudio.MJCamMusicDesc r7 = new com.tencent.maas.camstudio.MJCamMusicDesc
            r7.<init>()
            r8 = 0
            r7.f29393a = r8
            r6.f29417a = r7
            r1 = r6
            goto L9d
        L61:
            jr0.r r2 = jr0.r.f282859a
            boolean r2 = kotlin.jvm.internal.o.b(r9, r2)
            if (r2 == 0) goto L89
            r0.f282897d = r8
            r0.f282898e = r6
            r0.f282901h = r4
            java.lang.Object r9 = r6.i0(r5, r7, r0)
            if (r9 != r1) goto L76
            goto L9d
        L76:
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r9 = (com.tencent.maas.camstudio.MJCamTemplateOverridingParams) r9
            r0.f282897d = r5
            r0.f282898e = r5
            r0.f282901h = r3
            java.lang.Object r9 = r6.h0(r9, r8, r0)
            if (r9 != r1) goto L85
            goto L9d
        L85:
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r9 = (com.tencent.maas.camstudio.MJCamTemplateOverridingParams) r9
            r1 = r9
            goto L9d
        L89:
            boolean r7 = r9 instanceof jr0.s
            if (r7 == 0) goto L9e
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r7 = new com.tencent.maas.camstudio.MJCamTemplateOverridingParams
            r7.<init>()
            jr0.s r9 = (jr0.s) r9
            com.tencent.maas.model.MJMusicInfo r8 = r9.f282888a
            com.tencent.maas.camstudio.MJCamMusicDesc r6 = r6.p0(r8)
            r7.f29417a = r6
            r1 = r7
        L9d:
            return r1
        L9e:
            oh5.j r6 = new oh5.j
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.j(jr0.z7, java.lang.String, zj0.p0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object k(jr0.z7 r28, kotlinx.coroutines.x0 r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.k(jr0.z7, kotlinx.coroutines.x0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void l(z7 z7Var) {
        if (z7Var.f283125y0) {
            return;
        }
        si3.s0 s0Var = z7Var.f283100l1;
        if (s0Var != null) {
            s0Var.b();
        }
        z7Var.f283100l1 = null;
        a8 a8Var = z7Var.f283106p1;
        a8Var.f282444a.clear();
        a8Var.f282445b = 0;
        z7Var.f283108q1 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "stopAudioRecord", null);
    }

    public static final Object m(z7 z7Var, Continuation continuation) {
        boolean z16 = false;
        ((ShootComposingPluginLayout) z7Var.f283094d).T0(z7Var.f283110r1 == 1 && z7Var.Q != null);
        if (z7Var.f283110r1 == 1 && z7Var.Q != null && z7Var.f283122x0) {
            z16 = true;
        }
        Object objQ0 = z7Var.q0(z16, continuation);
        return objQ0 == uh5.a.f373049d ? objQ0 : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A(zj0.p0 r12, yq0.r1 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.A(zj0.p0, yq0.r1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B(zj0.p0 r18, yq0.i2 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.B(zj0.p0, yq0.i2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C(zj0.p0 r12, yq0.b3 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.C(zj0.p0, yq0.b3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void D(di5.l result) {
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "reportCancelImportPreview", null);
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.i5(m7Var, null), 3, null);
        m7Var.Na("UserExit", "");
        xq0.e1 e1Var = this.M1;
        if (e1Var != null) {
            d2 d2Var = new d2(result, this);
            if (e1Var.f426317b != xq0.d0.f426280f) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", "exitImportPreview: importPreviewState " + e1Var.f426317b, null);
                Boolean bool = Boolean.FALSE;
                d2Var.invoke(bool, bool);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "exitImportPreview: importPreviewState " + e1Var.f426317b, null);
            e1Var.f(xq0.d0.f426281g);
            kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new xq0.q0(e1Var, d2Var, null), 3, null);
        }
    }

    public final MJAIGCBridgeService E() {
        return (MJAIGCBridgeService) ((oh5.n) this.E).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l F(zj0.p0 r4) {
        /*
            r3 = this;
            com.tencent.maas.camstudio.MJCamMusicDesc r4 = r4.k()
            r3.Q = r4
            r0 = 0
            if (r4 == 0) goto L78
            java.lang.String r1 = r4.getMusicID()
            java.lang.String r2 = "getMusicID(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            boolean r1 = wk5.n0.K(r1)
            r1 = r1 ^ 1
            if (r1 == 0) goto L1b
            goto L1c
        L1b:
            r4 = r0
        L1c:
            if (r4 == 0) goto L78
            jr0.u r1 = r3.R
            jr0.r r2 = jr0.r.f282859a
            boolean r2 = kotlin.jvm.internal.o.b(r1, r2)
            if (r2 == 0) goto L51
            java.lang.String r1 = r4.getMusicID()
            xq0.a4 r2 = r3.E1
            if (r2 == 0) goto L33
            java.lang.String r2 = r2.f426217h
            goto L34
        L33:
            r2 = r0
        L34:
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            if (r1 != 0) goto L4e
            java.lang.String r1 = r4.getMusicID()
            wq4.vt2 r2 = r3.C1
            if (r2 == 0) goto L44
            java.lang.String r0 = r2.f412825m
        L44:
            boolean r0 = kotlin.jvm.internal.o.b(r1, r0)
            if (r0 == 0) goto L4b
            goto L4e
        L4b:
            jr0.o r0 = jr0.o.f282767d
            goto L6b
        L4e:
            jr0.o r0 = jr0.o.f282768e
            goto L6b
        L51:
            boolean r0 = r1 instanceof jr0.s
            if (r0 == 0) goto L61
            jr0.u r0 = r3.R
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.viewmodel.CorePlugin.SelectedMusicState.Custom"
            kotlin.jvm.internal.o.e(r0, r1)
            jr0.s r0 = (jr0.s) r0
            jr0.o r0 = r0.f282889b
            goto L6b
        L61:
            jr0.t r0 = jr0.t.f282907a
            boolean r0 = kotlin.jvm.internal.o.b(r1, r0)
            if (r0 == 0) goto L72
            jr0.o r0 = jr0.o.f282767d
        L6b:
            oh5.l r1 = new oh5.l
            r1.<init>(r4, r0)
            r0 = r1
            goto L78
        L72:
            oh5.j r4 = new oh5.j
            r4.<init>()
            throw r4
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.F(zj0.p0):oh5.l");
    }

    public final String G() {
        cr0.h hVar = this.P;
        cr0.f fVar = hVar instanceof cr0.f ? (cr0.f) hVar : null;
        if (fVar != null) {
            return fVar.f205478a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof jr0.h2
            if (r0 == 0) goto L13
            r0 = r12
            jr0.h2 r0 = (jr0.h2) r0
            int r1 = r0.f282614f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282614f = r1
            goto L18
        L13:
            jr0.h2 r0 = new jr0.h2
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f282612d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282614f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L28
            goto L4f
        L28:
            r12 = move-exception
            goto L50
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.x0 r5 = r11.I     // Catch: java.lang.Exception -> L28
            r6 = 0
            r7 = 0
            jr0.i2 r8 = new jr0.i2     // Catch: java.lang.Exception -> L28
            r8.<init>(r11, r3)     // Catch: java.lang.Exception -> L28
            r9 = 3
            r10 = 0
            kotlinx.coroutines.e1 r12 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L28
            r0.f282614f = r4     // Catch: java.lang.Exception -> L28
            kotlinx.coroutines.f1 r12 = (kotlinx.coroutines.f1) r12     // Catch: java.lang.Exception -> L28
            java.lang.Object r12 = r12.f(r0)     // Catch: java.lang.Exception -> L28
            if (r12 != r1) goto L4f
            return r1
        L4f:
            return r12
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getFaceEffectModel >> error: "
            r0.<init>(r1)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r3)
            yq0.s1 r12 = yq0.s1.f438624b
            yq0.s1 r12 = yq0.s1.f438624b
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.H(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object I(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof jr0.j2
            if (r0 == 0) goto L13
            r0 = r12
            jr0.j2 r0 = (jr0.j2) r0
            int r1 = r0.f282649f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282649f = r1
            goto L18
        L13:
            jr0.j2 r0 = new jr0.j2
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f282647d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282649f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L28
            goto L4f
        L28:
            r12 = move-exception
            goto L50
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.x0 r5 = r11.I     // Catch: java.lang.Exception -> L28
            r6 = 0
            r7 = 0
            jr0.k2 r8 = new jr0.k2     // Catch: java.lang.Exception -> L28
            r8.<init>(r11, r3)     // Catch: java.lang.Exception -> L28
            r9 = 3
            r10 = 0
            kotlinx.coroutines.e1 r12 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L28
            r0.f282649f = r4     // Catch: java.lang.Exception -> L28
            kotlinx.coroutines.f1 r12 = (kotlinx.coroutines.f1) r12     // Catch: java.lang.Exception -> L28
            java.lang.Object r12 = r12.f(r0)     // Catch: java.lang.Exception -> L28
            if (r12 != r1) goto L4f
            return r1
        L4f:
            return r12
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getFilterModel >> error: "
            r0.<init>(r1)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r3)
            yq0.j2 r12 = yq0.j2.f438544b
            yq0.j2 r12 = yq0.j2.f438544b
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.I(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object J(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof jr0.m2
            if (r0 == 0) goto L13
            r0 = r12
            jr0.m2 r0 = (jr0.m2) r0
            int r1 = r0.f282709f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282709f = r1
            goto L18
        L13:
            jr0.m2 r0 = new jr0.m2
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f282707d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282709f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L28
            goto L4f
        L28:
            r12 = move-exception
            goto L50
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L32:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.x0 r5 = r11.I     // Catch: java.lang.Exception -> L28
            r6 = 0
            r7 = 0
            jr0.n2 r8 = new jr0.n2     // Catch: java.lang.Exception -> L28
            r8.<init>(r11, r3)     // Catch: java.lang.Exception -> L28
            r9 = 3
            r10 = 0
            kotlinx.coroutines.e1 r12 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L28
            r0.f282709f = r4     // Catch: java.lang.Exception -> L28
            kotlinx.coroutines.f1 r12 = (kotlinx.coroutines.f1) r12     // Catch: java.lang.Exception -> L28
            java.lang.Object r12 = r12.f(r0)     // Catch: java.lang.Exception -> L28
            if (r12 != r1) goto L4f
            return r1
        L4f:
            return r12
        L50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getMakeupModel >> error: "
            r0.<init>(r1)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r3)
            yq0.c3 r12 = yq0.c3.f438488b
            yq0.c3 r12 = yq0.c3.f438488b
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.J(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean K() {
        return ((Boolean) ((oh5.n) this.G1).getValue()).booleanValue();
    }

    public final int L() {
        Bundle bundle;
        RecordConfigProvider recordConfigProvider = this.Y;
        int i16 = (recordConfigProvider == null || (bundle = recordConfigProvider.M) == null) ? 0 : bundle.getInt("KEY_POST_ENTERSCENE");
        return 60 == i16 || 61 == i16 ? 14 : 9;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M(ir0.i r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.M(ir0.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void N() {
        kotlinx.coroutines.l.d(this.f283093J, null, null, new s2(this, null), 3, null);
    }

    public final void O() {
        ReentrantLock reentrantLock = this.f283113t;
        reentrantLock.lock();
        try {
            switch (this.f283111s.ordinal()) {
                case 0:
                    j0(v.f282943e);
                    this.f283115u = kotlinx.coroutines.l.d(this.I, null, null, new t2(this, null), 3, null);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 15:
                case 16:
                    q(false, new v2(this));
                    break;
                case 14:
                    kotlinx.coroutines.l.f(null, new u2(this, null), 1, null);
                    O();
                    break;
                case 17:
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "initializeMaasAsync but state is " + this.f283111s + ", do nothing", null);
                    break;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bd A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P(java.lang.String r18, zj0.p0 r19, com.tencent.maas.camstudio.MJCamTemplateInfo r20, java.lang.Long r21, kotlin.coroutines.Continuation r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.P(java.lang.String, zj0.p0, com.tencent.maas.camstudio.MJCamTemplateInfo, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Q(String str, boolean z16) {
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).ma("Error", str, System.currentTimeMillis() - this.f283116u1);
        c0();
        kotlinx.coroutines.l.f(null, new y2(this, z16, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object R(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof jr0.z2
            if (r0 == 0) goto L13
            r0 = r15
            jr0.z2 r0 = (jr0.z2) r0
            int r1 = r0.f283080f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283080f = r1
            goto L18
        L13:
            jr0.z2 r0 = new jr0.z2
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.f283078d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283080f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            kotlin.ResultKt.throwOnFailure(r15)
            goto L81
        L28:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L30:
            kotlin.ResultKt.throwOnFailure(r15)
            xq0.e1 r15 = r14.M1
            if (r15 == 0) goto L8a
            r0.f283080f = r4
            boolean r2 = r15.d()
            java.lang.String r5 = "isBeautyAndMakeupDisabled: importPreviewState "
            java.lang.String r6 = "MicroMsg.MaterialImportHelper"
            r7 = 0
            if (r2 != 0) goto L58
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            xq0.d0 r15 = r15.f426317b
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r6, r15, r7)
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            goto L7e
        L58:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            xq0.d0 r5 = r15.f426317b
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r7)
            kotlinx.coroutines.x0 r8 = r15.f426320e
            r9 = 0
            r10 = 0
            xq0.r0 r11 = new xq0.r0
            r11.<init>(r15, r7)
            r12 = 3
            r13 = 0
            kotlinx.coroutines.e1 r15 = kotlinx.coroutines.l.b(r8, r9, r10, r11, r12, r13)
            kotlinx.coroutines.f1 r15 = (kotlinx.coroutines.f1) r15
            java.lang.Object r15 = r15.f(r0)
        L7e:
            if (r15 != r1) goto L81
            return r1
        L81:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L8a
            r3 = r4
        L8a:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r3)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.R(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean S() {
        xq0.e1 e1Var = this.M1;
        return e1Var != null && e1Var.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object T(kotlinx.coroutines.q2 r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof jr0.a3
            if (r0 == 0) goto L13
            r0 = r8
            jr0.a3 r0 = (jr0.a3) r0
            int r1 = r0.f282434h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282434h = r1
            goto L18
        L13:
            jr0.a3 r0 = new jr0.a3
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f282432f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282434h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.f282431e
            kotlinx.coroutines.q2 r6 = (kotlinx.coroutines.q2) r6
            java.lang.Object r7 = r0.f282430d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L5b
            goto L56
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5b
            if (r6 == 0) goto L55
            boolean r8 = r6.a()     // Catch: java.lang.Throwable -> L5b
            if (r8 == 0) goto L56
            r0.f282430d = r7     // Catch: java.lang.Throwable -> L5b
            r0.f282431e = r6     // Catch: java.lang.Throwable -> L5b
            r0.f282434h = r4     // Catch: java.lang.Throwable -> L5b
            r8 = r6
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r8.S(r0)     // Catch: java.lang.Throwable -> L5b
            if (r8 != r1) goto L56
            return r1
        L55:
            r6 = r3
        L56:
            java.lang.Object r6 = kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> L5b
            goto L66
        L5b:
            r6 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m311constructorimpl(r6)
        L66:
            java.lang.Throwable r6 = kotlin.Result.m314exceptionOrNullimpl(r6)
            if (r6 == 0) goto L89
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            java.lang.String r7 = " joinSafely error: "
            r8.append(r7)
            java.lang.String r6 = r6.getMessage()
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            java.lang.String r7 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r6, r3)
        L89:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.T(kotlinx.coroutines.q2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U(zj0.p0 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof jr0.c3
            if (r0 == 0) goto L13
            r0 = r8
            jr0.c3 r0 = (jr0.c3) r0
            int r1 = r0.f282491h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282491h = r1
            goto L18
        L13:
            jr0.c3 r0 = new jr0.c3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f282489f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282491h
            java.lang.String r3 = "INVALID_SELECTED_MUSIC_ID"
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r7 = r0.f282488e
            xq0.a4 r7 = (xq0.a4) r7
            java.lang.Object r0 = r0.f282487d
            xq0.a4 r0 = (xq0.a4) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            xq0.a4 r8 = r6.E1
            if (r8 == 0) goto L6f
            java.lang.String r2 = r8.f426218i
            if (r2 != 0) goto L6f
            java.lang.String r2 = r8.f426211b
            if (r2 != 0) goto L4d
            java.lang.String r7 = r8.f426217h
            r8.f426218i = r7
            goto L6f
        L4d:
            java.lang.String r5 = r8.f426217h
            java.lang.String[] r2 = new java.lang.String[]{r2, r5}
            java.util.List r2 = ph5.z.G(r2)
            r0.f282487d = r8
            r0.f282488e = r8
            r0.f282491h = r4
            java.lang.Object r7 = r7.L0(r2, r0)
            if (r7 != r1) goto L64
            return r1
        L64:
            r0 = r8
            r8 = r7
            r7 = r0
        L67:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L6c
            r8 = r3
        L6c:
            r7.f426218i = r8
            r8 = r0
        L6f:
            r7 = 0
            if (r8 == 0) goto L75
            java.lang.String r0 = r8.f426218i
            goto L76
        L75:
            r0 = r7
        L76:
            if (r0 == 0) goto L8b
            java.lang.String r0 = r8.f426218i
            boolean r0 = kotlin.jvm.internal.o.b(r0, r3)
            if (r0 != 0) goto L8b
            com.tencent.maas.camstudio.MJCamMusicDesc r7 = new com.tencent.maas.camstudio.MJCamMusicDesc
            r7.<init>()
            r7.f29393a = r4
            java.lang.String r8 = r8.f426218i
            r7.f29394b = r8
        L8b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.U(zj0.p0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object V(zj0.p0 r5, jr0.s r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof jr0.e3
            if (r0 == 0) goto L13
            r0 = r7
            jr0.e3 r0 = (jr0.e3) r0
            int r1 = r0.f282543f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282543f = r1
            goto L18
        L13:
            jr0.e3 r0 = new jr0.e3
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f282541d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282543f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.maas.model.MJMusicInfo r6 = r6.f282888a
            java.lang.String r6 = r6.getMusicID()
            java.lang.String r7 = "getMusicID(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            jr0.h3 r7 = jr0.h3.f282615a
            r0.f282543f = r3
            java.lang.Object r7 = r5.D(r6, r7, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            if (r5 != 0) goto L59
            r5 = 0
            java.lang.String r6 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r7 = "switchToMusic loadMusic error"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r5)
        L59:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.V(zj0.p0, jr0.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object W(zj0.p0 p0Var, String str, long j16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        rVar.l(new i3(p0Var, p0Var.Y(str, com.tencent.maas.camstudio.p.UserHigh, new j3(this, str), new k3(str, j16, rVar))));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final vt2 X(MJRecordingFinishInfo mJRecordingFinishInfo, w wVar) {
        String musicID;
        v76 v76Var;
        vt2 vt2Var = new vt2();
        zj0.p0 p0Var = this.H;
        MJCamMusicDesc mJCamMusicDescK = p0Var != null ? p0Var.k() : null;
        int i16 = 3;
        vt2Var.f412820e = 3;
        cr0.h hVar = this.P;
        cr0.f fVar = hVar instanceof cr0.f ? (cr0.f) hVar : null;
        vt2Var.f412819d = fVar != null ? fVar.f205478a : null;
        if (mJCamMusicDescK == null || (musicID = mJCamMusicDescK.getMusicID()) == null) {
            musicID = "";
        }
        vt2Var.f412825m = musicID;
        if (mJCamMusicDescK != null) {
            v76Var = new v76();
            v76Var.f412329e = (long) mJCamMusicDescK.getStartTimeOfMusic().toMilliseconds();
            v76Var.f412328d = (long) mJCamMusicDescK.getDurationOfMusic().toMilliseconds();
        } else {
            v76Var = null;
        }
        vt2Var.f412836x = v76Var;
        vt2Var.f412821f = MJMaasVersion.VERSION_NUMBER_INT_VALUE;
        vt2Var.f412829q = !this.f283125y0 ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "templateName:" + vt2Var.f412819d + " sdk_version:" + vt2Var.f412821f + " mute: " + this.f283125y0, null);
        if (mJRecordingFinishInfo != null) {
            ul5 ul5Var = new ul5();
            Iterable<com.tencent.mm.vfs.x1> iterableT = com.tencent.mm.vfs.w6.t(this.f283112s1, false);
            if (iterableT != null) {
                for (com.tencent.mm.vfs.x1 x1Var : iterableT) {
                    String relPath = x1Var.f199917a;
                    kotlin.jvm.internal.o.f(relPath, "relPath");
                    if (wk5.n0.y(relPath, "mjScy", false)) {
                        String str = mJRecordingFinishInfo.f29333d + '/' + x1Var.f199918b;
                        ul5Var.f411751d.add(str);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "frame_urls add path:" + str, null);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "frame_urls size:" + ul5Var.f411751d.size(), null);
            vt2Var.f412826n = ul5Var;
            za6 za6Var = new za6();
            za6Var.f415905i = mJRecordingFinishInfo.f29331b;
            MJRecordingResultTraits mJRecordingResultTraits = mJRecordingFinishInfo.f29334e;
            if (mJRecordingResultTraits != null) {
                za6Var.f415900d = mJRecordingResultTraits.f29429d;
                za6Var.f415901e = mJRecordingResultTraits.f29426a ? 1 : 0;
                za6Var.f415902f = mJRecordingResultTraits.f29427b ? 1 : 0;
                za6Var.f415907n = mJRecordingResultTraits.f29428c ? 1 : 0;
                za6Var.f415903g = mJRecordingResultTraits.f29430e;
                za6Var.f415904h = 0;
            }
            vt2Var.f412835w = za6Var;
        }
        int iOrdinal = wVar.ordinal();
        if (iOrdinal == 0) {
            vt2Var.f412830r = 0;
            i16 = 1;
        } else if (iOrdinal == 1) {
            vt2Var.f412830r = 2;
            i16 = 2;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            vt2Var.f412830r = 1;
        }
        vt2Var.B = i16;
        return vt2Var;
    }

    public final void Y(String str) {
        kotlinx.coroutines.l.d(this.f283093J, null, null, new c4(this, str, null), 3, null);
    }

    public final void Z(n nVar) {
        int iOrdinal = nVar.ordinal();
        if (iOrdinal == 1) {
            f0();
            d0();
        } else if (iOrdinal == 2) {
            e0();
            d0();
        } else {
            if (iOrdinal != 3) {
                return;
            }
            e0();
            f0();
        }
    }

    public final void a0(boolean z16) {
        kotlinx.coroutines.l.d(this.f283093J, null, null, new q4(this, z16, null), 3, null);
    }

    public final void b0(MJCamMusicDesc mJCamMusicDesc) {
        Pattern patternCompile = Pattern.compile("[\u3002\uff0c,.]$");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        MJLyricInfo[] lyricObjs = mJCamMusicDesc.getLyricObjs();
        kotlin.jvm.internal.o.f(lyricObjs, "getLyricObjs(...)");
        ArrayList arrayList = new ArrayList(lyricObjs.length);
        for (MJLyricInfo mJLyricInfo : lyricObjs) {
            String content = mJLyricInfo.getContent();
            kotlin.jvm.internal.o.d(content);
            if (content.length() > 0) {
                MJTime startTime = mJLyricInfo.getStartTime();
                MJTime endTime = mJLyricInfo.getEndTime();
                String strReplaceAll = patternCompile.matcher(content).replaceAll("");
                kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                mJLyricInfo = new MJLyricInfo(startTime, endTime, strReplaceAll, mJLyricInfo.getSubContent());
            }
            arrayList.add(mJLyricInfo);
        }
        mJCamMusicDesc.f29403k = (MJLyricInfo[]) arrayList.toArray(new MJLyricInfo[0]);
    }

    public final void c0() {
        ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ob(false);
        cr0.h hVar = this.P;
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        if (hVar instanceof cr0.f) {
            cr0.f fVar = (cr0.f) hVar;
            ((js0.o0) k0Var).ya(fVar.f205478a, fVar.f205479b, fVar.f205480c, fVar.f205482e, 3, false, this.f283094d.getCurrentCameraIsFront(), !this.f283094d.getCurrentMicIsMute(), fVar.f205483f, fVar.f205484g);
            this.f283114t1 = System.currentTimeMillis();
            return;
        }
        if (hVar instanceof cr0.e) {
            ((js0.o0) k0Var).ya("kEmptyTemplateId", 0L, 0, null, 4, false, this.f283094d.getCurrentCameraIsFront(), !this.f283094d.getCurrentMicIsMute(), false, false);
            this.f283114t1 = System.currentTimeMillis();
        }
    }

    public final void d0() {
        Iterator it = this.W.f438625a.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (((yq0.r1) it.next()).f438615d) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != -1) {
            yq0.r1 r1Var = (yq0.r1) this.W.f438625a.get(i16);
            r1Var.getClass();
            if (r1Var == yq0.r1.f438611g) {
                return;
            }
            ((yq0.r1) this.W.f438625a.get(i16)).f438615d = false;
            ((yq0.r1) ph5.n0.V(this.W.f438625a)).f438615d = true;
        }
    }

    public final void e0() {
        Iterator it = this.T.f438545a.iterator();
        while (it.hasNext()) {
            for (yq0.i2 i2Var : ((yq0.h2) it.next()).f438528b) {
                if ((i2Var.a() && !i2Var.f438536d) || (!i2Var.a() && i2Var.f438536d)) {
                    i2Var.f438536d = !i2Var.f438536d;
                }
            }
        }
    }

    public final void f0() {
        Iterator it = this.V.f438489a.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (((yq0.b3) it.next()).f438479d) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != -1) {
            yq0.b3 b3Var = (yq0.b3) this.V.f438489a.get(i16);
            b3Var.getClass();
            if (b3Var == yq0.b3.f438475g) {
                return;
            }
            ((yq0.b3) this.V.f438489a.get(i16)).f438479d = false;
            ((yq0.b3) ph5.n0.V(this.V.f438489a)).f438479d = true;
        }
    }

    public final void g0() {
        kotlinx.coroutines.l.d(this.f283093J, null, null, new b5(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h0(com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5, zj0.p0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof jr0.c5
            if (r0 == 0) goto L13
            r0 = r7
            jr0.c5 r0 = (jr0.c5) r0
            int r1 = r0.f282497g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282497g = r1
            goto L18
        L13:
            jr0.c5 r0 = new jr0.c5
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f282495e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282497g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f282494d
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5 = (com.tencent.maas.camstudio.MJCamTemplateOverridingParams) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f282494d = r5
            r0.f282497g = r3
            java.lang.Object r7 = r4.U(r6, r0)
            if (r7 != r1) goto L41
            return r1
        L41:
            com.tencent.maas.camstudio.MJCamMusicDesc r7 = (com.tencent.maas.camstudio.MJCamMusicDesc) r7
            if (r5 == 0) goto L4a
            com.tencent.maas.camstudio.MJCamMusicDesc r6 = r5.getMusicDesc()
            goto L4b
        L4a:
            r6 = 0
        L4b:
            if (r6 != 0) goto L58
            if (r7 == 0) goto L58
            if (r5 != 0) goto L56
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5 = new com.tencent.maas.camstudio.MJCamTemplateOverridingParams
            r5.<init>()
        L56:
            r5.f29417a = r7
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.h0(com.tencent.maas.camstudio.MJCamTemplateOverridingParams, zj0.p0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i0(com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof jr0.d5
            if (r0 == 0) goto L13
            r0 = r7
            jr0.d5 r0 = (jr0.d5) r0
            int r1 = r0.f282516h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282516h = r1
            goto L18
        L13:
            jr0.d5 r0 = new jr0.d5
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f282514f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282516h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.f282513e
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5 = (com.tencent.maas.camstudio.MJCamTemplateOverridingParams) r5
            java.lang.Object r6 = r0.f282512d
            jr0.z7 r6 = (jr0.z7) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7e
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            wq4.vt2 r7 = r4.C1
            if (r7 == 0) goto Lc0
            wq4.vt2 r7 = r4.C1
            r2 = 0
            if (r7 == 0) goto L46
            java.lang.String r7 = r7.f412819d
            goto L47
        L46:
            r7 = r2
        L47:
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto Lc0
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r5 = new com.tencent.maas.camstudio.MJCamTemplateOverridingParams
            r5.<init>()
            wq4.vt2 r6 = r4.C1
            if (r6 == 0) goto L59
            java.lang.String r6 = r6.f412825m
            goto L5a
        L59:
            r6 = r2
        L5a:
            if (r6 == 0) goto L65
            int r7 = r6.length()
            if (r7 != 0) goto L63
            goto L65
        L63:
            r7 = 0
            goto L66
        L65:
            r7 = r3
        L66:
            if (r7 != 0) goto Lc0
            zj0.p0 r7 = r4.H
            if (r7 == 0) goto L82
            java.util.List r6 = ph5.b0.c(r6)
            r0.f282512d = r4
            r0.f282513e = r5
            r0.f282516h = r3
            java.lang.Object r7 = r7.L0(r6, r0)
            if (r7 != r1) goto L7d
            return r1
        L7d:
            r6 = r4
        L7e:
            r2 = r7
            java.lang.String r2 = (java.lang.String) r2
            goto L83
        L82:
            r6 = r4
        L83:
            r6.D1 = r2
            if (r2 == 0) goto Lc0
            com.tencent.maas.camstudio.MJCamMusicDesc r7 = new com.tencent.maas.camstudio.MJCamMusicDesc
            r7.<init>()
            r7.f29393a = r3
            r7.f29394b = r2
            wq4.vt2 r0 = r6.C1
            if (r0 == 0) goto La0
            wq4.v76 r0 = r0.f412836x
            if (r0 == 0) goto La0
            long r0 = r0.f412329e
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r0)
            r7.f29399g = r0
        La0:
            wq4.vt2 r6 = r6.C1
            if (r6 == 0) goto Lb0
            wq4.v76 r6 = r6.f412836x
            if (r6 == 0) goto Lb0
            long r0 = r6.f412328d
            com.tencent.maas.model.time.MJTime r6 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r0)
            r7.f29400h = r6
        Lb0:
            com.tencent.maas.model.time.MJTime r6 = r7.getStartTimeOfMusic()
            java.util.Objects.toString(r6)
            com.tencent.maas.model.time.MJTime r6 = r7.getDurationOfMusic()
            java.util.Objects.toString(r6)
            r5.f29417a = r7
        Lc0:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.i0(com.tencent.maas.camstudio.MJCamTemplateOverridingParams, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void j0(v vVar) {
        if (this.f283111s == vVar) {
            return;
        }
        v vVar2 = this.f283111s;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "State changed: " + this.f283111s + " -> " + vVar, null);
        this.f283111s = vVar;
        this.f283115u = null;
        di5.p pVar = this.f283101m;
        if (pVar != null) {
            pVar.invoke(vVar2, vVar);
        }
    }

    public final Object k0(boolean z16, boolean z17, boolean z18, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlinx.coroutines.l.d(this.f283093J, null, null, new y5(this, z17, z16, z18, nVar, null), 3, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l0(yq0.w r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof jr0.z5
            if (r0 == 0) goto L13
            r0 = r15
            jr0.z5 r0 = (jr0.z5) r0
            int r1 = r0.f283090g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283090g = r1
            goto L18
        L13:
            jr0.z5 r0 = new jr0.z5
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f283088e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283090g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3d
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6f
        L2d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L35:
            java.lang.Object r14 = r0.f283087d
            jr0.z7 r14 = (jr0.z7) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5d
        L3d:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlinx.coroutines.x0 r7 = r13.f283093J
            r8 = 0
            r9 = 0
            jr0.e6 r10 = new jr0.e6
            r10.<init>(r14, r13, r4)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.q2 r14 = kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)
            r0.f283087d = r13
            r0.f283090g = r6
            kotlinx.coroutines.b3 r14 = (kotlinx.coroutines.b3) r14
            java.lang.Object r14 = r14.S(r0)
            if (r14 != r1) goto L5c
            return r1
        L5c:
            r14 = r13
        L5d:
            kotlinx.coroutines.q2 r15 = r14.f283115u
            if (r15 == 0) goto L6f
            r0.f283087d = r4
            r0.f283090g = r5
            java.lang.String r2 = "switchBeauty"
            java.lang.Object r14 = r14.T(r15, r2, r0)
            if (r14 != r1) goto L6f
            return r1
        L6f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.l0(yq0.w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m0(yq0.r1 r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof jr0.j6
            if (r0 == 0) goto L13
            r0 = r15
            jr0.j6 r0 = (jr0.j6) r0
            int r1 = r0.f282659g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282659g = r1
            goto L18
        L13:
            jr0.j6 r0 = new jr0.j6
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f282657e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282659g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L48
            if (r2 == r7) goto L40
            if (r2 == r6) goto L38
            if (r2 != r5) goto L30
            kotlin.ResultKt.throwOnFailure(r15)
            goto L83
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            java.lang.Object r14 = r0.f282656d
            jr0.z7 r14 = (jr0.z7) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L71
        L40:
            java.lang.Object r14 = r0.f282656d
            jr0.z7 r14 = (jr0.z7) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L62
        L48:
            kotlin.ResultKt.throwOnFailure(r15)
            r0.f282656d = r13
            r0.f282659g = r7
            kotlinx.coroutines.x0 r7 = r13.f283093J
            r8 = 0
            r9 = 0
            jr0.o6 r10 = new jr0.o6
            r10.<init>(r14, r13, r4)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.q2 r15 = kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)
            if (r15 != r1) goto L61
            return r1
        L61:
            r14 = r13
        L62:
            kotlinx.coroutines.q2 r15 = (kotlinx.coroutines.q2) r15
            r0.f282656d = r14
            r0.f282659g = r6
            kotlinx.coroutines.b3 r15 = (kotlinx.coroutines.b3) r15
            java.lang.Object r15 = r15.S(r0)
            if (r15 != r1) goto L71
            return r1
        L71:
            kotlinx.coroutines.q2 r15 = r14.f283115u
            if (r15 == 0) goto L83
            r0.f282656d = r4
            r0.f282659g = r5
            java.lang.String r2 = "switchFaceEffect"
            java.lang.Object r14 = r14.T(r15, r2, r0)
            if (r14 != r1) goto L83
            return r1
        L83:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.m0(yq0.r1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object n(boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "clearMusic", null);
        Object objS = ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(this.f283093J, null, null, new m0(this, z16, null), 3, null)).S(continuation);
        return objS == uh5.a.f373049d ? objS : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n0(yq0.b3 r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof jr0.u6
            if (r0 == 0) goto L13
            r0 = r15
            jr0.u6 r0 = (jr0.u6) r0
            int r1 = r0.f282939g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282939g = r1
            goto L18
        L13:
            jr0.u6 r0 = new jr0.u6
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f282937e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282939g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L48
            if (r2 == r7) goto L40
            if (r2 == r6) goto L38
            if (r2 != r5) goto L30
            kotlin.ResultKt.throwOnFailure(r15)
            goto L83
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            java.lang.Object r14 = r0.f282936d
            jr0.z7 r14 = (jr0.z7) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L71
        L40:
            java.lang.Object r14 = r0.f282936d
            jr0.z7 r14 = (jr0.z7) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L62
        L48:
            kotlin.ResultKt.throwOnFailure(r15)
            r0.f282936d = r13
            r0.f282939g = r7
            kotlinx.coroutines.x0 r7 = r13.f283093J
            r8 = 0
            r9 = 0
            jr0.z6 r10 = new jr0.z6
            r10.<init>(r14, r13, r4)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.q2 r15 = kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)
            if (r15 != r1) goto L61
            return r1
        L61:
            r14 = r13
        L62:
            kotlinx.coroutines.q2 r15 = (kotlinx.coroutines.q2) r15
            r0.f282936d = r14
            r0.f282939g = r6
            kotlinx.coroutines.b3 r15 = (kotlinx.coroutines.b3) r15
            java.lang.Object r15 = r15.S(r0)
            if (r15 != r1) goto L71
            return r1
        L71:
            kotlinx.coroutines.q2 r15 = r14.f283115u
            if (r15 == 0) goto L83
            r0.f282936d = r4
            r0.f282939g = r5
            java.lang.String r2 = "switchMakeup"
            java.lang.Object r14 = r14.T(r15, r2, r0)
            if (r14 != r1) goto L83
            return r1
        L83:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.n0(yq0.b3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object o0(oh5.l lVar, oh5.l lVar2, boolean z16, List list, Continuation continuation) {
        di5.r rVar = this.f283102n;
        if (rVar != null) {
            rVar.E(lVar, lVar2, Boolean.valueOf(z16), list);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new p7(lVar, this, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    @Override // ki3.r2
    public void onAttach() {
        er0.k kVar = this.H1;
        if (!kVar.f223271c) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) jVar).getClass();
            kVar.f223271c = pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false);
        }
        g0();
    }

    @Override // ki3.r2
    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "onDetach. state: " + this.f283111s, null);
        this.O1 = null;
        this.f283128z1 = null;
        ((k8) ((zj0.q0) bv4.n0.c(zj0.q0.class))).getClass();
        ls0.g5 g5Var = ls0.g5.f299614a;
        ls0.g5.f299630q = null;
        this.H1.b();
        a0(false);
    }

    @Override // ki3.r2
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "onPause. state: " + this.f283111s + " isImportPreview " + S(), null);
        if (!S()) {
            Y("APP_onPause");
            return;
        }
        xq0.e1 e1Var = this.M1;
        if (e1Var == null || e1Var.f426318c) {
            return;
        }
        e1Var.f426318c = true;
        kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new xq0.v0(e1Var, null), 3, null);
    }

    @Override // ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 79 && grantResults[0] == 0) {
            ViewGroup viewGroup = (ViewGroup) this.f283096f.get();
            Context context = viewGroup != null ? viewGroup.getContext() : null;
            if (context == null) {
                return;
            }
            this.H1.f223271c = true;
            kotlinx.coroutines.l.d(this.f283093J, null, null, new x3(this, com.tencent.mm.ui.widget.dialog.r3.g(context, js4.m.b(context, R.string.lli), true, 0, null), null), 3, null);
        }
    }

    @Override // ki3.r2
    public void onResume() throws InterruptedException {
        MJCaptureSession mJCaptureSessionA = ls0.w2.f300102d.a();
        if (mJCaptureSessionA != null) {
            mJCaptureSessionA.b();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "onResume. state: " + this.f283111s + " isImportPreview " + S(), null);
        er0.k kVar = this.H1;
        if (!kVar.f223271c) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) jVar).getClass();
            kVar.f223271c = pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false);
        }
        if (this.f283120w1) {
            this.f283120w1 = false;
            return;
        }
        if (!S()) {
            g0();
            return;
        }
        xq0.e1 e1Var = this.M1;
        if (e1Var == null || !e1Var.f426318c) {
            return;
        }
        e1Var.f426318c = false;
        kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new xq0.x0(e1Var, null), 3, null);
    }

    public final MJRecordingSettings p() {
        boolean z16;
        yf.e eVar = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_maas_mj_sc_export_h265, 0) == 1 ? yf.e.HEVC : yf.e.H264;
        yf.a aVar = yf.a.MPEG4AAC;
        yf.d dVar = yf.d.MP4;
        cr0.i iVar = this.Z;
        MJRecordingSettings mJRecordingSettings = new MJRecordingSettings(eVar, aVar, dVar, iVar.f205486a, iVar.f205488c, iVar.f205489d, iVar.f205490e);
        String str = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "recordingSettings: level:" + this.Z.f205486a + " size:" + this.Z.f205487b.f4312a + 'x' + this.Z.f205487b.f4313b, null);
        mJRecordingSettings.f29609n = yf.b.DefaultSampling;
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        synchronized (js0.m7.class) {
            com.tencent.mm.sdk.platformtools.m2.j(m7Var.f283623d, "mjPublisherSelectedTemplateIsAIGC: " + m7Var.f283640x, null);
            z16 = m7Var.f283640x;
        }
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Label", "1");
            jSONObject.put("ContentProducer", "001191440101327598294H1M07G");
            jSONObject.put("ProduceID", m7Var.sa());
            jSONObject.put("Time", new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date()));
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "generated shooting template AIGC metadata: ".concat(string), null);
            str = string;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "Selected template is not AIGC, no need to generate AIGC metadata.", null);
        }
        if (str != null) {
            mJRecordingSettings.f29604i = ph5.b1.d(new oh5.l("AIGC", str));
            mJRecordingSettings.f29605j = true;
        }
        return mJRecordingSettings;
    }

    public final MJCamMusicDesc p0(MJMusicInfo mJMusicInfo) {
        MJCamMusicDesc mJCamMusicDesc = new MJCamMusicDesc();
        mJCamMusicDesc.f29393a = true;
        mJCamMusicDesc.f29394b = mJMusicInfo.getMusicID();
        MJTime startTime = mJMusicInfo.getStartTime();
        if (startTime == null) {
            startTime = MJTime.InvalidTime;
        }
        mJCamMusicDesc.f29399g = startTime;
        MJTime duration = mJMusicInfo.getDuration();
        if (duration == null) {
            duration = MJTime.InvalidTime;
        }
        mJCamMusicDesc.f29400h = duration;
        mJCamMusicDesc.f29403k = mJMusicInfo.getLyricObjs();
        return mJCamMusicDesc;
    }

    public final void q(boolean z16, di5.a aVar) {
        String str;
        if (z16) {
            return;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (aVar == null || (str = (String) aVar.invoke()) == null) {
            str = "Assertion failed";
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q0(boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.q0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0062 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r0(kotlinx.coroutines.q2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof jr0.y7
            if (r0 == 0) goto L13
            r0 = r8
            jr0.y7 r0 = (jr0.y7) r0
            int r1 = r0.f283063h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283063h = r1
            goto L18
        L13:
            jr0.y7 r0 = new jr0.y7
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f283061f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283063h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L63
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f283060e
            kotlinx.coroutines.q2 r7 = (kotlinx.coroutines.q2) r7
            java.lang.Object r2 = r0.f283059d
            jr0.z7 r2 = (jr0.z7) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L63
            r0.f283059d = r6
            r0.f283060e = r7
            r0.f283063h = r5
            java.lang.Object r8 = kotlinx.coroutines.e4.a(r0)
            if (r8 != r1) goto L52
            return r1
        L52:
            r2 = r6
        L53:
            r8 = 0
            r0.f283059d = r8
            r0.f283060e = r8
            r0.f283063h = r4
            java.lang.String r8 = "LoadTemplateListJob"
            java.lang.Object r7 = r2.T(r7, r8, r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.r0(kotlinx.coroutines.q2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ki3.r2
    public void release() {
        this.H1.b();
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        fr0.d bVar;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.Y = configProvider;
        VideoTransPara videoTransParaNa = configProvider.f146462n;
        if (videoTransParaNa == null) {
            videoTransParaNa = mu0.r.Ka().Na();
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_template_record_fps, 30);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "recordFps:" + iSa, null);
        Integer numValueOf = Integer.valueOf(iSa);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 30;
        cr0.i iVar = this.Z;
        iVar.f205489d = videoTransParaNa.f66760n;
        iVar.f205488c = videoTransParaNa.f66756g / iIntValue;
        iVar.f205490e = videoTransParaNa.f66759m * iIntValue;
        int i16 = videoTransParaNa.f66753d;
        if (i16 <= 540) {
            iVar.f205486a = yf.c.DIMENSION_LEVEL_540;
            am0.j jVar = iVar.f205487b;
            jVar.f4312a = TAVPlayer.VIDEO_PLAYER_WIDTH;
            jVar.f4313b = TAVPlayer.VIDEO_PLAYER_HEIGHT;
        } else if (i16 <= 720) {
            iVar.f205486a = yf.c.DIMENSION_LEVEL_720;
            am0.j jVar2 = iVar.f205487b;
            jVar2.f4312a = TAVExporter.VIDEO_EXPORT_WIDTH;
            jVar2.f4313b = 1280;
        } else {
            iVar.f205486a = yf.c.DIMENSION_LEVEL_1080;
            am0.j jVar3 = iVar.f205487b;
            jVar3.f4312a = 1080;
            jVar3.f4313b = 1920;
        }
        zj0.h0 h0Var = (zj0.h0) bv4.n0.c(zj0.h0.class);
        ls0.w2 w2Var = ls0.w2.f300102d;
        if (!w2Var.d() || w2Var.a() == null) {
            js0.m0 m0Var = (js0.m0) h0Var;
            m0Var.getClass();
            int iG = v55.c1.f378898a.g(new RepairerConfigShootComposingTextureMode());
            if (iG == 1 || (iG != 2 && m0Var.ga(iw1.c0.clicfg_finder_maas_shoot_composing_texture_mode, 0) == 1)) {
                int iGa = m0Var.ga(iw1.c0.clicfg_finder_maas_shoot_composing_texture_mode_cache_size, 3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "use TextureVideoFrameSender cacheSize:" + iGa, null);
                bVar = new fr0.o(iGa);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "use ByteBufferVideoFrameSender", null);
                bVar = new fr0.b();
            }
            this.f283105p0 = bVar;
        }
        er0.k kVar = this.H1;
        kVar.getClass();
        h70.j jVar4 = (h70.j) bv4.n0.c(h70.j.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) jVar4).getClass();
        kVar.f223271c = pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false);
        q(this.f283111s == v.f282942d, null);
        N();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "outputInfo:" + this.Z, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof jr0.o0
            if (r0 == 0) goto L13
            r0 = r15
            jr0.o0 r0 = (jr0.o0) r0
            int r1 = r0.f282775h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282775h = r1
            goto L18
        L13:
            jr0.o0 r0 = new jr0.o0
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.f282773f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282775h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r1 = r0.f282772e
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.f282771d
            jr0.z7 r0 = (jr0.z7) r0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L73
        L2f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L37:
            kotlin.ResultKt.throwOnFailure(r15)
            zj0.p0 r15 = r14.H
            if (r15 != 0) goto L4b
            r15 = 0
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r1 = "doLoadFaceEffectModel >> but setup is error"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r15)
            yq0.s1 r15 = yq0.s1.f438624b
            yq0.s1 r15 = yq0.s1.f438624b
            return r15
        L4b:
            com.tencent.maas.material.g r2 = com.tencent.maas.material.g.FaceEffect
            boolean r4 = r15.V(r2)
            if (r4 == 0) goto L56
            yq0.s1 r15 = r14.W
            return r15
        L56:
            yq0.r1 r4 = yq0.r1.f438611g
            yq0.r1 r4 = yq0.r1.f438611g
            r4.f438615d = r3
            yq0.r1[] r4 = new yq0.r1[]{r4}
            java.util.List r4 = ph5.c0.k(r4)
            r0.f282771d = r14
            r0.f282772e = r4
            r0.f282775h = r3
            java.lang.Object r15 = r15.w(r2, r0)
            if (r15 != r1) goto L71
            return r1
        L71:
            r0 = r14
            r1 = r4
        L73:
            com.tencent.maas.material.MJMaterialPack r15 = (com.tencent.maas.material.MJMaterialPack) r15
            if (r15 == 0) goto Ld3
            java.util.List r2 = r15.a()
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r3
            if (r2 == 0) goto Ld3
            java.util.List r15 = r15.a()
            java.lang.Object r15 = ph5.n0.V(r15)
            com.tencent.maas.material.MJMaterialCategory r15 = (com.tencent.maas.material.MJMaterialCategory) r15
            java.util.List r15 = r15.a()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r15, r3)
            r2.<init>(r3)
            java.util.Iterator r15 = r15.iterator()
        L9f:
            boolean r3 = r15.hasNext()
            if (r3 == 0) goto Ld0
            java.lang.Object r3 = r15.next()
            com.tencent.maas.material.MJMaterialInfo r3 = (com.tencent.maas.material.MJMaterialInfo) r3
            yq0.r1 r13 = new yq0.r1
            java.lang.String r5 = r3.f29674b
            java.lang.String r4 = "getMaterialID(...)"
            kotlin.jvm.internal.o.f(r5, r4)
            java.lang.String r6 = r3.f29676d
            java.lang.String r4 = "getMaterialName(...)"
            kotlin.jvm.internal.o.f(r6, r4)
            java.lang.String r7 = r3.f29677e
            java.lang.String r3 = "getPreviewImageURL(...)"
            kotlin.jvm.internal.o.f(r7, r3)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 56
            r12 = 0
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r2.add(r13)
            goto L9f
        Ld0:
            r1.addAll(r2)
        Ld3:
            yq0.s1 r15 = new yq0.s1
            r15.<init>(r1)
            r0.W = r15
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.v(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof jr0.q0
            if (r0 == 0) goto L13
            r0 = r15
            jr0.q0 r0 = (jr0.q0) r0
            int r1 = r0.f282837h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282837h = r1
            goto L18
        L13:
            jr0.q0 r0 = new jr0.q0
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.f282835f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282837h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r1 = r0.f282834e
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.f282833d
            jr0.z7 r0 = (jr0.z7) r0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L73
        L2f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L37:
            kotlin.ResultKt.throwOnFailure(r15)
            zj0.p0 r15 = r14.H
            if (r15 != 0) goto L4b
            r15 = 0
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r1 = "doLoadMakeupModel >> but setup is error"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r15)
            yq0.c3 r15 = yq0.c3.f438488b
            yq0.c3 r15 = yq0.c3.f438488b
            return r15
        L4b:
            com.tencent.maas.material.g r2 = com.tencent.maas.material.g.Makeup
            boolean r4 = r15.V(r2)
            if (r4 == 0) goto L56
            yq0.c3 r15 = r14.V
            return r15
        L56:
            yq0.b3 r4 = yq0.b3.f438475g
            yq0.b3 r4 = yq0.b3.f438475g
            r4.f438479d = r3
            yq0.b3[] r4 = new yq0.b3[]{r4}
            java.util.List r4 = ph5.c0.k(r4)
            r0.f282833d = r14
            r0.f282834e = r4
            r0.f282837h = r3
            java.lang.Object r15 = r15.w(r2, r0)
            if (r15 != r1) goto L71
            return r1
        L71:
            r0 = r14
            r1 = r4
        L73:
            com.tencent.maas.material.MJMaterialPack r15 = (com.tencent.maas.material.MJMaterialPack) r15
            if (r15 == 0) goto Ld3
            java.util.List r2 = r15.a()
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r3
            if (r2 == 0) goto Ld3
            java.util.List r15 = r15.a()
            java.lang.Object r15 = ph5.n0.V(r15)
            com.tencent.maas.material.MJMaterialCategory r15 = (com.tencent.maas.material.MJMaterialCategory) r15
            java.util.List r15 = r15.a()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r15, r3)
            r2.<init>(r3)
            java.util.Iterator r15 = r15.iterator()
        L9f:
            boolean r3 = r15.hasNext()
            if (r3 == 0) goto Ld0
            java.lang.Object r3 = r15.next()
            com.tencent.maas.material.MJMaterialInfo r3 = (com.tencent.maas.material.MJMaterialInfo) r3
            yq0.b3 r13 = new yq0.b3
            java.lang.String r5 = r3.f29674b
            java.lang.String r4 = "getMaterialID(...)"
            kotlin.jvm.internal.o.f(r5, r4)
            java.lang.String r6 = r3.f29676d
            java.lang.String r4 = "getMaterialName(...)"
            kotlin.jvm.internal.o.f(r6, r4)
            java.lang.String r7 = r3.f29677e
            java.lang.String r3 = "getPreviewImageURL(...)"
            kotlin.jvm.internal.o.f(r7, r3)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 56
            r12 = 0
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r2.add(r13)
            goto L9f
        Ld0:
            r1.addAll(r2)
        Ld3:
            yq0.c3 r15 = new yq0.c3
            r15.<init>(r1)
            r0.V = r15
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object y(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof jr0.p1
            if (r0 == 0) goto L13
            r0 = r10
            jr0.p1 r0 = (jr0.p1) r0
            int r1 = r0.f282818h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282818h = r1
            goto L18
        L13:
            jr0.p1 r0 = new jr0.p1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f282816f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282818h
            r3 = 2
            r4 = 1
            oh5.f0 r5 = oh5.f0.f319900a
            r6 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2d
            goto L8e
        L2d:
            r10 = move-exception
            goto L93
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L37:
            java.lang.Object r2 = r0.f282815e
            zj0.p0 r2 = (zj0.p0) r2
            java.lang.Object r4 = r0.f282814d
            jr0.z7 r4 = (jr0.z7) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            zj0.p0 r2 = r9.H
            if (r2 != 0) goto L52
            java.lang.String r10 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r0 = "doRestartBeauty >> but setup is error"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r0, r6)
            return r5
        L52:
            r0.f282814d = r9
            r0.f282815e = r2
            r0.f282818h = r4
            java.lang.Object r10 = r9.r(r0)
            if (r10 != r1) goto L5f
            return r1
        L5f:
            r4 = r9
        L60:
            yq0.y r10 = r4.U
            java.util.List r10 = r10.f438667a
            java.util.Iterator r10 = r10.iterator()
        L68:
            boolean r7 = r10.hasNext()
            if (r7 == 0) goto L7a
            java.lang.Object r7 = r10.next()
            r8 = r7
            yq0.w r8 = (yq0.w) r8
            boolean r8 = r8.f438660a
            if (r8 == 0) goto L68
            goto L7b
        L7a:
            r7 = r6
        L7b:
            yq0.w r7 = (yq0.w) r7
            if (r7 == 0) goto La0
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2d
            r0.f282814d = r6     // Catch: java.lang.Throwable -> L2d
            r0.f282815e = r6     // Catch: java.lang.Throwable -> L2d
            r0.f282818h = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r10 = r4.z(r2, r7, r0)     // Catch: java.lang.Throwable -> L2d
            if (r10 != r1) goto L8e
            return r1
        L8e:
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L2d
            goto L9d
        L93:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L9d:
            kotlin.Result.m310boximpl(r10)
        La0:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.y(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z(zj0.p0 r25, yq0.w r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.z7.z(zj0.p0, yq0.w, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
