package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class a implements d1 {

    /* renamed from: a */
    public final Set f79048a = new LinkedHashSet();

    public final void b(String str) {
        LinkedList linkedList;
        synchronized (this.f79048a) {
            linkedList = new LinkedList(this.f79048a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.jsapi.audio.c cVar = (com.tencent.mm.plugin.appbrand.jsapi.audio.c) ((c1) it.next());
            cVar.getClass();
            m2.j("MicroMsg.AudioInstanceContext", "onRevoked url:%s", str);
            yt0.e eVar = cVar.f74710a;
            if (eVar != null) {
                v93.j jVar = (v93.j) eVar;
                synchronized (jVar.f380415a.U) {
                    ((HashSet) jVar.f380415a.f380403o).remove(str);
                }
            }
        }
    }
}
