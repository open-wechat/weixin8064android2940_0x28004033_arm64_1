package com.tencent.mm.rfx;

import java.util.ArrayList;
import java.util.Iterator;
import s65.b2;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RfxPagView f181752d;

    public g(RfxPagView rfxPagView) {
        this.f181752d = rfxPagView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        synchronized (this.f181752d) {
            arrayList = new ArrayList(this.f181752d.mPagFlushListeners);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b2) ((h) it.next())).f352360a.onFlush();
        }
    }
}
