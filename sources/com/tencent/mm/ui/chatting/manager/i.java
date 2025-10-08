package com.tencent.mm.ui.chatting.manager;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class i {

    /* renamed from: a */
    public final HashMap f189737a = new HashMap();

    /* renamed from: b */
    public final nx4.c f189738b;

    public i(nx4.c cVar) {
        this.f189738b = cVar;
    }

    public ym.e a(Class cls) {
        if (cls.isInterface()) {
            HashMap map = this.f189737a;
            if (map.containsKey(cls)) {
                return (ym.e) map.get(cls);
            }
            return null;
        }
        throw new RuntimeException("[get] " + cls + " is not a interface!");
    }
}
