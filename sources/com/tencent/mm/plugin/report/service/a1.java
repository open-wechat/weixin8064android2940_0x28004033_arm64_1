package com.tencent.mm.plugin.report.service;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import wq4.yf;

/* loaded from: classes6.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yf f148814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f148815e;

    public a1(yf yfVar, Map.Entry entry) {
        this.f148814d = yfVar;
        this.f148815e = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = this.f148814d.f415139d;
        if (linkedList != null) {
            linkedList.addAll((Collection) this.f148815e.getValue());
        }
        c1.f148820a.f();
    }
}
