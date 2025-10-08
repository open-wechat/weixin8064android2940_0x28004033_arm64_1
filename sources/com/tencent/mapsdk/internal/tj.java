package com.tencent.mapsdk.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListenerList;

/* loaded from: classes11.dex */
public final class tj extends Handler {

    /* renamed from: a, reason: collision with root package name */
    static final int f33064a = 0;

    /* renamed from: b, reason: collision with root package name */
    static final int f33065b = 1;

    /* renamed from: c, reason: collision with root package name */
    static final int f33066c = 2;

    /* renamed from: d, reason: collision with root package name */
    private final tr f33067d;

    public tj(tr trVar, Looper looper) {
        super(looper);
        this.f33067d = trVar;
        lb.a(la.X, trVar.f30456f);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        M m16;
        CameraPosition cameraPositionA;
        super.handleMessage(message);
        tr trVar = this.f33067d;
        if (trVar == null || (m16 = trVar.e_) == 0 || !((VectorMap) m16).a() || (cameraPositionA = trVar.a()) == null) {
            return;
        }
        if (message.what == 2) {
            trVar.am();
            lb.c(la.X, trVar.f30456f);
        }
        int i16 = message.what;
        if (i16 == 0) {
            trVar.onCameraChange(cameraPositionA);
        } else if (i16 == 1) {
            trVar.f33686ap = true;
            TencentMapGestureListenerList tencentMapGestureListenerList = trVar.f33681ak;
            if (tencentMapGestureListenerList != null && trVar.f33682al) {
                tencentMapGestureListenerList.onMapStable();
            }
            trVar.onCameraChangeFinished(cameraPositionA);
        }
        trVar.ag();
    }
}
