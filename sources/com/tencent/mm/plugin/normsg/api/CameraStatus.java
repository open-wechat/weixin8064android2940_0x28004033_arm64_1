package com.tencent.mm.plugin.normsg.api;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.normsg.d;
import com.tencent.mm.normsg.e;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import xc3.c;

/* loaded from: classes11.dex */
public class CameraStatus implements Parcelable, Cloneable {
    public static final Parcelable.Creator<CameraStatus> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public long f143579d;

    /* renamed from: e, reason: collision with root package name */
    public String f143580e;

    /* renamed from: f, reason: collision with root package name */
    public long f143581f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f143582g;

    /* renamed from: h, reason: collision with root package name */
    public String f143583h;

    /* renamed from: i, reason: collision with root package name */
    public long f143584i;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap f143585m;

    public CameraStatus() {
        this.f143579d = 0L;
        this.f143580e = "";
        this.f143581f = 0L;
        this.f143582g = new ConcurrentHashMap();
        this.f143583h = "";
        this.f143584i = 0L;
        this.f143585m = new ConcurrentHashMap();
    }

    public void a(CameraStatus cameraStatus) {
        this.f143579d = cameraStatus.f143579d;
        this.f143580e = cameraStatus.f143580e;
        this.f143581f = cameraStatus.f143581f;
        ConcurrentHashMap concurrentHashMap = this.f143582g;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(cameraStatus.f143582g);
        this.f143583h = cameraStatus.f143583h;
        this.f143584i = cameraStatus.f143584i;
        ConcurrentHashMap concurrentHashMap2 = this.f143585m;
        concurrentHashMap2.clear();
        concurrentHashMap2.putAll(cameraStatus.f143585m);
    }

    public final void b(Bundle bundle, String str, ConcurrentHashMap concurrentHashMap) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
        if (parcelableArrayList != null) {
            for (int i16 = 0; i16 < parcelableArrayList.size(); i16++) {
                concurrentHashMap.put(((CameraAvailable) parcelableArrayList.get(i16)).f143576d, (CameraAvailable) parcelableArrayList.get(i16));
            }
        }
    }

    public e c() {
        ArrayList arrayList = new ArrayList();
        for (CameraAvailable cameraAvailable : this.f143582g.values()) {
            arrayList.add(new d(cameraAvailable.f143576d, cameraAvailable.f143577e, cameraAvailable.f143578f));
        }
        ArrayList arrayList2 = new ArrayList();
        for (CameraAvailable cameraAvailable2 : this.f143585m.values()) {
            arrayList2.add(new d(cameraAvailable2.f143576d, cameraAvailable2.f143577e, cameraAvailable2.f143578f));
        }
        return new e(this.f143579d, this.f143580e, this.f143581f, arrayList, this.f143583h, this.f143584i, arrayList2);
    }

    public Object clone() {
        CameraStatus cameraStatus;
        synchronized (this) {
            cameraStatus = new CameraStatus();
            cameraStatus.a(this);
        }
        return cameraStatus;
    }

    public void d(String str, boolean z16) {
        synchronized (this) {
            this.f143583h = this.f143580e;
            this.f143584i = this.f143581f;
            this.f143585m.clear();
            this.f143585m.putAll(this.f143582g);
            this.f143580e = str;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            this.f143581f = jCurrentTimeMillis;
            this.f143582g.put(str, new CameraAvailable(str, jCurrentTimeMillis, z16));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f143579d);
        parcel.writeString(this.f143580e);
        parcel.writeLong(this.f143581f);
        parcel.writeString(this.f143583h);
        parcel.writeLong(this.f143584i);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("K_C_CS", new ArrayList<>(this.f143582g.values()));
        bundle.putParcelableArrayList("K_L_CS", new ArrayList<>(this.f143585m.values()));
        parcel.writeParcelable(bundle, i16);
    }

    public CameraStatus(Parcel parcel) {
        this.f143579d = 0L;
        this.f143580e = "";
        this.f143581f = 0L;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f143582g = concurrentHashMap;
        this.f143583h = "";
        this.f143584i = 0L;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.f143585m = concurrentHashMap2;
        try {
            this.f143579d = parcel.readLong();
            this.f143580e = parcel.readString();
            this.f143581f = parcel.readLong();
            this.f143583h = parcel.readString();
            this.f143584i = parcel.readLong();
            Bundle bundle = (Bundle) parcel.readParcelable(a3.f181960a.getClassLoader());
            bundle.setClassLoader(a3.f181960a.getClassLoader());
            b(bundle, "K_C_CS", concurrentHashMap);
            b(bundle, "K_L_CS", concurrentHashMap2);
        } catch (Throwable th6) {
            m2.j("MicroMsg.CS", "read from parcel error:" + th6, null);
        }
    }
}
