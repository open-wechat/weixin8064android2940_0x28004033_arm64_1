package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes7.dex */
public class c2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f141098d;

    /* renamed from: e */
    public final /* synthetic */ String f141099e;

    public c2(d2 d2Var, x xVar, String str) {
        this.f141098d = xVar;
        this.f141099e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f141098d.b(this.f141099e);
    }
}
