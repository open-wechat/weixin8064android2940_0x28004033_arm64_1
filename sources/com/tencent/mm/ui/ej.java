package com.tencent.mm.ui;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class ej extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f195447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f195448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(int i16, int i17, String str) {
        super(0);
        this.f195446d = i16;
        this.f195447e = i17;
        this.f195448f = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        map.put("exist_group_list_num", String.valueOf(this.f195446d));
        map.put("select_num", String.valueOf(this.f195447e));
        String str = this.f195448f;
        if (str == null) {
            str = "";
        }
        map.put("create_group_sessionid", str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("the_same_add_new_group", null, map, 35568);
        return oh5.f0.f319900a;
    }
}
