package te2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.fs1;

/* loaded from: classes.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f363921d;

    /* renamed from: e */
    public final /* synthetic */ Context f363922e;

    /* renamed from: f */
    public final /* synthetic */ fs1 f363923f;

    /* renamed from: g */
    public final /* synthetic */ String f363924g;

    /* renamed from: h */
    public final /* synthetic */ us4.n f363925h;

    /* renamed from: i */
    public final /* synthetic */ qp2.f f363926i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context, fs1 fs1Var, String str, us4.n nVar, qp2.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f363922e = context;
        this.f363923f = fs1Var;
        this.f363924g = str;
        this.f363925h = nVar;
        this.f363926i = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f363922e, this.f363923f, this.f363924g, this.f363925h, this.f363926i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0084  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f363921d
            qp2.f r2 = r11.f363926i
            us4.n r3 = r11.f363925h
            java.lang.String r4 = "FinderLiveLotteryGiftCreate"
            wq4.fs1 r5 = r11.f363923f
            android.content.Context r6 = r11.f363922e
            r7 = 2
            r8 = 1
            r9 = 0
            if (r1 == 0) goto L27
            if (r1 == r8) goto L23
            if (r1 != r7) goto L1b
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6f
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Class<pp2.f5> r12 = pp2.f5.class
            bv4.m r12 = bv4.n0.c(r12)
            pp2.f5 r12 = (pp2.f5) r12
            com.tencent.mm.protobuf.g r1 = r5.getByteString(r7)
            if (r1 == 0) goto L3d
            byte[] r1 = r1.g()
            goto L3e
        L3d:
            r1 = r9
        L3e:
            if (r1 != 0) goto L43
            r1 = 0
            byte[] r1 = new byte[r1]
        L43:
            r11.f363921d = r8
            dz0.w6 r12 = (dz0.w6) r12
            java.lang.String r10 = r11.f363924g
            java.lang.Object r12 = r12.mf(r6, r1, r10, r11)
            if (r12 != r0) goto L50
            return r0
        L50:
            oh5.l r12 = (oh5.l) r12
            java.lang.Object r1 = r12.f319907d
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L9d
            te2.l0 r12 = te2.l0.f363972a
            java.lang.String r1 = r5.getString(r8)
            if (r1 != 0) goto L66
            java.lang.String r1 = ""
        L66:
            r11.f363921d = r7
            java.lang.Object r12 = te2.l0.b(r12, r1, r11)
            if (r12 != r0) goto L6f
            return r0
        L6f:
            wq4.eh1 r12 = (wq4.eh1) r12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "pollResult bill_status:"
            r0.<init>(r1)
            if (r12 == 0) goto L84
            int r1 = r12.getInteger(r8)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r1)
            goto L85
        L84:
            r5 = r9
        L85:
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r9)
            oh5.l r0 = new oh5.l
            java.lang.String r1 = "poll finish"
            r0.<init>(r1, r12)
            r3.a(r0)
            r2.b()
            goto Lce
        L9d:
            r0 = 2131763922(0x7f1022d2, float:1.9158963E38)
            java.lang.String r0 = r6.getString(r0)
            tw4.u7.m(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[finderPayFullWholeProcess] errCode:"
            r0.<init>(r1)
            java.lang.Object r12 = r12.f319908e
            java.lang.String r12 = (java.lang.String) r12
            r0.append(r12)
            java.lang.String r12 = ", "
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r12, r9)
            oh5.l r12 = new oh5.l
            java.lang.String r0 = "pay fail"
            r12.<init>(r0, r9)
            r3.a(r12)
            r2.b()
        Lce:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
