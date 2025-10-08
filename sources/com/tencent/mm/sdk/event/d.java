package com.tencent.mm.sdk.event;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import v55.h1;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: d */
    public static final d f181880d = new d();

    /* renamed from: a */
    public final g f181881a = new g();

    /* renamed from: b */
    public final HashMap f181882b = new HashMap();

    /* renamed from: c */
    public final HashMap f181883c = new HashMap();

    public z55.b a(IListener iListener) {
        z55.b bVar;
        synchronized (this) {
            nh5.a.d("EventPoolImpl.add", iListener);
            iListener.__getEventID();
            i iVar = (i) this.f181883c.get(Integer.valueOf(iListener.__getEventID()));
            if (iVar == null) {
                HashMap map = this.f181883c;
                Integer numValueOf = Integer.valueOf(iListener.__getEventID());
                i iVar2 = new i(this);
                map.put(numValueOf, iVar2);
                iVar = iVar2;
            }
            bVar = new z55.b(iListener, iVar);
            synchronized (iVar) {
                iVar.f442006d.add(bVar);
            }
        }
        return bVar;
    }

    public synchronized boolean b(IListener iListener) {
        int size;
        boolean zContains;
        nh5.a.d("EventPoolImpl.hadListened", iListener);
        List list = (List) this.f181882b.get(Integer.valueOf(iListener.__getEventID()));
        if (list != null && !list.isEmpty() && list.contains(iListener)) {
            return true;
        }
        i iVar = (i) this.f181883c.get(Integer.valueOf(iListener.__getEventID()));
        if (iVar != null) {
            synchronized (iVar) {
                size = iVar.f442006d.size();
            }
            if (size > 0) {
                synchronized (iVar) {
                    zContains = iVar.f442006d.contains(new z55.b(iListener, iVar));
                }
                if (zContains) {
                    return true;
                }
            }
        }
        return false;
    }

    public synchronized boolean c(Class cls) {
        int size;
        nh5.a.d("EventPoolImpl.hasListener", cls);
        List list = (List) this.f181882b.get(Integer.valueOf(cls.getName().hashCode()));
        if (list != null && list.size() > 0) {
            return true;
        }
        i iVar = (i) this.f181883c.get(Integer.valueOf(cls.getName().hashCode()));
        if (iVar != null) {
            synchronized (iVar) {
                size = iVar.f442006d.size();
            }
            if (size > 0) {
                return true;
            }
        }
        Iterator it = ((zq.e) ((zq.c) zq.g.f(n.class)).all()).iterator();
        while (it.hasNext()) {
            if (((zq.q) it.next()).hasKey(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean d(IEvent iEvent, boolean z16) {
        i iVar;
        int i16;
        boolean z17;
        Runnable runnable;
        LinkedList linkedList;
        nh5.a.d("EventPoolImpl.publish", iEvent);
        iEvent.a();
        Class<?> cls = iEvent.getClass();
        ArrayList arrayList = new ArrayList(32);
        Context context = a3.f181960a;
        Iterator it = ((zq.e) ((zq.c) zq.g.f(n.class)).all()).iterator();
        while (true) {
            zq.f fVar = (zq.f) it;
            if (!fVar.hasNext()) {
                break;
            }
            zq.q qVar = (zq.q) fVar.next();
            if (zq.g.e(context, qVar) && qVar.hasKey(cls)) {
                arrayList.add((n) qVar.get());
            }
        }
        if (z16) {
            m2.j("MicroMsg.EventCenter", "publishing " + iEvent + " to " + arrayList.size() + "listeners:", null);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                m2.j("MicroMsg.EventCenter", " - " + ((n) it5.next()), null);
            }
        }
        boolean z18 = !arrayList.isEmpty();
        synchronized (this) {
            int iA = iEvent.a();
            List list = (List) this.f181882b.get(Integer.valueOf(iA));
            if (list != null) {
                new ArrayList(list);
                z18 = true;
            }
            iVar = (i) this.f181883c.get(Integer.valueOf(iA));
            if (iVar != null) {
                z18 = true;
            }
            i16 = 0;
            if (!z18) {
                m2.s("MicroMsg.EventCenter", "No listener for this event %s(%d), Stack: %s.", iEvent, Integer.valueOf(iA), "");
            }
        }
        if (arrayList.isEmpty()) {
            z17 = false;
        } else {
            Collections.sort(arrayList, new e(this));
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                n nVar = (n) it6.next();
                h1.a(a3.f181960a, nVar.getClass().getName());
                if (nVar.callback(iEvent) && iEvent.f181875e) {
                    m2.s("MicroMsg.EventCenter", "event '%s' was consumed by listener '%s' so it will not be passed to other listeners.", iEvent, arrayList);
                    z17 = true;
                    break;
                }
            }
            z17 = false;
        }
        if (iVar != null) {
            h65.b bVarC = h65.j.c(iEvent, Boolean.valueOf(z17));
            synchronized (iVar) {
                linkedList = new LinkedList(iVar.f442006d);
            }
            IEvent iEvent2 = (IEvent) bVarC.a(0);
            if (iEvent2 == null) {
                m2.e("MicroMsg.EventCenter", "event is null! fatal!", null);
            } else {
                if (!((Boolean) bVarC.a(1)).booleanValue()) {
                    if (iEvent2.f181875e) {
                        Collections.sort(linkedList, new h(iVar));
                    }
                    int size = linkedList.size();
                    z55.b[] bVarArr = new z55.b[size];
                    linkedList.toArray(bVarArr);
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        z55.b bVar = bVarArr[i16];
                        IListener iListener = (IListener) bVar.f442009e;
                        h1.a(a3.f181960a, iListener.getClass().getName());
                        if (iListener.callback(iEvent2) && iEvent2.f181875e) {
                            m2.s("MicroMsg.EventCenter", "event '%s' was consumed by listener '%s' so it will not be passed to other listeners.", iEvent2, bVar.f442009e);
                            break;
                        }
                        i16++;
                    }
                }
                Runnable runnable2 = iEvent2.f181874d;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        } else if (!arrayList.isEmpty() && (runnable = iEvent.f181874d) != null) {
            runnable.run();
        }
        return z18;
    }
}
