package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Intent;
import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class p implements v9 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandProxyTransparentUIProcessTask f74017d;

    public p(AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask) {
        this.f74017d = appBrandProxyTransparentUIProcessTask;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask = this.f74017d;
        if (i16 != (appBrandProxyTransparentUIProcessTask.hashCode() & 65535) || intent == null) {
            return;
        }
        AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask2 = (AppBrandProxyTransparentUIProcessTask) intent.getParcelableExtra("task_object");
        String stringExtra = intent.getStringExtra("task_id");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) AppBrandProxyTransparentUIProcessTask.f73949g;
        AppBrandProxyTransparentUIProcessTask appBrandProxyTransparentUIProcessTask3 = (concurrentHashMap.containsKey(stringExtra) && ((WeakReference) concurrentHashMap.get(stringExtra)).get() != null) ? (AppBrandProxyTransparentUIProcessTask) ((WeakReference) concurrentHashMap.get(stringExtra)).get() : null;
        if (appBrandProxyTransparentUIProcessTask3 == null) {
            m2.e("MicroMsg.AppBrandProxyTransparentUIProcessTask", "task is null", null);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        appBrandProxyTransparentUIProcessTask2.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        appBrandProxyTransparentUIProcessTask3.b(parcelObtain);
        parcelObtain.recycle();
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).remove(appBrandProxyTransparentUIProcessTask3);
        appBrandProxyTransparentUIProcessTask3.c();
        appBrandProxyTransparentUIProcessTask.f73951d = null;
    }
}
