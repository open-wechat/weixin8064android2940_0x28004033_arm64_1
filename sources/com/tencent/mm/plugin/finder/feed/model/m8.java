package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f102314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f102315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g32.s2 f102316f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(o8 o8Var, List list, g32.s2 s2Var) {
        super(0);
        this.f102314d = o8Var;
        this.f102315e = list;
        this.f102316f = s2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("ShowPreloadCacheDirectly: tabType=");
        sb6.append(this.f102314d.f102376e.f102173d);
        sb6.append(" pullType=0 valid=");
        sb6.append(this.f102315e.size());
        sb6.append(" raw=");
        g32.s2 s2Var = this.f102316f;
        sb6.append(s2Var.getList(1).size());
        sb6.append(' ');
        StringBuilder sb7 = new StringBuilder("invalidFeed=");
        LinkedList list = s2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kotlin.jvm.internal.o.d((FinderObject) obj);
            if (!j42.i0.x(r6)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(ah0.v.t(finderObject.getId()));
            sb8.append('#');
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            sb8.append(objectDesc != null ? Integer.valueOf(objectDesc.getMediaType()) : null);
            arrayList2.add(sb8.toString());
        }
        sb7.append(arrayList2);
        sb6.append(wk5.i0.t(sb7.toString(), ",", ";", false, 4, null));
        return sb6.toString();
    }
}
