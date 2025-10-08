package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.yq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f118603d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f118604e;

    /* renamed from: f */
    public final /* synthetic */ boolean f118605f;

    /* renamed from: g */
    public final /* synthetic */ int f118606g;

    /* renamed from: h */
    public final /* synthetic */ m2 f118607h;

    /* renamed from: i */
    public final /* synthetic */ int f118608i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(int i16, LinkedList linkedList, boolean z16, int i17, m2 m2Var, int i18) {
        super(1);
        this.f118603d = i16;
        this.f118604e = linkedList;
        this.f118605f = z16;
        this.f118606g = i17;
        this.f118607h = m2Var;
        this.f118608i = i18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zq0 it = (zq0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = it.getBoolean(4);
        int i16 = this.f118603d;
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("recordPreloadFeed error can_pre_download commentScene:");
            sb6.append(i16);
            sb6.append(' ');
            LinkedList<yq0> linkedList = this.f118604e;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (yq0 yq0Var : linkedList) {
                arrayList.add("objectId:" + ah0.v.t(yq0Var.getLong(0)) + " exportId:" + yq0Var.getString(1));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedDetailService", sb6.toString(), null);
        } else if (this.f118605f) {
            m2 m2Var = this.f118607h;
            int i17 = this.f118606g;
            if (i17 != 0) {
                m2Var.f118697f.put(Integer.valueOf(i17), Integer.valueOf(it.getInteger(2)));
            }
            LinkedList list = it.getList(1);
            StringBuilder sb7 = new StringBuilder("recordPreloadFeed commentScene:");
            sb7.append(i16);
            sb7.append(" get ");
            kotlin.jvm.internal.o.d(list);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList2.add(j42.i0.l((FinderObject) it5.next()));
            }
            sb7.append(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", sb7.toString(), null);
            m2Var.f118696e.a(i16, list, this.f118608i);
        }
        return oh5.f0.f319900a;
    }
}
