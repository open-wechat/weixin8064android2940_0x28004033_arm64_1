package com.tencent.mm.ui;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class gj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f195549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f195550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f195551f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vi f195552g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj(String str, List list, List list2, vi viVar) {
        super(0);
        this.f195549d = str;
        this.f195550e = list;
        this.f195551f = list2;
        this.f195552g = viVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        map.put("create_group_sessionid", this.f195549d);
        map.put("exist_group_list_num", String.valueOf(this.f195550e.size()));
        List list = this.f195551f;
        map.put("select_num", String.valueOf(list.size()));
        map.put("appear_type", "4");
        vi viVar = this.f195552g;
        map.put("group_index", String.valueOf(viVar.f197776e));
        map.put("group_member_num", String.valueOf(list.size()));
        map.put("chat_username", viVar.f197775d);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, map, 35568);
        return oh5.f0.f319900a;
    }
}
