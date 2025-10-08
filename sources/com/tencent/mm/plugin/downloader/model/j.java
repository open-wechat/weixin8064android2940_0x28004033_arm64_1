package com.tencent.mm.plugin.downloader.model;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class j implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f91692d;

    /* renamed from: e */
    public final /* synthetic */ String f91693e;

    public j(WeakReference weakReference, String str) {
        this.f91692d = weakReference;
        this.f91693e = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ((rd5.t0) rd5.t0.f344539d).B(new i(this, (DownloadChecker$DownloadInterceptBean) obj));
    }
}
