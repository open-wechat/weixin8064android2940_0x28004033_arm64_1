package te2;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f364038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f364039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f364040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MMActivity mMActivity, View view, Continuation continuation) {
        super(2, continuation);
        this.f364039e = mMActivity;
        this.f364040f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f364039e, this.f364040f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f364038d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r10)
            goto L52
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L35
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Class<pp2.f5> r10 = pp2.f5.class
            bv4.m r10 = bv4.n0.c(r10)
            pp2.f5 r10 = (pp2.f5) r10
            r9.f364038d = r3
            dz0.w6 r10 = (dz0.w6) r10
            com.tencent.mm.ui.MMActivity r1 = r9.f364039e
            r3 = 0
            java.lang.Object r10 = r10.lh(r1, r3, r9)
            if (r10 != r0) goto L35
            return r0
        L35:
            oh5.l r10 = (oh5.l) r10
            java.lang.Object r10 = r10.f319907d
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L70
            qb2.d4 r3 = qb2.d4.f334257a
            com.tencent.mm.ui.MMActivity r4 = r9.f364039e
            r5 = 0
            r7 = 2
            r8 = 0
            r9.f364038d = r2
            r6 = r9
            java.lang.Object r10 = qb2.d4.j(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L52
            return r0
        L52:
            java.lang.Number r10 = (java.lang.Number) r10
            long r0 = r10.longValue()
            r2 = 0
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 < 0) goto L70
            android.view.View r10 = r9.f364040f
            r2 = 2131323564(0x7f096aac, float:1.826581E38)
            android.view.View r10 = r10.findViewById(r2)
            android.widget.TextView r10 = (android.widget.TextView) r10
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r10.setText(r0)
        L70:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
