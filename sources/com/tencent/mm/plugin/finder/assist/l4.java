package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.R;
import pp2.xa;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class l4 implements xa {
    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        String string;
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        if (integer == -4090) {
            string = ret.getString(2);
            if (string == null) {
                string = "";
            }
        } else if (integer != -4052) {
            if (integer != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "finder_feed_privacy_op__no_ok " + ret.getInteger(1), null);
                tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f47927f44, 0).show();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "finder_feed_privacy_op_ok " + ret.getInteger(1), null);
            }
            string = "";
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.exx);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        if (string.length() > 0) {
            tw4.u7.f(com.tencent.mm.sdk.platformtools.a3.f181960a, string, k4.f96835a);
        }
    }
}
