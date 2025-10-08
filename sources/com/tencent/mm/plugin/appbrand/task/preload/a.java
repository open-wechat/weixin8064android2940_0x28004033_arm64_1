package com.tencent.mm.plugin.appbrand.task.preload;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class a implements Comparator {
    public a(AppBrandBatchPreloadController appBrandBatchPreloadController) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return new Float(((PreloadAppInfo) obj2).openRate).compareTo(new Float(((PreloadAppInfo) obj).openRate));
    }
}
