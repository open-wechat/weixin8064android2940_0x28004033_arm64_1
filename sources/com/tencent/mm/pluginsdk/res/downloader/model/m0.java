package com.tencent.mm.pluginsdk.res.downloader.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f179390a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile List f179391b;

    static {
        HashMap map = new HashMap(1);
        f179390a = map;
        map.put(161516564, new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.n());
        f179391b = null;
    }

    public static Collection a() {
        if (f179391b != null) {
            return f179391b;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = f179390a.keySet().iterator();
        while (it.hasNext()) {
            o oVar = (o) f179390a.get(Integer.valueOf(((Integer) it.next()).intValue()));
            if (oVar != null) {
                linkedList.add(oVar);
            }
        }
        f179391b = linkedList;
        return linkedList;
    }
}
