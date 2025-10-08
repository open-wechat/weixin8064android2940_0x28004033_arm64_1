package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a7 f72245d;

    /* renamed from: e */
    public final /* synthetic */ String f72246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(a7 a7Var, String str) {
        super(0);
        this.f72245d = a7Var;
        this.f72246e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.tencent.mm.plugin.appbrand.appusage.i6] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.tencent.mm.plugin.appbrand.appusage.i6[]] */
    @Override // di5.a
    public Object invoke() {
        ?? r112;
        i6 i6Var;
        a7 a7Var = this.f72245d;
        String msgContent = this.f72246e;
        kotlin.jvm.internal.o.f(msgContent, "$msgContent");
        a7Var.getClass();
        if (rg0.j1.a()) {
            Map mapC = da.c(msgContent, "sysmsg", null);
            if (!(mapC == null || mapC.isEmpty())) {
                int iO = x8.O((String) mapC.get(".sysmsg.UpdateWxaUsageListNotify.Type"), 0);
                ?? sb6 = new StringBuilder("type:");
                i6.f72059e.getClass();
                ?? Values = i6.values();
                int length = Values.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        r112 = 0;
                        break;
                    }
                    r112 = Values[i16];
                    if (r112.f72061d == iO) {
                        break;
                    }
                    i16++;
                }
                if (r112 == 0) {
                    r112 = "NULL";
                }
                sb6.append(r112);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", sb6.toString(), null);
                if ((a7Var.f71980e || a7Var.f71982g.get()) && (iO == 1 || iO == 2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", "app is in background status or force pending fetching,pending execute history and star fetching", null);
                    a7Var.f71981f = true;
                    if (a7Var.f71982g.get()) {
                        ah0.v.T(1500L, new y6(a7Var));
                    }
                } else {
                    i6[] i6VarArrValues = i6.values();
                    int length2 = i6VarArrValues.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            i6Var = null;
                            break;
                        }
                        i6Var = i6VarArrValues[i17];
                        if (i6Var.f72061d == iO) {
                            break;
                        }
                        i17++;
                    }
                    int i18 = i6Var == null ? -1 : w6.f72216a[i6Var.ordinal()];
                    if (i18 == 1 || i18 == 2) {
                        a7Var.b();
                    } else if (i18 == 3) {
                        Iterator it = ((ArrayList) a7Var.f(mapC, ".sysmsg.UpdateWxaUsageListNotify")).iterator();
                        while (it.hasNext()) {
                            v6 v6Var = (v6) it.next();
                            n6.a(v6Var.f72195a, v6Var.f72196b, v6Var.f72197c, null);
                        }
                    } else if (i18 == 4) {
                        Iterator it5 = ((ArrayList) a7Var.f(mapC, ".sysmsg.UpdateWxaUsageListNotify")).iterator();
                        while (it5.hasNext()) {
                            v6 v6Var2 = (v6) it5.next();
                            n6.a(v6Var2.f72195a, v6Var2.f72196b, v6Var2.f72197c, null);
                            h9.Ka().O0(v6Var2.f72195a, v6Var2.f72197c, false);
                        }
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaStarAndHistoryPushingReceiver", "parseThenProcess, account not ready", null);
        }
        return oh5.f0.f319900a;
    }
}
