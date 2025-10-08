package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f179262d;

    public d(e eVar, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f179262d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179262d.e();
    }
}
