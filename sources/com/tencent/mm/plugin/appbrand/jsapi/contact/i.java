package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.ui.widget.dialog.x0;

/* loaded from: classes8.dex */
public class i implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75838a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75839b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f75840c;

    public i(j jVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75840c = jVar;
        this.f75838a = lVar;
        this.f75839b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        this.f75838a.a(this.f75839b, this.f75840c.o("cancel"));
    }
}
