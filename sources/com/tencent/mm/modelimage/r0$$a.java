package com.tencent.mm.modelimage;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public final /* synthetic */ class r0$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f67047d;

    public /* synthetic */ r0$$a(r0 r0Var) {
        this.f67047d = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0 r0Var = this.f67047d;
        r0Var.f67044m = false;
        if (r0Var.f67042h > 0) {
            r0Var.e();
            return;
        }
        ((LinkedList) r0Var.f67040f).clear();
        r0Var.f67041g = false;
        r0Var.f67045n.a();
    }
}
