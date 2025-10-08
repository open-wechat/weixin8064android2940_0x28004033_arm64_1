package com.tencent.mm.plugin.finder.assist;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final v8 f97136d = new v8();

    public v8() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        Iterator it = y8.f97210b.iterator();
        while (it.hasNext()) {
            x8 x8Var = (x8) it.next();
            if (map.containsKey(x8Var.f97187b)) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            map.put(x8Var.f97187b, Integer.valueOf(x8Var.f97186a));
        }
        return map;
    }
}
