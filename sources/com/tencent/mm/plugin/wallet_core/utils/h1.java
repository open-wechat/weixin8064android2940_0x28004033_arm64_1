package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class h1 {

    /* renamed from: b */
    public static boolean f170869b;

    /* renamed from: a */
    public static final h1 f170868a = new h1();

    /* renamed from: c */
    public static final Set f170870c = new HashSet();

    /* JADX WARN: Removed duplicated region for block: B:171:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.plugin.wallet_core.utils.h1 r20, com.tencent.mm.storage.i8 r21, com.tencent.mm.plugin.wallet_core.utils.d1 r22) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.utils.h1.a(com.tencent.mm.plugin.wallet_core.utils.h1, com.tencent.mm.storage.i8, com.tencent.mm.plugin.wallet_core.utils.d1):void");
    }

    public final boolean b(i8 i8Var) {
        return (!(i8Var != null && i8Var.n2()) || x8.K0(i8Var.j()) || x8.K0(i8Var.V0())) ? false : true;
    }

    public final boolean c(i8 i8Var) {
        if (kotlin.jvm.internal.o.b("gh_3dfda90e39d6", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b("gh_b4af18eac3d5", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b("gh_f0a92aa7146c", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        if (kotlin.jvm.internal.o.b("gh_e087bb5b95e6", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        c1[] c1VarArr = c1.f170827d;
        if (kotlin.jvm.internal.o.b("gh_f77aa7ace25f", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        c1[] c1VarArr2 = c1.f170827d;
        if (kotlin.jvm.internal.o.b("gh_2ab5b6aa7926", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        c1[] c1VarArr3 = c1.f170827d;
        if (kotlin.jvm.internal.o.b("gh_63cd0e2fbb0a", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        c1[] c1VarArr4 = c1.f170827d;
        if (kotlin.jvm.internal.o.b("gh_943c579390b7", i8Var != null ? i8Var.V0() : null)) {
            return true;
        }
        c1[] c1VarArr5 = c1.f170827d;
        return kotlin.jvm.internal.o.b("gh_6efce7e1896f", i8Var != null ? i8Var.V0() : null);
    }

    public final void d(List list, d1 reportType) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(reportType, "reportType");
        boolean z16 = false;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                i8 i8Var = (i8) obj;
                h1 h1Var = f170868a;
                if (h1Var.c(i8Var) || h1Var.b(i8Var)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && (!arrayList.isEmpty())) {
            z16 = true;
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).h(new f1(arrayList, reportType), "WcPayMessageReporter-WxPluginMessage");
        }
    }
}
