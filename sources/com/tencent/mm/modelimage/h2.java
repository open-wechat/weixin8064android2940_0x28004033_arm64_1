package com.tencent.mm.modelimage;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f66934d;

    public h2(m2 m2Var) {
        this.f66934d = m2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2 m2Var = this.f66934d;
        ((LinkedList) m2Var.f66992a).clear();
        m2Var.f66994c = true;
    }
}
