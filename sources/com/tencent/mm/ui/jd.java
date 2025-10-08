package com.tencent.mm.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public final class jd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fd f195835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LayoutInflater f195836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f195837f;

    public jd(fd fdVar, LayoutInflater layoutInflater, int i16) {
        this.f195835d = fdVar;
        this.f195836e = layoutInflater;
        this.f195837f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ed status;
        ed edVar;
        int i16 = this.f195837f;
        fd fdVar = this.f195835d;
        fdVar.getClass();
        synchronized (fdVar.f195480a) {
            status = fdVar.f195481b;
            kotlin.jvm.internal.o.g(status, "status");
            fdVar.f195481b = status == ed.f195433d ? ed.f195434e : status;
            fdVar.f195480a.notifyAll();
        }
        if (status == ed.f195434e || status == (edVar = ed.f195435f)) {
            return;
        }
        try {
            fdVar.f195482c = this.f195836e.inflate(i16, (ViewGroup) null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMLayoutPrefetcher", "[+} preload layout 0x%x, result: %s", Integer.valueOf(i16), fdVar.f195482c);
            fdVar.a(edVar);
        } catch (Throwable th6) {
            try {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMLayoutPrefetcher", th6, "[-] Fail to inflate resource: 0x%x", Integer.valueOf(i16));
                fdVar.f195482c = null;
            } finally {
                fdVar.a(ed.f195435f);
            }
        }
    }
}
