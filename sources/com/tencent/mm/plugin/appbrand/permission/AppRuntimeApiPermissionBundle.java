package com.tencent.mm.plugin.appbrand.permission;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.protobuf.g;
import ib1.f;
import java.util.LinkedList;
import java.util.Locale;
import wq4.hy;

/* loaded from: classes8.dex */
public final class AppRuntimeApiPermissionBundle implements Parcelable, f0 {

    /* renamed from: d */
    public final byte[] f82296d;

    /* renamed from: e */
    public final byte[] f82297e;

    /* renamed from: f */
    public final byte[] f82298f;

    /* renamed from: g */
    public static final AppRuntimeApiPermissionBundle f82295g = new AppRuntimeApiPermissionBundle();
    public static final Parcelable.Creator<AppRuntimeApiPermissionBundle> CREATOR = new f();

    public AppRuntimeApiPermissionBundle(hy hyVar) {
        this.f82296d = hyVar.f401144d.f181696a;
        LinkedList linkedList = hyVar.f401145e;
        this.f82297e = ((g) linkedList.get(0)).f181696a;
        this.f82298f = ((g) linkedList.get(1)).f181696a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format(Locale.US, "PermissionBundle[%d][%d][%d]", Integer.valueOf(this.f82296d.length), Integer.valueOf(this.f82297e.length), Integer.valueOf(this.f82298f.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByteArray(this.f82296d);
        parcel.writeByteArray(this.f82297e);
        parcel.writeByteArray(this.f82298f);
    }

    private AppRuntimeApiPermissionBundle() {
        this.f82296d = new byte[0];
        this.f82297e = new byte[0];
        this.f82298f = new byte[0];
    }

    public AppRuntimeApiPermissionBundle(Parcel parcel, f fVar) {
        this.f82296d = parcel.createByteArray();
        this.f82297e = parcel.createByteArray();
        this.f82298f = parcel.createByteArray();
    }
}
