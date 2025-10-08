package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class l4 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f79351a;

    public l4(h3 h3Var) {
        this.f79351a = h3Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        this.f79351a.f73823h = null;
        this.f79351a.g("service countDown by pipeline interrupted:%s", obj);
        this.f79351a.k();
    }
}
