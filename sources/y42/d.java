package y42;

import android.view.View;

/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f429521d;

    /* renamed from: e */
    public final /* synthetic */ View f429522e;

    /* renamed from: f */
    public final /* synthetic */ t0 f429523f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f429524g;

    /* renamed from: h */
    public final /* synthetic */ String f429525h;

    public d(e eVar, View view, t0 t0Var, c75.s0 s0Var, String str) {
        this.f429521d = eVar;
        this.f429522e = view;
        this.f429523f = t0Var;
        this.f429524g = s0Var;
        this.f429525h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r24 = this;
            r0 = r24
            y42.e r1 = r0.f429521d
            android.view.View r2 = r0.f429522e
            y42.t0 r3 = r0.f429523f
            r1.B(r2, r3)
            c75.s0 r1 = r0.f429524g
            android.content.Context r2 = r1.f20431e
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            boolean r5 = r2 instanceof com.tencent.mm.ui.MMFragmentActivity
            if (r5 == 0) goto L29
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            d05.z r5 = d05.z.f207384a
            d05.v r2 = r5.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r5 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r2 = r2.a(r5)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r2
            goto L2a
        L29:
            r2 = 0
        L2a:
            if (r2 == 0) goto L30
            java.lang.String r2 = r2.f126832o
            if (r2 != 0) goto L32
        L30:
            java.lang.String r2 = ""
        L32:
            r6 = r2
            android.content.Context r1 = r1.f20431e
            kotlin.jvm.internal.o.f(r1, r4)
            d05.z r2 = d05.z.f207384a
            boolean r4 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            if (r4 == 0) goto La7
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            d05.v r1 = r2.a(r1)
            java.lang.Class<t42.j7> r2 = t42.j7.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            t42.j7 r1 = (t42.j7) r1
            long r1 = r1.f361025y
            java.lang.String r4 = "comment"
            java.lang.String r5 = r0.f429525h
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L5c
            r4 = 2
        L59:
            r20 = r4
            goto L72
        L5c:
            java.lang.String r4 = "TWO_FLOW"
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L66
            r4 = 4
            goto L59
        L66:
            java.lang.String r4 = "single_comment"
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L70
            r4 = 5
            goto L59
        L70:
            r20 = 1
        L72:
            boolean r4 = r3.f429712l
            if (r4 != 0) goto La6
            java.lang.Class<fk2.f3> r4 = fk2.f3.class
            bv4.m r4 = bv4.n0.c(r4)
            java.lang.String r5 = "getService(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r5 = r4
            fk2.f3 r5 = (fk2.f3) r5
            r7 = 0
            r8 = 0
            lf0.g r9 = r3.f429664f
            int r10 = r3.f429713m
            int r11 = r3.f429714n
            r12 = 0
            r13 = 0
            java.lang.String r4 = r3.f429668j
            long r14 = r3.f429667i
            r21 = 0
            r22 = 8640(0x21c0, float:1.2107E-41)
            r23 = 0
            r17 = r14
            r14 = 0
            r15 = r4
            r16 = r17
            r18 = r1
            fk2.f3.Yf(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r20, r21, r22, r23)
            r1 = 1
            r3.f429712l = r1
        La6:
            return
        La7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Check failed."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.d.run():void");
    }
}
