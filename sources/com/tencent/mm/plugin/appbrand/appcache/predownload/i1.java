package com.tencent.mm.plugin.appbrand.appcache.predownload;

import java.util.List;

/* loaded from: classes4.dex */
public final class i1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public static final i1 f71455a = new i1();

    @Override // e65.f
    public void a(Object obj) {
        List list = (List) obj;
        if (list == null || list.isEmpty()) {
            return;
        }
        ah0.v.J(null, new h1(list));
    }
}
