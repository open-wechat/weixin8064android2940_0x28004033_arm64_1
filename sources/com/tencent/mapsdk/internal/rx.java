package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Detail;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import java.util.List;

/* loaded from: classes11.dex */
public final class rx {

    /* renamed from: a, reason: collision with root package name */
    public long f32720a = SystemClock.elapsedRealtime();

    /* renamed from: b, reason: collision with root package name */
    public LatLngBounds f32721b;

    /* renamed from: c, reason: collision with root package name */
    public List<Detail> f32722c;

    public rx(LatLngBounds latLngBounds, List<Detail> list) {
        this.f32721b = latLngBounds;
        this.f32722c = list;
    }

    public final String toString() {
        return "EventData{updateTime=" + this.f32720a + ", mBound=" + this.f32721b + ", mEvents=" + this.f32722c + '}';
    }
}
