package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.cg;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.List;

/* loaded from: classes11.dex */
public interface ce extends cg.a {

    public static class a {
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public long f30563a;

        /* renamed from: b, reason: collision with root package name */
        public LatLng f30564b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f30565c;

        /* renamed from: d, reason: collision with root package name */
        public int f30566d;
    }

    BitmapDescriptor a(cc ccVar, byte[] bArr, boolean z16, boolean z17);

    void a();

    void a(CameraPosition cameraPosition, boolean z16);

    List<b> b();

    void c();
}
