package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Bundle;
import com.tencent.tencentmap.mapsdk.maps.TencentMapComponent;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class bm implements TencentMapComponent.Component {

    /* renamed from: a */
    final Map<bn, Boolean> f30429a = new ConcurrentHashMap();

    /* renamed from: b */
    private bn f30430b;

    private int e() {
        return this.f30429a.size();
    }

    public void a(Context context) {
    }

    public void b(bn bnVar) {
    }

    public final void b_() {
        c_();
        if (this.f30429a.size() <= 0) {
            this.f30430b = null;
        }
    }

    public void c(bn bnVar) {
    }

    public synchronized void c_() {
    }

    public synchronized void d(bn bnVar) {
        if (bnVar != null) {
            this.f30429a.remove(bnVar);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapComponent.Component
    /* renamed from: n_ */
    public final synchronized bn getMapContext() {
        return this.f30430b;
    }

    public synchronized void a(bn bnVar) {
        if (bnVar != null) {
            this.f30429a.put(bnVar, Boolean.TRUE);
            a(bnVar, null);
        } else {
            a(bnVar, null);
        }
    }

    public final Context c() {
        bn mapContext = getMapContext();
        if (mapContext != null) {
            return mapContext.getContext();
        }
        return null;
    }

    public synchronized void a(bn bnVar, Bundle bundle) {
        if (this.f30429a.size() == 0) {
            return;
        }
        this.f30430b = bnVar;
    }
}
