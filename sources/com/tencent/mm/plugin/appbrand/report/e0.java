package com.tencent.mm.plugin.appbrand.report;

import java.util.LinkedList;

/* loaded from: classes5.dex */
public final class e0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedList f82757b;

    public e0(String str, LinkedList linkedList) {
        this.f82756a = str;
        this.f82757b = linkedList;
    }

    @Override // e65.e
    public final void a(Object obj) {
        StringBuilder sb6 = new StringBuilder("reportNow, reason=");
        sb6.append(this.f82756a);
        sb6.append(", reportList.size=");
        sb6.append(this.f82757b.size());
        sb6.append(", cgi error ");
        sb6.append(obj != null ? obj.toString() : null);
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.AppBrandIDKeyBatchReportNew", sb6.toString(), null);
        LinkedList linkedList = g0.f82774c;
        LinkedList linkedList2 = this.f82757b;
        synchronized (linkedList) {
            linkedList.addAll(linkedList2);
        }
        this.f82757b.clear();
    }
}
