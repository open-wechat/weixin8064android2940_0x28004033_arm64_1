package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.List;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f71452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(List list) {
        super(0);
        this.f71452d = list;
    }

    @Override // di5.a
    public Object invoke() {
        i21.d dVar = (i21.d) h9.Ma(i21.d.class);
        if (dVar != null) {
            List updatedList = this.f71452d;
            kotlin.jvm.internal.o.f(updatedList, "$updatedList");
            dVar.x0(updatedList);
        }
        return oh5.f0.f319900a;
    }
}
