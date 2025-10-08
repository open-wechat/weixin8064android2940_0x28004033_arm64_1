package com.tencent.mm.plugin.webview.ui.tools.media;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f175681a = new a();

    public final void a(int i16, int i17, int i18) {
        int i19 = 5;
        int i26 = 3;
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            if (i17 == 1) {
                i26 = 11;
            } else if (i17 == 2) {
                i26 = 23;
            } else if (i17 != 3) {
                i26 = i17 != 5 ? 7 : 19;
            }
            objArr[0] = Integer.valueOf(i26);
            objArr[1] = Integer.valueOf(i18);
            g0Var.c(18589, objArr);
            return;
        }
        int i27 = 4;
        if (i16 == 2) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[2];
            if (i17 == 1) {
                i27 = 12;
            } else if (i17 != 3) {
                i27 = 8;
            }
            objArr2[0] = Integer.valueOf(i27);
            objArr2[1] = Integer.valueOf(i18);
            g0Var2.c(18589, objArr2);
            return;
        }
        if (i16 == 4) {
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr3 = new Object[2];
            objArr3[0] = Integer.valueOf(i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 5 ? 18 : 20 : 17 : 24 : 22);
            objArr3[1] = Integer.valueOf(i18);
            g0Var3.c(18589, objArr3);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr4 = new Object[2];
        if (i17 == 1) {
            i19 = 13;
        } else if (i17 == 2) {
            i19 = 25;
        } else if (i17 != 3) {
            i19 = i17 != 5 ? 9 : 21;
        }
        objArr4[0] = Integer.valueOf(i19);
        objArr4[1] = Integer.valueOf(i18);
        g0Var4.c(18589, objArr4);
    }
}
