package com.tencent.mm.plugin.appbrand.task.preload;

import com.tencent.mm.plugin.appbrand.task.preload.AppBrandBatchPreloadController;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandBatchPreloadController.TaskParamsCallPredownload f83926d;

    public e(AppBrandBatchPreloadController.b bVar, AppBrandBatchPreloadController.TaskParamsCallPredownload taskParamsCallPredownload) {
        this.f83926d = taskParamsCallPredownload;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandBatchPreloadController.TaskParamsCallPredownload taskParamsCallPredownload = this.f83926d;
        String str = taskParamsCallPredownload.f83917e;
        int i16 = taskParamsCallPredownload.f83918f;
        String str2 = taskParamsCallPredownload.f83916d;
        int i17 = taskParamsCallPredownload.f83920h;
        boolean z16 = taskParamsCallPredownload.f83919g;
        com.tencent.mm.plugin.appbrand.appcache.predownload.o oVar = new com.tencent.mm.plugin.appbrand.appcache.predownload.o(null, taskParamsCallPredownload.f83916d, taskParamsCallPredownload.f83917e, taskParamsCallPredownload.f83918f, taskParamsCallPredownload.f83921i);
        oVar.f71482u = taskParamsCallPredownload.f83920h;
        oVar.p(taskParamsCallPredownload.f83919g);
    }
}
