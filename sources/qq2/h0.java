package qq2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bd0.p1;
import bv4.n0;
import com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.flutter.MegaVideoUniversalService$feedUpdateListener$1;
import com.tencent.mm.plugin.flutter.plugin.LVNativePlugin;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterNoAnimationActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.pigeon.mega_video.MegaVideoCommCallback;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z0;
import qq2.z;
import urgen.ur_54A4.UR_720C;

@cv4.b
/* loaded from: classes9.dex */
public final class h0 extends ug0.o implements n00.o, ir2.f {

    /* renamed from: m */
    public final x0 f339054m;

    /* renamed from: n */
    public p1 f339055n;

    /* renamed from: o */
    public p1 f339056o;

    /* renamed from: p */
    public final String f339057p;

    /* renamed from: q */
    public String f339058q;

    /* renamed from: r */
    public final oh5.g f339059r;

    /* renamed from: s */
    public final kotlinx.coroutines.sync.d f339060s;

    /* renamed from: t */
    public long f339061t;

    /* renamed from: u */
    public long f339062u;

    /* renamed from: v */
    public final MegaVideoUniversalService$feedUpdateListener$1 f339063v;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.flutter.MegaVideoUniversalService$feedUpdateListener$1] */
    public h0() {
        Object objA = r3.a(null, 1, null);
        o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f339054m = y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.f339057p = "MegaVideo";
        this.f339059r = oh5.h.a(new s(this));
        this.f339060s = kotlinx.coroutines.sync.l.a(false, 1, null);
        this.f339061t = -1L;
        this.f339062u = -1L;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f339063v = new IListener<OnFinderFeedInfoUpdatedEvent>(b0Var) { // from class: com.tencent.mm.plugin.flutter.MegaVideoUniversalService$feedUpdateListener$1
            {
                this.__eventId = 1121981664;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnFinderFeedInfoUpdatedEvent event = (OnFinderFeedInfoUpdatedEvent) iEvent;
                o.g(event, "event");
                v.V(new z(event, this.f129095d));
                return false;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0016  */
    /* JADX WARN: Type inference failed for: r7v11, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r7v15, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Ca(qq2.h0 r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof qq2.t
            if (r0 == 0) goto L16
            r0 = r8
            qq2.t r0 = (qq2.t) r0
            int r1 = r0.f339085h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f339085h = r1
            goto L1b
        L16:
            qq2.t r0 = new qq2.t
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f339083f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f339085h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f339081d
            kotlinx.coroutines.sync.d r7 = (kotlinx.coroutines.sync.d) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L32
            goto L7e
        L32:
            r8 = move-exception
            goto L8b
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            java.lang.Object r7 = r0.f339082e
            kotlinx.coroutines.sync.d r7 = (kotlinx.coroutines.sync.d) r7
            java.lang.Object r2 = r0.f339081d
            qq2.h0 r2 = (qq2.h0) r2
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r2
            goto L66
        L4a:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "MicroMsg.MegaVideoUniversalService"
            java.lang.String r2 = "start to destroyEngine"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r5)
            kotlinx.coroutines.sync.d r8 = r7.f339060s
            r0.f339081d = r7
            r0.f339082e = r8
            r0.f339085h = r4
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            java.lang.Object r2 = r8.b(r5, r0)
            if (r2 != r1) goto L66
            goto L86
        L66:
            bd0.p1 r2 = r7.f339055n     // Catch: java.lang.Throwable -> L87
            r7.f339055n = r5     // Catch: java.lang.Throwable -> L87
            r7.f339058q = r5     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L7f
            java.lang.String r7 = r7.f339057p     // Catch: java.lang.Throwable -> L87
            r0.f339081d = r8     // Catch: java.lang.Throwable -> L87
            r0.f339082e = r5     // Catch: java.lang.Throwable -> L87
            r0.f339085h = r3     // Catch: java.lang.Throwable -> L87
            java.lang.Object r7 = r2.h(r7, r0)     // Catch: java.lang.Throwable -> L87
            if (r7 != r1) goto L7d
            goto L86
        L7d:
            r7 = r8
        L7e:
            r8 = r7
        L7f:
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r5)
            oh5.f0 r1 = oh5.f0.f319900a
        L86:
            return r1
        L87:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L8b:
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qq2.h0.Ca(qq2.h0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Fa(qq2.h0 r28, p00.a r29, androidx.lifecycle.o r30, java.lang.String r31, di5.a r32, kotlin.coroutines.Continuation r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qq2.h0.Fa(qq2.h0, p00.a, androidx.lifecycle.o, java.lang.String, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object Ka(h0 h0Var, String str, String str2, Map map, di5.p pVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            map = new LinkedHashMap();
        }
        Map map2 = map;
        if ((i16 & 8) != 0) {
            pVar = null;
        }
        return h0Var.Ia(str, str2, map2, pVar, continuation);
    }

    @Override // ir2.f
    public void A(String str, long j16, long j17, long j18) {
        h42.p pVarS3;
        if (this.f339062u == j17 || str == null) {
            return;
        }
        this.f339062u = j17;
        long j19 = this.f339061t;
        if (j19 == -1 || j17 - j19 > 1000 || j17 < j19) {
            dl2.w wVar = dl2.w.f214876a;
            wVar.m(str, j17, j18);
            long j26 = dl2.w.c(wVar, str, false, false, false, 14, null).field_feedId;
            Context contextMa = Ma();
            if (contextMa != null) {
                g42.f fVar = new g42.f(3);
                fVar.f236022j = j26;
                long j27 = 1000;
                fVar.f236020h = (int) (j17 / j27);
                fVar.f236021i = (int) (j18 / j27);
                jz jzVar = contextMa instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) contextMa).a(jz.class) : null;
                if (jzVar != null && (pVarS3 = jzVar.S3()) != null) {
                    pVarS3.a(fVar);
                }
            }
            this.f339061t = j17;
        }
    }

    @Override // ug0.o
    public void Ba() {
        dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Ia(java.lang.String r17, java.lang.String r18, java.util.Map r19, di5.p r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qq2.h0.Ia(java.lang.String, java.lang.String, java.util.Map, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Context Ma() {
        LVNativePlugin lVNativePlugin;
        p1 p1Var = this.f339056o;
        if (p1Var == null) {
            p1Var = this.f339055n;
        }
        if (p1Var == null || (lVNativePlugin = (LVNativePlugin) p1Var.j(LVNativePlugin.class)) == null) {
            return null;
        }
        Activity activity = lVNativePlugin.f129100e;
        if (activity != null) {
            return activity;
        }
        Context context = lVNativePlugin.f129099d;
        if (context != null) {
            return context;
        }
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return context2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0015  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Na(androidx.appcompat.app.AppCompatActivity r13, java.lang.String r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qq2.h0.Na(androidx.appcompat.app.AppCompatActivity, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Pa(Context context, Map params, boolean z16, Bundle extras, FinderObject finderObject, String str) {
        String str2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(extras, "extras");
        if (str == null) {
            String strC = this.f339058q;
            if (strC == null) {
                ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
                strC = fx1.b.c();
            }
            str2 = strC;
        } else {
            str2 = str;
        }
        m2.j("MicroMsg.MegaVideoUniversalService", "jumpPlayerDetailUI isForceLandscape:" + z16 + ", finderContextId:" + str2, null);
        extras.putBoolean("is_force_land_scape", z16);
        extras.putString("key_context_id", str2);
        ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).fa(hj1.b.f262067v);
        ((xe2.f) n0.c(xe2.f.class)).da(context, null);
        int i16 = n53.x.f309020d;
        UR_720C.UR_AD0F();
        boolean z17 = extras.getBoolean("showEnterAnimation");
        kotlinx.coroutines.l.d(this.f339054m, null, z0.UNDISPATCHED, new b0(this, str2, params, finderObject, context, z17 ? MegaVideoFlutterNoAnimationActivity.class : MegaVideoFlutterActivity.class, extras, z17, null), 1, null);
    }

    public void Ra(String key, Map data) {
        LVNativePlugin lVNativePlugin;
        MegaVideoCommCallback megaVideoCommCallback;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        p1 p1Var = this.f339055n;
        if (p1Var == null || (lVNativePlugin = (LVNativePlugin) p1Var.j(LVNativePlugin.class)) == null || (megaVideoCommCallback = lVNativePlugin.f129102g) == null) {
            return;
        }
        megaVideoCommCallback.onEvent(key, data, xq2.q.f427039d);
    }

    @Override // ug0.o
    public void ya(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        alive();
    }
}
