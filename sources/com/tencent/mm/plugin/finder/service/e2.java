package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.yq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class e2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ int f118590a;

    /* renamed from: b */
    public final /* synthetic */ LinkedList f118591b;

    /* renamed from: c */
    public final /* synthetic */ boolean f118592c;

    /* renamed from: d */
    public final /* synthetic */ int f118593d;

    /* renamed from: e */
    public final /* synthetic */ m2 f118594e;

    /* renamed from: f */
    public final /* synthetic */ int f118595f;

    public e2(int i16, LinkedList linkedList, boolean z16, int i17, m2 m2Var, int i18) {
        this.f118590a = i16;
        this.f118591b = linkedList;
        this.f118592c = z16;
        this.f118593d = i17;
        this.f118594e = m2Var;
        this.f118595f = i18;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar2.f66520a;
        LinkedList<yq0> linkedList = this.f118591b;
        int i17 = this.f118590a;
        if (i16 != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            StringBuilder sb6 = new StringBuilder("recordPreloadFeed error commentScene:");
            sb6.append(i17);
            sb6.append(' ');
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (yq0 yq0Var : linkedList) {
                arrayList.add("objectId:" + yq0Var.getLong(0) + " exportId:" + yq0Var.getString(1));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedDetailService", sb6.toString(), null);
        } else if (!((zq0) fVar).getBoolean(4)) {
            StringBuilder sb7 = new StringBuilder("recordPreloadFeed error can_pre_download commentScene:");
            sb7.append(i17);
            sb7.append(' ');
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (yq0 yq0Var2 : linkedList) {
                arrayList2.add("objectId:" + ah0.v.t(yq0Var2.getLong(0)) + " exportId:" + yq0Var2.getString(1));
            }
            sb7.append(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedDetailService", sb7.toString(), null);
        } else if (this.f118592c) {
            m2 m2Var = this.f118594e;
            int i18 = this.f118593d;
            if (i18 != 0) {
                m2Var.f118697f.put(Integer.valueOf(i18), Integer.valueOf(((zq0) fVar2.f66523d).getInteger(2)));
            }
            LinkedList list = ((zq0) fVar2.f66523d).getList(1);
            StringBuilder sb8 = new StringBuilder("recordPreloadFeed commentScene:");
            sb8.append(i17);
            sb8.append(" get ");
            kotlin.jvm.internal.o.d(list);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(j42.i0.l((FinderObject) it.next()));
            }
            sb8.append(arrayList3);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", sb8.toString(), null);
            m2Var.f118696e.a(i17, list, this.f118595f);
        }
        return oh5.f0.f319900a;
    }
}
