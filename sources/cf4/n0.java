package cf4;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes9.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final ge4.e f23456a;

    /* renamed from: b, reason: collision with root package name */
    public r3 f23457b;

    public n0(ge4.e parameter) {
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f23456a = parameter;
    }

    public static final void c(n0 n0Var) {
        vc5.g.c("WeCoinSubscribeMemberLogic", "show error");
        h0 h0Var = h0.f23430d;
        FragmentActivity fragmentActivity = n0Var.f23456a.f237820a;
        e1.D(fragmentActivity, fragmentActivity.getString(R.string.lhn), "", n0Var.f23456a.f237820a.getString(R.string.l9_), false, h0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(ge4.h r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof cf4.f0
            if (r0 == 0) goto L13
            r0 = r11
            cf4.f0 r0 = (cf4.f0) r0
            int r1 = r0.f23424i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23424i = r1
            goto L18
        L13:
            cf4.f0 r0 = new cf4.f0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f23422g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f23424i
            r3 = 0
            r4 = 0
            java.lang.String r5 = "WeCoinSubscribeMemberLogic"
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L3f
            if (r2 == r7) goto L37
            if (r2 != r6) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lbe
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            java.lang.Object r10 = r0.f23419d
            cf4.n0 r10 = (cf4.n0) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6d
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r11 = "continueSubscribe"
            vc5.g.c(r5, r11)
            java.lang.String r11 = "startLoading"
            vc5.g.c(r5, r11)
            ge4.e r11 = r9.f23456a
            androidx.fragment.app.FragmentActivity r11 = r11.f237820a
            r2 = 2131770702(0x7f103d4e, float:1.9172714E38)
            java.lang.String r2 = r11.getString(r2)
            r8 = 3
            com.tencent.mm.ui.widget.dialog.r3 r11 = com.tencent.mm.ui.widget.dialog.r3.g(r11, r2, r3, r8, r4)
            r9.f23457b = r11
            di5.l r10 = r10.f237837d
            r0.f23419d = r9
            r0.f23424i = r7
            java.lang.Object r11 = r10.invoke(r0)
            if (r11 != r1) goto L6c
            return r1
        L6c:
            r10 = r9
        L6d:
            byte[] r11 = (byte[]) r11
            r10.getClass()
            java.lang.String r2 = "endLoading"
            vc5.g.c(r5, r2)
            com.tencent.mm.ui.widget.dialog.r3 r2 = r10.f23457b
            if (r2 == 0) goto L7e
            r2.dismiss()
        L7e:
            r10.f23457b = r4
            ge4.o r2 = new ge4.o
            ge4.i r4 = ge4.i.f237842d
            r2.<init>(r4)
            if (r11 == 0) goto Lbf
            int r4 = r11.length
            if (r4 != 0) goto L8d
            r3 = r7
        L8d:
            if (r3 == 0) goto L90
            goto Lbf
        L90:
            r0.f23419d = r10
            r0.f23420e = r11
            r0.f23421f = r2
            r0.f23424i = r6
            th5.n r3 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r3.<init>(r0)
            ge4.m r0 = new ge4.m
            ge4.e r4 = r10.f23456a
            androidx.fragment.app.FragmentActivity r4 = r4.f237820a
            cf4.g0 r5 = new cf4.g0
            r5.<init>(r3, r2, r10)
            r0.<init>(r4, r11, r5)
            cf4.e0 r10 = new cf4.e0
            r10.<init>(r0)
            r10.d()
            java.lang.Object r11 = r3.a()
            if (r11 != r1) goto Lbe
            return r1
        Lbe:
            return r11
        Lbf:
            java.lang.String r11 = "getOrderBuff == null || isEmpty"
            vc5.g.a(r5, r11)
            r10.b()
            ge4.f r10 = new ge4.f
            ge4.g r11 = ge4.g.f237830d
            r10.<init>(r11, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cf4.n0.a(ge4.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        FragmentActivity fragmentActivity = this.f23456a.f237820a;
        if (!(fragmentActivity instanceof MMActivity)) {
            vc5.g.c("WeCoinSubscribeMemberLogic", "context is not MMActivity");
            c(this);
        } else if (((MMActivity) fragmentActivity).isShowDialog()) {
            vc5.g.c("WeCoinSubscribeMemberLogic", "already show error");
        } else {
            c(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(ge4.h r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cf4.n0.d(ge4.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof cf4.m0
            if (r0 == 0) goto L13
            r0 = r9
            cf4.m0 r0 = (cf4.m0) r0
            int r1 = r0.f23454g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23454g = r1
            goto L18
        L13:
            cf4.m0 r0 = new cf4.m0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f23452e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f23454g
            java.lang.String r3 = "WeCoinSubscribeMemberLogic"
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L44
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto La8
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9c
        L3c:
            java.lang.Object r2 = r0.f23451d
            cf4.n0 r2 = (cf4.n0) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L79
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = "start"
            vc5.g.c(r3, r9)
            ef4.z3 r9 = new ef4.z3
            ge4.e r2 = r8.f23456a
            androidx.fragment.app.FragmentActivity r7 = r2.f237820a
            r9.<init>(r7, r2)
            r0.f23451d = r8
            r0.f23454g = r6
            java.lang.String r2 = "WeCoinSubscribePanel"
            java.lang.String r6 = "getPricerTier"
            vc5.g.c(r2, r6)
            th5.n r2 = new th5.n
            kotlin.coroutines.Continuation r6 = uh5.f.b(r0)
            r2.<init>(r6)
            r9.f221149q = r2
            com.tencent.mm.ui.widget.dialog.v1 r9 = r9.f221135c
            r9.q()
            java.lang.Object r9 = r2.a()
            if (r9 != r1) goto L78
            return r1
        L78:
            r2 = r8
        L79:
            ge4.h r9 = (ge4.h) r9
            r6 = 0
            if (r9 != 0) goto L8b
            java.lang.String r9 = "getPriceTier == null, user cancel"
            vc5.g.c(r3, r9)
            ge4.f r9 = new ge4.f
            ge4.g r0 = ge4.g.f237831e
            r9.<init>(r0, r6)
            return r9
        L8b:
            ge4.i r3 = ge4.i.f237843e
            ge4.i r7 = r9.f237836c
            if (r7 != r3) goto L9d
            r0.f23451d = r6
            r0.f23454g = r5
            java.lang.Object r9 = r2.d(r9, r0)
            if (r9 != r1) goto L9c
            return r1
        L9c:
            return r9
        L9d:
            r0.f23451d = r6
            r0.f23454g = r4
            java.lang.Object r9 = r2.a(r9, r0)
            if (r9 != r1) goto La8
            return r1
        La8:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: cf4.n0.e(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
