package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class ac extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ac f119348d = new ac();

    public ac() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int size;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        StringBuilder sb6 = new StringBuilder("\u5f53\u524dfuncMsg\u7684callback\u6570\u91cf:");
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        synchronized (s1VarD.f66674i) {
            size = ((Set) ((HashMap) s1VarD.f66674i).get(825)).size();
        }
        sb6.append(size);
        tw4.u7.makeText(context, sb6.toString(), 1).show();
        return oh5.f0.f319900a;
    }
}
