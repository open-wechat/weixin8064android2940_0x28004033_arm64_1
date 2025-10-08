package com.tencent.mm.plugin.appbrand.page;

import java.util.Map;

/* loaded from: classes8.dex */
public class pb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f81910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wb f81911f;

    public pb(wb wbVar, String str, Map map) {
        this.f81911f = wbVar;
        this.f81909d = str;
        this.f81910e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f81911f.l(this.f81909d, this.f81910e);
    }
}
