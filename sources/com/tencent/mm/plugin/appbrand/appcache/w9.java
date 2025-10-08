package com.tencent.mm.plugin.appbrand.appcache;

import java.util.List;

/* loaded from: classes8.dex */
public class w9 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f71629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f71630e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z9 f71631f;

    public w9(z9 z9Var, List list, List list2) {
        this.f71631f = z9Var;
        this.f71629d = list;
        this.f71630e = list2;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = 0;
        while (true) {
            List list = this.f71629d;
            if (i16 >= list.size()) {
                return Boolean.TRUE;
            }
            String str = (String) list.get(i16);
            z9 z9Var = this.f71631f;
            z9Var.h(str);
            z9Var.d((String) list.get(i16), ((Integer) this.f71630e.get(i16)).intValue());
            i16++;
        }
    }
}
