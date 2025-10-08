package com.tencent.mm.plugin.finder.service;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.yq0;

/* loaded from: classes2.dex */
public final class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f118632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f118633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f118634f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f118635g;

    public i2(m2 m2Var, int i16, int i17, int i18) {
        this.f118632d = m2Var;
        this.f118633e = i16;
        this.f118634f = i17;
        this.f118635g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = new LinkedList();
        m2 m2Var = this.f118632d;
        Iterator it = m2Var.f118700i.iterator();
        while (it.hasNext()) {
            Long l16 = (Long) it.next();
            yq0 yq0Var = new yq0();
            kotlin.jvm.internal.o.d(l16);
            yq0Var.set(0, Long.valueOf(l16.longValue()));
            linkedList.add(yq0Var);
        }
        m2Var.f118699h = null;
        m2Var.f118700i.clear();
        this.f118632d.fa(this.f118633e, this.f118634f, linkedList, this.f118635g, true);
    }
}
