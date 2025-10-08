package f74;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226872d;

    /* renamed from: e, reason: collision with root package name */
    public int f226873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f226874f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u7 f226875g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f226876h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f226877i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f226878m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(String str, u7 u7Var, Map map, Context context, FlutterPageStyle flutterPageStyle, Continuation continuation) {
        super(2, continuation);
        this.f226874f = str;
        this.f226875g = u7Var;
        this.f226876h = map;
        this.f226877i = context;
        this.f226878m = flutterPageStyle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n7(this.f226874f, this.f226875g, this.f226876h, this.f226877i, this.f226878m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r9 = r15
            uh5.a r10 = uh5.a.f373049d
            int r0 = r9.f226873e
            r8 = 3
            r1 = 2
            r11 = 0
            oh5.f0 r12 = oh5.f0.f319900a
            f74.u7 r13 = r9.f226875g
            r2 = 1
            if (r0 == 0) goto L36
            if (r0 == r2) goto L2b
            if (r0 == r1) goto L22
            if (r0 != r8) goto L1a
            kotlin.ResultKt.throwOnFailure(r16)
            goto Lb2
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L22:
            java.lang.Object r0 = r9.f226872d
            bd0.p1 r0 = (bd0.p1) r0
            kotlin.ResultKt.throwOnFailure(r16)
            goto L8e
        L2b:
            java.lang.Object r0 = r9.f226872d
            f74.u7 r0 = (f74.u7) r0
            kotlin.ResultKt.throwOnFailure(r16)
            r2 = r0
            r0 = r16
            goto L64
        L36:
            kotlin.ResultKt.throwOnFailure(r16)
            java.lang.String r0 = r9.f226874f
            int r0 = r0.length()
            if (r0 != 0) goto L43
            r0 = r2
            goto L44
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L4f
            java.lang.String r0 = "MicroMsg.TingRouter"
            java.lang.String r1 = "openTingPageUseNewEngine routeName is empty!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r11)
            return r12
        L4f:
            f74.f6 r0 = f74.u7.f227023s
            boolean r0 = r13.v()
            if (r0 != 0) goto L58
            return r12
        L58:
            r9.f226872d = r13
            r9.f226873e = r2
            java.lang.Object r0 = r13.N(r15)
            if (r0 != r10) goto L63
            return r10
        L63:
            r2 = r13
        L64:
            r3 = r0
            bd0.q r3 = (bd0.q) r3
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            bd0.p1 r14 = f74.u7.s(r2, r3, r4, r5, r6, r7)
            f74.u7 r0 = r9.f226875g
            java.lang.String r2 = r9.f226874f
            java.util.Map r3 = r9.f226876h
            if (r3 == 0) goto L7c
            java.util.Map r3 = ph5.c1.q(r3)
            goto L7d
        L7c:
            r3 = r11
        L7d:
            r4 = 0
            r6 = 4
            r7 = 0
            r9.f226872d = r14
            r9.f226873e = r1
            r1 = r14
            r5 = r15
            java.lang.Object r0 = f74.u7.J(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r10) goto L8d
            return r10
        L8d:
            r0 = r14
        L8e:
            f74.f6 r1 = f74.u7.f227023s
            java.util.List r1 = r13.P()
            r0.a(r1)
            android.content.Context r1 = r9.f226877i
            com.tencent.mm.flutter.ui.FlutterPageStyle r2 = r9.f226878m
            if (r2 != 0) goto L9f
            com.tencent.mm.flutter.ui.FlutterPageStyle r2 = f74.u7.f227024t
        L9f:
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 28
            r13 = 0
            r9.f226872d = r11
            r9.f226873e = r8
            r6 = r15
            r8 = r13
            java.lang.Object r0 = bd0.p1.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r10) goto Lb2
            return r10
        Lb2:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.n7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
