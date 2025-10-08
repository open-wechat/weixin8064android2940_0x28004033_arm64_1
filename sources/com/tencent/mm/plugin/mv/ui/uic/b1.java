package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f142225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r64.a f142226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(e1 e1Var, r64.a aVar, c1 c1Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f142225d = e1Var;
        this.f142226e = aVar;
        this.f142227f = appCompatActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0013 A[SYNTHETIC] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            com.tencent.mm.plugin.mv.ui.uic.e1 r0 = r12.f142225d
            java.util.HashMap r1 = r0.f142296i
            java.util.Collection r1 = r1.values()
            java.lang.String r2 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L13:
            boolean r2 = r1.hasNext()
            oh5.f0 r3 = oh5.f0.f319900a
            if (r2 == 0) goto Lcf
            java.lang.Object r2 = r1.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L13
            r64.a r4 = r12.f142226e
            java.lang.Object r4 = r4.f342881q
            boolean r5 = r4 instanceof com.tencent.mm.protocal.protobuf.FinderObject
            r6 = 8
            if (r5 == 0) goto Lca
            r5 = r4
            com.tencent.mm.protocal.protobuf.FinderObject r5 = (com.tencent.mm.protocal.protobuf.FinderObject) r5
            com.tencent.mm.protocal.protobuf.FinderContact r7 = r5.getContact()
            r8 = 0
            if (r7 == 0) goto Lc2
            java.lang.String r7 = r7.getNickname()
            if (r7 == 0) goto Lc2
            int r9 = r7.length()
            r10 = 0
            if (r9 <= 0) goto L4c
            r9 = 1
            goto L4d
        L4c:
            r9 = r10
        L4d:
            if (r9 == 0) goto L50
            goto L51
        L50:
            r7 = r8
        L51:
            if (r7 == 0) goto Lc2
            java.lang.Object r9 = r2.getTag()
            com.tencent.mm.protocal.protobuf.FinderContact r5 = r5.getContact()
            if (r5 == 0) goto L61
            java.lang.String r8 = r5.getUsername()
        L61:
            boolean r5 = kotlin.jvm.internal.o.b(r9, r8)
            if (r5 != 0) goto Lbe
            android.text.SpannableString r5 = new android.text.SpannableString
            java.lang.Class<x90.x> r8 = x90.x.class
            bv4.m r8 = bv4.n0.c(r8)
            x90.x r8 = (x90.x) r8
            w90.e r8 = (w90.e) r8
            r8.getClass()
            androidx.appcompat.app.AppCompatActivity r8 = r12.f142227f
            android.text.SpannableString r9 = com.tencent.mm.pluginsdk.ui.span.a0.i(r8, r7)
            r5.<init>(r9)
            android.text.style.ForegroundColorSpan r9 = new android.text.style.ForegroundColorSpan
            java.lang.String r11 = "#FF7D90A9"
            int r11 = android.graphics.Color.parseColor(r11)
            r9.<init>(r11)
            int r7 = r7.length()
            r11 = 33
            r5.setSpan(r9, r10, r7, r11)
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            r7.<init>()
            r9 = 2131772309(0x7f104395, float:1.9175974E38)
            java.lang.String r9 = r8.getString(r9)
            r7.append(r9)
            r7.append(r5)
            r5 = 2131772308(0x7f104394, float:1.9175972E38)
            java.lang.String r5 = r8.getString(r5)
            r7.append(r5)
            r2.setText(r7)
            r2.setVisibility(r10)
            com.tencent.mm.plugin.mv.ui.uic.a1 r5 = new com.tencent.mm.plugin.mv.ui.uic.a1
            r5.<init>(r4, r0)
            r2.setOnClickListener(r5)
            goto Lc3
        Lbe:
            r2.setVisibility(r6)
            goto Lc3
        Lc2:
            r3 = r8
        Lc3:
            if (r3 != 0) goto L13
            r2.setVisibility(r6)
            goto L13
        Lca:
            r2.setVisibility(r6)
            goto L13
        Lcf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.b1.invoke():java.lang.Object");
    }
}
