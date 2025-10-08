package com.tencent.mapsdk.internal;

import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass55;
import com.tencent.mapsdk.internal.tk.AnonymousClass58;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;

/* loaded from: classes11.dex */
public final class qw {

    /* renamed from: a, reason: collision with root package name */
    public int f32519a;

    /* renamed from: b, reason: collision with root package name */
    public tk f32520b;

    public qw(tk tkVar, GeoPoint[] geoPointArr, PolylineOptions.Text text) {
        this.f32520b = tkVar;
        if (tkVar == null) {
            return;
        }
        this.f32519a = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass55>) tkVar.new AnonymousClass55(geoPointArr, text), (tk.AnonymousClass55) (-1))).intValue();
    }

    private void a(PolylineOptions.Text text) {
        int i16;
        tk tkVar = this.f32520b;
        if (tkVar == null || (i16 = this.f32519a) <= 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass58(i16, text));
    }

    public final void a() {
        int i16;
        tk tkVar = this.f32520b;
        if (tkVar == null || (i16 = this.f32519a) <= 0) {
            return;
        }
        tkVar.h(i16);
    }
}
