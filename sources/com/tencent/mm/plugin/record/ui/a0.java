package com.tencent.mm.plugin.record.ui;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g0 f146122d;

    public a0(g0 g0Var) {
        this.f146122d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146122d.notifyDataSetChanged();
    }
}
