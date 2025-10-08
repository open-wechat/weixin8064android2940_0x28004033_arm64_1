package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class i4 {
    public i4(kotlin.jvm.internal.i iVar) {
    }

    public final void a(ug2.h0 item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        q04 q04Var = item.getFeedObject().isLiveFeed() ? (q04) ph5.n0.V(item.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        String strConcat = item.f381533q;
        String strConcat2 = strConcat == null ? "" : strConcat;
        if (x8.K0(strConcat2)) {
            if (strConcat == null) {
                String string = q04Var.getString(16);
                if (string == null) {
                    string = "";
                }
                String string2 = q04Var.getString(20);
                if (string2 == null) {
                    string2 = "";
                }
                strConcat = string.concat(string2);
            }
            strConcat2 = strConcat;
        }
        if (x8.K0(strConcat2)) {
            String string3 = q04Var.getString(1);
            if (string3 == null) {
                string3 = "";
            }
            String string4 = q04Var.getString(19);
            strConcat2 = string3.concat(string4 != null ? string4 : "");
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().b(new oe2.z3(strConcat2, f40.f119621e), z16 ? p1Var.h(oe2.o1.f319041w) : p1Var.h(oe2.o1.f319025d)).a();
    }
}
