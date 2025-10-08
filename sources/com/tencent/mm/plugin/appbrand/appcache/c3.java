package com.tencent.mm.plugin.appbrand.appcache;

import java.util.List;

/* loaded from: classes5.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f71096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(List list) {
        super(1);
        this.f71096d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a3 it = (a3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f71096d.contains(it.f71050a));
    }
}
