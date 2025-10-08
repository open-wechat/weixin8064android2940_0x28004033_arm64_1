package ia0;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

@cv4.b
/* loaded from: classes7.dex */
public final class r0 extends bv4.w implements ja0.c0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f268664d = "MicroMsg.FlutterStatusFeatureService";

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f268665e = kotlinx.coroutines.y0.b();

    /* renamed from: f, reason: collision with root package name */
    public boolean f268666f;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aa(java.lang.String r8, java.util.Map r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof ia0.o0
            if (r0 == 0) goto L13
            r0 = r10
            ia0.o0 r0 = (ia0.o0) r0
            int r1 = r0.f268649g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f268649g = r1
            goto L18
        L13:
            ia0.o0 r0 = new ia0.o0
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f268647e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f268649g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r8 = r0.f268646d
            bd0.p1 r8 = (bd0.p1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L73
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Class<b10.y> r10 = b10.y.class
            bv4.m r10 = bv4.n0.c(r10)
            b10.y r10 = (b10.y) r10
            a10.s0 r10 = (a10.s0) r10
            bd0.q r10 = r10.ma()
            bd0.p1 r2 = new bd0.p1
            java.lang.String r5 = "status"
            r2.<init>(r10, r5, r3)
            java.lang.String r10 = tf1.a.a()
            oh5.l r5 = new oh5.l
            java.lang.String r6 = "user_name"
            r5.<init>(r6, r10)
            oh5.l[] r10 = new oh5.l[]{r5}
            java.util.Map r10 = ph5.c1.k(r10)
            r9.putAll(r10)
            r9.toString()
            r0.f268646d = r2
            r0.f268649g = r4
            java.lang.Object r8 = r2.n(r8, r9, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            r8 = r2
        L73:
            java.lang.Class<com.tencent.mm.feature.emoji.api.t5> r9 = com.tencent.mm.feature.emoji.api.t5.class
            bv4.m r9 = bv4.n0.c(r9)
            com.tencent.mm.feature.emoji.api.t5 r9 = (com.tencent.mm.feature.emoji.api.t5) r9
            pq.h r9 = (pq.h) r9
            r9.getClass()
            pq.p r9 = new pq.p
            r9.<init>()
            java.lang.Class<ir2.g> r10 = ir2.g.class
            bv4.m r10 = bv4.n0.c(r10)
            ir2.g r10 = (ir2.g) r10
            hr2.e r10 = (hr2.e) r10
            io.flutter.embedding.engine.plugins.FlutterPlugin r10 = r10.aa(r3)
            r0 = 3
            io.flutter.embedding.engine.plugins.FlutterPlugin[] r0 = new io.flutter.embedding.engine.plugins.FlutterPlugin[r0]
            p54.b r1 = new p54.b
            r1.<init>()
            r2 = 0
            r0[r2] = r1
            r0[r4] = r10
            r10 = 2
            r0[r10] = r9
            java.util.List r9 = ph5.c0.i(r0)
            r8.a(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ia0.r0.aa(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean da(Context context, String str, Map pageExtraArguments, String activityClassName, FlutterPageStyle pageStyle) {
        kotlin.jvm.internal.o.g(pageExtraArguments, "pageExtraArguments");
        kotlin.jvm.internal.o.g(activityClassName, "activityClassName");
        kotlin.jvm.internal.o.g(pageStyle, "pageStyle");
        if (context != null) {
            if (!(str == null || str.length() == 0)) {
                kotlinx.coroutines.l.d(this.f268665e, null, null, new p0(this, str, pageExtraArguments, activityClassName, context, pageStyle, null), 3, null);
                return true;
            }
        }
        m2.j(this.f268664d, "openStatusPage: failed, " + context + ", " + str, null);
        return false;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
    }
}
