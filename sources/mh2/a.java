package mh2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh2.e;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f304974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f304975e;

    public a(al2 al2Var, LinkedList linkedList) {
        this.f304974d = al2Var;
        this.f304975e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = d.f304978a;
        if (!dVar.b()) {
            m2.s("NearbyPreloadManager", "startPreloadNearbyLiveTabPages return for enableNearbyLivePagesPreload:" + dVar.b(), null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("startPreloadNearbyLiveTabPages tabList:");
        LinkedList<i52> linkedList = this.f304975e;
        sb6.append(linkedList.size());
        m2.j("NearbyPreloadManager", sb6.toString(), null);
        for (i52 i52Var : linkedList) {
            HashMap map = d.f304980c;
            if (map.containsKey(Integer.valueOf(i52Var.getInteger(0)))) {
                m2.s("NearbyPreloadManager", "startPreloadNearbyLiveTabPages return for map contains tab:[" + i52Var.getInteger(0) + ", " + i52Var.getString(1) + ']', null);
            } else {
                Iterator it = d.f304982e.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (((i52) it.next()).getInteger(0) == i52Var.getInteger(0)) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1) {
                    m2.s("NearbyPreloadManager", "startPreloadNearbyLiveTabPages return for tab page rendered tab:[" + i52Var.getInteger(0) + ", " + i52Var.getString(1) + ']', null);
                } else if (i52Var.getBoolean(2)) {
                    d dVar2 = d.f304978a;
                    int integer = i52Var.getInteger(0);
                    int iA = dVar2.a(integer);
                    e eVarD = dVar2.d(iA, integer, 12);
                    al2 contextObj = this.f304974d;
                    o.g(contextObj, "contextObj");
                    eVarD.k();
                    eVarD.f319604r = contextObj;
                    eVarD.h();
                    map.put(Integer.valueOf(integer), eVarD);
                    m2.j("NearbyPreloadManager", "startAndPutTargetNearbyLiveSquareTabPagePreload PagePreloadMap commentScene " + iA + " TabId: " + integer + " memoryType: " + (integer + 1005000 + dVar2.a(integer)), null);
                } else {
                    m2.s("NearbyPreloadManager", "startPreloadNearbyLiveTabPages return for tab disable preload:[" + i52Var.getInteger(0) + ", " + i52Var.getString(1) + ']', null);
                }
            }
        }
    }
}
