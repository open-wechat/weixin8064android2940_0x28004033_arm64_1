package com.tencent.xweb.sys;

import gg5.w3;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class m implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f204555d;

    public m(q qVar) {
        this.f204555d = qVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        w3.f("SysWebFactory", "getWebviewStorage, not yet init, try run in main loop.");
        return this.f204555d.i();
    }
}
