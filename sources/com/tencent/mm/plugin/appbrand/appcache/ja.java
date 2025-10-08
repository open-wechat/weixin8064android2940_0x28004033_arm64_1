package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;

/* loaded from: classes8.dex */
public class ja implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public boolean f71219d = false;

    /* renamed from: e, reason: collision with root package name */
    public Iterator f71220e = null;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaPkgWrappingInfo f71221f;

    public ja(WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        this.f71221f = wxaPkgWrappingInfo;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f71219d) {
            return true;
        }
        if (this.f71220e == null) {
            this.f71220e = this.f71221f.f71039g.iterator();
        }
        return this.f71220e.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f71219d) {
            return (ModulePkgInfo) this.f71220e.next();
        }
        this.f71219d = true;
        return this.f71221f;
    }
}
