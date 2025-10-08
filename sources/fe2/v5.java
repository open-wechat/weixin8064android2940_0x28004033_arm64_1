package fe2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public abstract class v5 {
    public static final void a(l5 l5Var, String source, ViewGroup root, ViewGroup shoppingListRoot) {
        kotlin.jvm.internal.o.g(l5Var, "<this>");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(shoppingListRoot, "shoppingListRoot");
        td2.c cVar = l5Var.f389183c;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, source + " attachShoppingListPlugin shoppingListPlugin:" + l5Var.I + '!', null);
            ah0.v.V(new s5(l5Var, root, shoppingListRoot, cVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(fe2.l5 r13, android.app.Activity r14, android.view.ViewGroup r15) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r14, r0)
            td2.c r0 = r13.f389183c
            if (r0 == 0) goto L66
            com.tencent.mm.plugin.finder.live.plugin.a80 r0 = r13.I
            if (r0 != 0) goto L66
            m15.e r0 = r13.K
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L23
            m15.b r0 = r0.f301999c
            kotlin.jvm.internal.o.d(r0)
            boolean r0 = r0.f301994e
            if (r0 != r1) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L66
            m15.e r0 = r13.K
            if (r0 == 0) goto L34
            java.util.concurrent.Future r0 = r0.f302000d
            kotlin.jvm.internal.o.d(r0)
            r75.d1 r0 = (r75.d1) r0
            r0.cancel(r1)
        L34:
            if (r15 != 0) goto L4f
            np2.b r3 = np2.b.f313277b
            java.lang.String r4 = "liveInitContentViewError"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r12 = 0
            ah0.z.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r13 = r13.f228160f
            java.lang.String r14 = "syncInflateShoppingPlugin root is empty!"
            r15 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r13, r14, r15)
            goto L66
        L4f:
            android.view.LayoutInflater r14 = r14.getLayoutInflater()
            r0 = 2131495959(0x7f0c0c17, float:1.861547E38)
            android.view.View r14 = r14.inflate(r0, r15, r2)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.o.e(r14, r0)
            android.view.ViewGroup r14 = (android.view.ViewGroup) r14
            java.lang.String r0 = "syncInflateShoppingPlugin"
            a(r13, r0, r15, r14)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.v5.b(fe2.l5, android.app.Activity, android.view.ViewGroup):void");
    }
}
