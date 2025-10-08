package com.tencent.mm.plugin.appbrand.outerwidget.Service;

import android.content.Intent;
import android.os.IBinder;
import android.widget.RemoteViewsService;
import za1.e;

/* loaded from: classes8.dex */
public class AppBrandWidgetGridService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService, android.app.Service
    public IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new e(getApplicationContext());
    }
}
