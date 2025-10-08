package com.tencent.mm.plugin.appbrand.report;

import java.util.LinkedList;

/* loaded from: classes5.dex */
public final class d0 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82747a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedList f82748b;

    public d0(String str, LinkedList linkedList) {
        this.f82747a = str;
        this.f82748b = linkedList;
    }

    @Override // e65.f
    public void a(Object obj) {
        StringBuilder sb6 = new StringBuilder("reportNow, reason=");
        sb6.append(this.f82747a);
        sb6.append(", reportList.size=");
        LinkedList linkedList = this.f82748b;
        sb6.append(linkedList.size());
        sb6.append(", cgi back ok");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandIDKeyBatchReportNew", sb6.toString(), null);
        linkedList.clear();
    }
}
