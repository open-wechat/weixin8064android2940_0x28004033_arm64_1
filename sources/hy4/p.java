package hy4;

import android.os.Bundle;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public Bundle f265744a;

    /* renamed from: b, reason: collision with root package name */
    public final m f265745b;

    /* renamed from: d, reason: collision with root package name */
    public int f265747d;

    /* renamed from: e, reason: collision with root package name */
    public List f265748e;

    /* renamed from: f, reason: collision with root package name */
    public int f265749f;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f265752i;

    /* renamed from: j, reason: collision with root package name */
    public List f265753j;

    /* renamed from: k, reason: collision with root package name */
    public final u f265754k;

    /* renamed from: g, reason: collision with root package name */
    public int f265750g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f265751h = 0;

    /* renamed from: c, reason: collision with root package name */
    public final List f265746c = new LinkedList();

    public p(m mVar, AtomicBoolean atomicBoolean, u uVar) {
        this.f265752i = atomicBoolean;
        this.f265745b = mVar;
        this.f265754k = uVar;
    }

    public String toString() {
        return "LoadedResult{sourceArgs=" + this.f265744a + ", mode=" + this.f265745b + ", selection=" + this.f265750g + ", count=" + this.f265747d + ", totalCount=" + this.f265749f + '}';
    }
}
