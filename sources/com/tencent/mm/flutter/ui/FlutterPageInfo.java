package com.tencent.mm.flutter.ui;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md0.c;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/flutter/ui/FlutterPageInfo;", "Landroid/os/Parcelable;", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FlutterPageInfo implements Parcelable {
    public static final Parcelable.Creator<FlutterPageInfo> CREATOR = new c();

    /* renamed from: d */
    public final String f64116d;

    /* renamed from: e */
    public final String f64117e;

    /* renamed from: f */
    public final String f64118f;

    /* renamed from: g */
    public final String f64119g;

    public FlutterPageInfo(String engineId, String engineGroupId, String enginePlugin, String engineRoute) {
        o.g(engineId, "engineId");
        o.g(engineGroupId, "engineGroupId");
        o.g(enginePlugin, "enginePlugin");
        o.g(engineRoute, "engineRoute");
        this.f64116d = engineId;
        this.f64117e = engineGroupId;
        this.f64118f = enginePlugin;
        this.f64119g = engineRoute;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64116d);
        out.writeString(this.f64117e);
        out.writeString(this.f64118f);
        out.writeString(this.f64119g);
    }
}
