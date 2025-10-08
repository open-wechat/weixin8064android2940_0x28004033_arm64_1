package io.flutter.embedding.engine.plugins.service;

import android.app.Service;
import androidx.lifecycle.o;

/* loaded from: classes12.dex */
public interface ServiceControlSurface {
    void attachToService(Service service, o oVar, boolean z16);

    void detachFromService();

    void onMoveToBackground();

    void onMoveToForeground();
}
