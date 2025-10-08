package sb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f354553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354555f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354556g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(od2.b2 b2Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f354554e = b2Var;
        this.f354555f = h0Var;
        this.f354556g = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o2 o2Var = new o2(this.f354554e, this.f354555f, this.f354556g, continuation);
        o2Var.f354553d = obj;
        return o2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0073  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.f354553d
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            boolean r8 = kotlinx.coroutines.y0.h(r8)
            oh5.f0 r0 = oh5.f0.f319900a
            if (r8 != 0) goto L12
            return r0
        L12:
            od2.b2 r8 = r7.f354554e
            com.tencent.mm.ui.widget.MMNeat7extView r1 = r8.f318002e
            int r1 = r1.getLineCount()
            r2 = 1
            r3 = 0
            kotlin.jvm.internal.h0 r4 = r7.f354556g
            if (r1 <= r2) goto L73
            com.tencent.mm.ui.widget.MMNeat7extView r1 = r8.f318002e
            java.lang.CharSequence r1 = r1.a()
            kotlin.jvm.internal.h0 r2 = r7.f354555f
            java.lang.Object r5 = r2.f292782d
            boolean r1 = kotlin.jvm.internal.o.b(r1, r5)
            if (r1 == 0) goto L73
            java.lang.Object r1 = r4.f292782d
            r5 = r1
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            int r1 = r1.getPaddingTop()
            java.lang.Object r4 = r4.f292782d
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            int r4 = r4.getPaddingBottom()
            r5.setPadding(r3, r1, r3, r4)
            com.tencent.mm.ui.widget.MMNeat7extView r1 = r8.f318002e
            r4 = 5
            r1.setSpacingAdd(r4)
            java.lang.Object r1 = r2.f292782d
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            android.text.SpannableStringBuilder r1 = android.text.SpannableStringBuilder.valueOf(r1)
            android.text.style.LeadingMarginSpan$Standard r4 = new android.text.style.LeadingMarginSpan$Standard
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r6 = 6
            int r5 = com.tencent.mm.ui.lk.a(r5, r6)
            r4.<init>(r3, r5)
            java.lang.Object r2 = r2.f292782d
            com.tencent.mm.pluginsdk.ui.span.d0 r2 = (com.tencent.mm.pluginsdk.ui.span.d0) r2
            int r2 = r2.length()
            r5 = 33
            r1.setSpan(r4, r3, r2, r5)
            com.tencent.mm.ui.widget.MMNeat7extView r8 = r8.f318002e
            r8.b(r1)
            goto L91
        L73:
            java.lang.Object r8 = r4.f292782d
            r1 = r8
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            int r8 = r8.getPaddingTop()
            java.lang.Object r2 = r4.f292782d
            android.widget.RelativeLayout r2 = (android.widget.RelativeLayout) r2
            int r2 = r2.getPaddingRight()
            java.lang.Object r4 = r4.f292782d
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            int r4 = r4.getPaddingBottom()
            r1.setPadding(r3, r8, r2, r4)
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.o2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
