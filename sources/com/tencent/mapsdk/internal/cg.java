package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public interface cg {

    public interface a {
        void a(Set<cc> set, Set<cc> set2, Set<cc> set3);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final int f30568a = 12;
    }

    List<cc> a(long j16, long j17, long j18);

    void a();

    void a(a aVar);

    void a(CameraPosition cameraPosition, boolean z16, int i16, int i17);
}
