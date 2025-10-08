package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import java.util.List;

/* loaded from: classes11.dex */
public final class rw implements fq, TencentMap.OnCameraChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public ne f32718a;

    /* renamed from: b, reason: collision with root package name */
    public final rv f32719b;

    public rw(ne neVar, lu luVar) {
        this.f32718a = neVar;
        this.f32719b = new rv(this.f32718a, luVar);
    }

    private void c() {
        ne neVar = this.f32718a;
        if (neVar == null) {
            return;
        }
        neVar.f31949k.a(this);
        try {
            this.f32719b.start();
        } catch (Exception unused) {
        }
    }

    private void d() {
        this.f32719b.a();
    }

    private void e() {
        b();
    }

    public final void a() {
        this.f32719b.b();
        u();
    }

    public final void b() {
        ne neVar = this.f32718a;
        if (neVar == null) {
            return;
        }
        neVar.f31949k.b(this);
        this.f32719b.c();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnCameraChangeListener
    public final void onCameraChange(CameraPosition cameraPosition) {
        synchronized (this.f32719b) {
            this.f32719b.notify();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnCameraChangeListener
    public final void onCameraChangeFinished(CameraPosition cameraPosition) {
    }

    @Override // com.tencent.mapsdk.internal.fq
    public final void u() {
        synchronized (this.f32719b) {
            this.f32719b.notify();
        }
    }

    private void a(rt rtVar) {
        List<rt> list;
        if (rtVar == null || (list = this.f32719b.f32709a) == null) {
            return;
        }
        list.add(rtVar);
    }

    private void b(rt rtVar) {
        List<rt> list;
        if (rtVar == null || (list = this.f32719b.f32709a) == null) {
            return;
        }
        list.remove(rtVar);
    }
}
