package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.vg2;

/* loaded from: classes2.dex */
public final class s implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f116484a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f116485b;

    public s(w wVar, long j16) {
        this.f116484a = wVar;
        this.f116485b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        w wVar = this.f116484a;
        if (i16 == 0 && fVar.f66521b == 0) {
            b0 b0Var = wVar.f117587f;
            if (b0Var != null) {
                LinkedList list = ((vg2) fVar.f66523d).getList(1);
                StringBuilder sb6 = new StringBuilder("[onLoadSearch] list size=");
                sb6.append(list != null ? Integer.valueOf(list.size()) : null);
                sb6.append(" queryTime=");
                long j16 = this.f116485b;
                sb6.append(j16);
                sb6.append(", lastQueryTime=");
                sb6.append(b0Var.f116403s);
                m2.j("Finder.FinderProfilePoiListView", sb6.toString(), null);
                if (j16 > b0Var.f116403s) {
                    b0Var.f116403s = j16;
                    if (list != null) {
                        LinkedList linkedList = b0Var.f116396i;
                        boolean zIsEmpty = linkedList.isEmpty();
                        LinkedList linkedList2 = b0Var.f116395h;
                        if (zIsEmpty) {
                            linkedList.addAll(linkedList2);
                        }
                        linkedList2.clear();
                        linkedList2.addAll(list);
                        b0Var.c(linkedList2.size());
                        z zVar = b0Var.f116397m;
                        if (zVar == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        zVar.notifyDataSetChanged();
                    }
                }
            }
            m2.j("Finder.UserPoiHandler", "[requestPoiSearch] poi_list size=" + ((vg2) fVar.f66523d).getList(1).size(), null);
        } else {
            m2.j("Finder.UserPoiHandler", "[requestPoiSearch] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " errMsg=" + fVar.f66522c, null);
        }
        if (wVar.f117590i != 0) {
            wVar.f(true);
        }
        return oh5.f0.f319900a;
    }
}
