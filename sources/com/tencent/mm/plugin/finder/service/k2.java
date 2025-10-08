package com.tencent.mm.plugin.finder.service;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.yq0;

/* loaded from: classes2.dex */
public final class k2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f118658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f118659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f118660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f118661g;

    public k2(m2 m2Var, int i16, int i17, int i18) {
        this.f118658d = m2Var;
        this.f118659e = i16;
        this.f118660f = i17;
        this.f118661g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = new LinkedList();
        m2 m2Var = this.f118658d;
        Iterator it = m2Var.f118702n.iterator();
        while (it.hasNext()) {
            y1 y1Var = (y1) it.next();
            yq0 yq0Var = new yq0();
            yq0Var.set(1, y1Var.f118818a);
            yq0Var.set(2, y1Var.f118819b);
            linkedList.add(yq0Var);
        }
        m2Var.f118701m = null;
        m2Var.f118702n.clear();
        this.f118658d.fa(this.f118659e, this.f118660f, linkedList, this.f118661g, true);
    }
}
