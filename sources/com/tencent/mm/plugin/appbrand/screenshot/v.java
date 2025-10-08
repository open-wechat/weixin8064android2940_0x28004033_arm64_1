package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.utils.j1;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f83430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f83431e;

    public v(w wVar, x xVar) {
        this.f83430d = wVar;
        this.f83431e = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f83430d.f83432d;
        x xVar = this.f83431e;
        if (copyOnWriteArraySet.remove(xVar)) {
            xVar.getClass();
            xVar.a(j1.a("", xVar.f83438b));
        }
    }
}
