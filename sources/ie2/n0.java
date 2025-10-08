package ie2;

import android.view.View;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.x0;
import wq4.kd1;

/* loaded from: classes3.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f269554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f269555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f269556f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f269557g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q0 f269558h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kd1 f269559i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(e1 e1Var, View view, com.tencent.mm.plugin.finder.live.view.k0 k0Var, q0 q0Var, kd1 kd1Var, Continuation continuation) {
        super(2, continuation);
        this.f269555e = e1Var;
        this.f269556f = view;
        this.f269557g = k0Var;
        this.f269558h = q0Var;
        this.f269559i = kd1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f269555e, this.f269556f, this.f269557g, this.f269558h, this.f269559i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws org.json.JSONException {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f269554d
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            kotlin.ResultKt.throwOnFailure(r11)
            goto L25
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L15:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.e1 r11 = r10.f269555e
            if (r11 == 0) goto L31
            r10.f269554d = r2
            java.lang.Object r11 = r11.f(r10)
            if (r11 != r0) goto L25
            return r0
        L25:
            wq4.yn1 r11 = (wq4.yn1) r11
            if (r11 == 0) goto L31
            r0 = 3
            com.tencent.mm.protobuf.f r11 = r11.getCustom(r0)
            wq4.cu2 r11 = (wq4.cu2) r11
            goto L32
        L31:
            r11 = 0
        L32:
            if (r11 == 0) goto L6e
            uk2.b2 r3 = uk2.b2.f373613a
            r5 = 1177(0x499, float:1.65E-42)
            r6 = 0
            java.lang.String r7 = ""
            r8 = 0
            r9 = 1
            r4 = r11
            j11.w0 r0 = r3.c(r4, r5, r6, r7, r8, r9)
            qb2.d4 r1 = qb2.d4.f334257a
            android.view.View r3 = r10.f269556f
            android.content.Context r3 = r3.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            com.tencent.mm.plugin.finder.live.view.k0 r4 = r10.f269557g
            tb2.e r5 = r4.getBuContext()
            r1.o(r3, r5, r0, r4)
            yc2.u3 r0 = yc2.u3.N
            r1 = 17
            java.lang.String r11 = r11.getString(r1)
            if (r11 != 0) goto L64
            java.lang.String r11 = ""
        L64:
            ie2.q0 r1 = r10.f269558h
            wq4.kd1 r3 = r10.f269559i
            r1.g(r0, r3, r11)
            r1.f(r3, r2)
        L6e:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
