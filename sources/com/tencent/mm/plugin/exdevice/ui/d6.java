package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f93883d;

    public d6(m6 m6Var) {
        this.f93883d = m6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m6 m6Var = this.f93883d;
        co.a.makeText(m6Var.f94025a, R.string.f47090c42, 1).show();
        m6Var.f94025a.finish();
    }
}
