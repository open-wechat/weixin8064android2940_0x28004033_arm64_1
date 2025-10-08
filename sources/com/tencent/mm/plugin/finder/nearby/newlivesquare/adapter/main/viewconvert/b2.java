package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class b2 {
    public b2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(vg2.b item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        String strConcat = item.f381533q;
        String string = strConcat == null ? "" : strConcat;
        q04 q04Var = item.getFeedObject().isLiveFeed() ? (q04) ph5.n0.V(item.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        if (string.length() == 0) {
            string = md2.j4.f304079a.y(q04Var, 1);
            if (!(string.length() > 0)) {
                if (strConcat == null) {
                    String string2 = q04Var.getString(16);
                    boolean z17 = x8.f182599a;
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string3 = q04Var.getString(20);
                    if (string3 == null) {
                        string3 = "";
                    }
                    strConcat = string2.concat(string3);
                }
                string = strConcat;
            }
        }
        if (x8.K0(string)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            sb6.append(string4 != null ? string4 : "");
            string = sb6.toString();
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().b(new oe2.z3(string, f40.f119621e), z16 ? p1Var.h(oe2.o1.f319041w) : p1Var.h(oe2.o1.f319025d)).a();
    }
}
