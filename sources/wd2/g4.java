package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f390882d;

    /* renamed from: e, reason: collision with root package name */
    public int f390883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p4 f390884f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f390885g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(p4 p4Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f390884f = p4Var;
        this.f390885g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g4(this.f390884f, this.f390885g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws org.json.JSONException {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f390883e
            r2 = 1
            wd2.p4 r3 = r13.f390884f
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r13.f390882d
            com.tencent.mm.plugin.finder.assist.i9 r0 = (com.tencent.mm.plugin.finder.assist.i9) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L53
        L13:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1b:
            kotlin.ResultKt.throwOnFailure(r14)
            com.tencent.mm.plugin.finder.assist.f9 r4 = com.tencent.mm.plugin.finder.assist.i9.f96777f
            androidx.appcompat.app.AppCompatActivity r5 = r3.getActivity()
            androidx.appcompat.app.AppCompatActivity r14 = r3.getActivity()
            android.content.res.Resources r14 = r14.getResources()
            r1 = 2131768241(0x7f1033b1, float:1.9167723E38)
            java.lang.String r6 = r14.getString(r1)
            r7 = 500(0x1f4, double:2.47E-321)
            r9 = 0
            r10 = 8
            r11 = 0
            com.tencent.mm.plugin.finder.assist.i9 r14 = com.tencent.mm.plugin.finder.assist.f9.a(r4, r5, r6, r7, r9, r10, r11)
            r14.a()
            kotlinx.coroutines.e1 r1 = r3.f391034s
            if (r1 == 0) goto L56
            r13.f390882d = r14
            r13.f390883e = r2
            kotlinx.coroutines.f1 r1 = (kotlinx.coroutines.f1) r1
            java.lang.Object r1 = r1.f(r13)
            if (r1 != r0) goto L51
            return r0
        L51:
            r0 = r14
            r14 = r1
        L53:
            kd2.h r14 = (kd2.h) r14
            goto L5a
        L56:
            r0 = 0
            r12 = r0
            r0 = r14
            r14 = r12
        L5a:
            r0.b()
            if (r14 == 0) goto L66
            int r0 = r3.f391023e
            int r1 = r13.f390885g
            wd2.p4.B3(r3, r1, r0, r14)
        L66:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.g4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
