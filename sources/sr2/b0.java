package sr2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.flutter_voip.EventParams;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes12.dex */
public final class b0 implements or2.e {

    /* renamed from: e */
    public static VoIPFlutterApi f358302e;

    /* renamed from: f */
    public static String f358303f;

    /* renamed from: g */
    public static String f358304g;

    /* renamed from: h */
    public static bd0.w f358305h;

    /* renamed from: d */
    public static final b0 f358301d = new b0();

    /* renamed from: i */
    public static final boolean f358306i = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_flutter_voip_destroy_engine_if_idle, true);

    /* renamed from: m */
    public static final Set f358307m = new LinkedHashSet();

    /* renamed from: n */
    public static final e f358308n = new e(Looper.getMainLooper());

    /* renamed from: o */
    public static final k0 f358309o = z.f358376d;

    /* renamed from: p */
    public static final k0 f358310p = t.f358362d;

    /* renamed from: q */
    public static final k0 f358311q = a0.f358299d;

    /* renamed from: r */
    public static final HashMap f358312r = new HashMap(4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(sr2.b0 r12, java.lang.String r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr2.b0.b(sr2.b0, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // or2.e
    public void U8(String engineId) {
        kotlin.jvm.internal.o.g(engineId, "engineId");
        i2 i2VarFa = yc4.v.fa();
        rr2.m mVar = new rr2.m(engineId);
        i2VarFa.getClass();
        m2.j("MicroMsg.Voip.VoipService", "setMgr", null);
        i2VarFa.f166577d = true;
        i2VarFa.f166575b = mVar;
        if (f358307m.remove(engineId)) {
            m2.j("MicroMsg.FlutterVoipService", "remove timeout task for ".concat(engineId), null);
        }
    }

    @Override // or2.e
    public String Yb(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (intent.hasExtra("cached_engine_id")) {
            return intent.getStringExtra("cached_engine_id");
        }
        return null;
    }

    @Override // or2.e
    public zc4.a a4(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        return new mr2.c((VideoActivity) activity);
    }

    @Override // or2.e
    public void b4(Context context, String talkerUsername, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerUsername, "talkerUsername");
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("geLaunchIntentAsync, stack: ");
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.FlutterVoipService", sb6.toString(), null);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new f(talkerUsername, callback, z16, context, null), 3, null);
    }

    public final void f() {
        m2.j("MicroMsg.FlutterVoipService", "dispose()", null);
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279518w.removeObserver(f358309o);
        yc4.v.aa().f269422b.removeObserver(f358310p);
        yc4.v.aa().f269427g.removeObserver(f358311q);
        kotlinx.coroutines.l.d(y0.b(), null, null, new d(null), 3, null);
        f358302e = null;
        f358304g = null;
        f358303f = null;
    }

    public final void l(pr2.b reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        VoIPFlutterApi voIPFlutterApi = f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onCompleted(reason.ordinal(), new c("callback onCompleted(" + reason + ')'));
        }
    }

    public final void n(pr2.g type, String str) {
        kotlin.jvm.internal.o.g(type, "type");
        EventParams eventParams = new EventParams(type.ordinal(), str == null ? "" : str);
        VoIPFlutterApi voIPFlutterApi = f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onEvent(eventParams, new c("callback onEvent(" + type + ", " + str + ')'));
        }
    }

    public final void o(int i16, int i17) {
        VoIPFlutterApi voIPFlutterApi;
        VoIPFlutterApi voIPFlutterApi2;
        VoIPFlutterApi voIPFlutterApi3;
        pr2.d dVarA = pr2.d.f330199d.a(i17);
        m2.j("MicroMsg.FlutterVoipService", "onNewState: action=0x" + Integer.toHexString(i16) + ", newState=0x" + Integer.toHexString(i17) + ", status:" + dVarA, null);
        switch (i16) {
            case 4097:
                if (dVarA == pr2.d.f330202g && (voIPFlutterApi = f358302e) != null) {
                    voIPFlutterApi.onRespond(new c("callback onRespond"));
                    break;
                }
                break;
            case 4098:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330192e);
                    break;
                }
                break;
            case 4099:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330193f);
                    break;
                }
                break;
            case 4100:
                if (dVarA == pr2.d.f330203h && (voIPFlutterApi2 = f358302e) != null) {
                    voIPFlutterApi2.onAccepted(new c("callback onAccepted"));
                    break;
                }
                break;
            case 4101:
                VoIPFlutterApi voIPFlutterApi4 = f358302e;
                if (voIPFlutterApi4 != null) {
                    voIPFlutterApi4.onModeChanged(false, new m(false));
                    break;
                }
                break;
            case 4103:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330194g);
                    break;
                }
                break;
            case 4104:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330195h);
                    break;
                }
                break;
            case 4105:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330191d);
                    break;
                }
                break;
            case 4107:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330197m);
                    break;
                }
                break;
            case 4108:
                if (dVarA == pr2.d.f330205m) {
                    l(pr2.b.f330196i);
                    break;
                }
                break;
            case 4111:
                VoIPFlutterApi voIPFlutterApi5 = f358302e;
                if (voIPFlutterApi5 != null) {
                    voIPFlutterApi5.onModeChanged(false, new m(false));
                }
                if (dVarA == pr2.d.f330203h && (voIPFlutterApi3 = f358302e) != null) {
                    voIPFlutterApi3.onAccepted(new c("callback onAccepted"));
                    break;
                }
                break;
        }
        if (i17 == 8) {
            if (((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
                return;
            }
            u0 u0Var = t0.f344539d;
            n nVar = n.f358330d;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(nVar, 2000L, false);
        }
    }

    public final void p(or2.f surfaceHolder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(surfaceHolder, "surfaceHolder");
        int i19 = surfaceHolder.f321498d;
        if (i19 == i16 && surfaceHolder.f321499e == i17 && surfaceHolder.f321500f == i18) {
            return;
        }
        int i26 = surfaceHolder.f321499e;
        int i27 = surfaceHolder.f321500f;
        surfaceHolder.f321498d = i16;
        surfaceHolder.f321499e = i17;
        surfaceHolder.f321500f = i18;
        surfaceHolder.f321497c.f321501d.setDefaultBufferSize(i16, i17);
        ((t0) t0.f344539d).B(new q(surfaceHolder, i16, i17, i18, i19, i26, i27));
    }

    public final void q(rr2.a surfaceHolder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(surfaceHolder, "surfaceHolder");
        int i19 = surfaceHolder.f348722d;
        if (i19 == i16 && surfaceHolder.f348723e == i17 && surfaceHolder.f348724f == i18) {
            return;
        }
        int i26 = surfaceHolder.f348723e;
        int i27 = surfaceHolder.f348724f;
        surfaceHolder.f348722d = i16;
        surfaceHolder.f348723e = i17;
        surfaceHolder.f348724f = i18;
        surfaceHolder.f348721c.f366729d.setDefaultBufferSize(i16, i17);
        ((t0) t0.f344539d).B(new s(surfaceHolder, i16, i17, i18, i19, i26, i27));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(cm3.i r12) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "responseRingtoneInfo: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.FlutterVoipService"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.String r0 = ""
            if (r12 == 0) goto L1f
            java.lang.String r1 = r12.f25283h
            if (r1 != 0) goto L1d
            goto L1f
        L1d:
            r5 = r1
            goto L20
        L1f:
            r5 = r0
        L20:
            if (r12 == 0) goto L29
            java.lang.String r1 = r12.f25285j
            if (r1 != 0) goto L27
            goto L29
        L27:
            r6 = r1
            goto L2a
        L29:
            r6 = r0
        L2a:
            if (r12 == 0) goto L33
            java.lang.String r1 = r12.f25286k
            if (r1 != 0) goto L31
            goto L33
        L31:
            r4 = r1
            goto L34
        L33:
            r4 = r0
        L34:
            if (r12 == 0) goto L44
            yq4.n0 r1 = r12.f25281f
            if (r1 == 0) goto L44
            yq4.f0 r1 = r1.f438785e
            if (r1 == 0) goto L44
            int r1 = r1.f438727n
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L44:
            if (r2 != 0) goto L47
            goto L51
        L47:
            int r1 = r2.intValue()
            if (r1 != 0) goto L51
            java.lang.String r1 = "qq_music"
        L4f:
            r7 = r1
            goto L5f
        L51:
            if (r2 != 0) goto L54
            goto L5e
        L54:
            int r1 = r2.intValue()
            r2 = 1
            if (r1 != r2) goto L5e
            java.lang.String r1 = "qq_music_vip"
            goto L4f
        L5e:
            r7 = r0
        L5f:
            if (r12 == 0) goto L64
            long r1 = r12.f25290o
            goto L66
        L64:
            r1 = 0
        L66:
            r8 = r1
            if (r12 == 0) goto L70
            java.lang.String r12 = r12.f25291p
            if (r12 != 0) goto L6e
            goto L70
        L6e:
            r10 = r12
            goto L71
        L70:
            r10 = r0
        L71:
            com.tencent.pigeon.flutter_voip.RingtoneInfo r12 = new com.tencent.pigeon.flutter_voip.RingtoneInfo
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r10)
            com.tencent.pigeon.flutter_voip.VoIPFlutterApi r0 = sr2.b0.f358302e
            if (r0 == 0) goto L96
            sr2.c r1 = new sr2.c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "callback responseRingtoneInfo("
            r2.<init>(r3)
            r2.append(r12)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r0.responseRingtoneInfo(r12, r1)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sr2.b0.r(cm3.i):void");
    }
}
