package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import com.tencent.mm.R;
import pp2.xa;
import tw4.u7;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class s4 implements xa {
    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (ret.getInteger(1) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MenuItemCreateListener", "comment black list succ", null);
            u7.makeText(context, context.getResources().getString(R.string.e7g), 0).show();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MenuItemCreateListener", "comment black list failed:" + ret.getInteger(1), null);
            u7.makeText(context, context.getResources().getString(R.string.e7h), 0).show();
        }
    }
}
