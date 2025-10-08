package com.tencent.matrix.openglleak.detector;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes11.dex */
public class OpenglIndexDetectorService extends Service {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34329e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final b f34330d = new d(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f34330d;
    }
}
