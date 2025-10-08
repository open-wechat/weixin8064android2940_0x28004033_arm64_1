package com.tencent.mm.plugin.appbrand.appcache;

import android.util.SparseLongArray;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public class i5 implements CronetRequestCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ String f71201a;

    public i5(String str) {
        this.f71201a = str;
    }

    public final void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PkgNetworkOpt", "preConnectHost, task end, url:%s, statusCode:%d", this.f71201a, Integer.valueOf(i16));
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SparseLongArray sparseLongArray = j5.f71214b;
        synchronized (sparseLongArray) {
            sparseLongArray.put(this.f71201a.hashCode(), jCurrentTimeMillis);
        }
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onCanceled(UrlResponseInfo urlResponseInfo) {
        a(-2);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        a(-1);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onSucceeded(UrlResponseInfo urlResponseInfo, Object obj) {
        a(urlResponseInfo.getHttpStatusCode());
    }
}
