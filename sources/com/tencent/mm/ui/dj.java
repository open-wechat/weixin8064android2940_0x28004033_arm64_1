package com.tencent.mm.ui;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class dj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f195411d;

    /* renamed from: e */
    public final /* synthetic */ List f195412e;

    /* renamed from: f */
    public final /* synthetic */ String f195413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(List list, List list2, String str) {
        super(0);
        this.f195411d = list;
        this.f195412e = list2;
        this.f195413f = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        map.put("appear_type", "4");
        map.put("exist_group_list_num", String.valueOf(this.f195411d.size()));
        map.put("select_num", String.valueOf(this.f195412e.size()));
        map.put("create_group_sessionid", this.f195413f);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", null, map, 35568);
        return oh5.f0.f319900a;
    }
}
