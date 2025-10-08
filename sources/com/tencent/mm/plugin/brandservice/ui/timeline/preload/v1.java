package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import wq4.l96;

/* loaded from: classes6.dex */
public abstract class v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f89085a = oh5.h.a(u1.f89073d);

    public static final String a(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        int i16 = l96Var.f403872d;
        String Uid = l96Var.f403880o;
        kotlin.jvm.internal.o.f(Uid, "Uid");
        String strB = t1.b(i16, Uid, "");
        if (h(strB)) {
            return strB;
        }
        int i17 = l96Var.f403872d;
        String Uid2 = l96Var.f403880o;
        kotlin.jvm.internal.o.f(Uid2, "Uid");
        return t1.a(i17, Uid2);
    }

    public static final String b(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        int i16 = l96Var.f403872d;
        String Uid = l96Var.f403880o;
        kotlin.jvm.internal.o.f(Uid, "Uid");
        String strB = t1.b(i16, Uid, "index.html");
        if (h(strB)) {
            return strB;
        }
        int i17 = l96Var.f403872d;
        String Uid2 = l96Var.f403880o;
        kotlin.jvm.internal.o.f(Uid2, "Uid");
        return t1.a(i17, Uid2);
    }

    public static final String c(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        return "_tmpl_info_latest_verified_-" + l96Var.f403872d + '-' + l96Var.f403882q;
    }

    public static final String d(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        return "_tmpl_info_latest_verified_time_-" + l96Var.f403872d + '-' + l96Var.f403882q;
    }

    public static final String e(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        return "_tmpl_info_-" + l96Var.f403872d + '-' + l96Var.f403880o;
    }

    public static final String f(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        return "_tmpl_info_version_list_-" + l96Var.f403872d + '-' + l96Var.f403882q;
    }

    public static final r4 g() {
        r4 r4VarH = r4.H("_webview_tmpl_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public static final boolean h(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return l(str).m();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean i(java.lang.String r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r2, r0)
            com.tencent.mm.vfs.r6 r2 = l(r2)
            boolean r0 = r2.w()
            if (r0 == 0) goto L2d
            boolean r0 = r2.m()
            r1 = 0
            if (r0 == 0) goto L31
            com.tencent.mm.vfs.r6[] r2 = r2.E()
            r0 = 1
            if (r2 == 0) goto L28
            int r2 = r2.length
            if (r2 != 0) goto L22
            r2 = r0
            goto L23
        L22:
            r2 = r1
        L23:
            if (r2 == 0) goto L26
            goto L28
        L26:
            r2 = r1
            goto L29
        L28:
            r2 = r0
        L29:
            if (r2 != 0) goto L31
            r1 = r0
            goto L31
        L2d:
            boolean r1 = r2.m()
        L31:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1.i(java.lang.String):boolean");
    }

    public static final boolean j(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        return l96Var.f403873e != 0;
    }

    public static final boolean k(l96 l96Var) {
        kotlin.jvm.internal.o.g(l96Var, "<this>");
        String strB = b(l96Var);
        int i16 = l96Var.f403872d;
        String Uid = l96Var.f403880o;
        kotlin.jvm.internal.o.f(Uid, "Uid");
        return kotlin.jvm.internal.o.b(strB, t1.b(i16, Uid, "index.html"));
    }

    public static final r6 l(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return new r6(z7.a(str));
    }
}
