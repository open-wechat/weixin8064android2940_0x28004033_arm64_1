package com.tencent.mm.plugin.appbrand.ui;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class n7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandStorageUsageUI f84651a;

    public n7(AppBrandStorageUsageUI appBrandStorageUsageUI) {
        this.f84651a = appBrandStorageUsageUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List list = (List) obj;
        AppBrandStorageUsageUI appBrandStorageUsageUI = this.f84651a;
        if (appBrandStorageUsageUI.isFinishing() || appBrandStorageUsageUI.isDestroyed()) {
            e65.u.b().c(new Object[0]);
        }
        List list2 = appBrandStorageUsageUI.g;
        ((ArrayList) list2).clear();
        kotlin.jvm.internal.o.d(list);
        ((ArrayList) list2).addAll(list);
        qd qdVar = appBrandStorageUsageUI.f;
        if (qdVar == null) {
            return null;
        }
        qdVar.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
