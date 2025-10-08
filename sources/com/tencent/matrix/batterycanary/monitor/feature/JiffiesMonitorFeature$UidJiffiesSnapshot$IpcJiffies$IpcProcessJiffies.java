package com.tencent.matrix.batterycanary.monitor.feature;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes11.dex */
public class JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies implements Parcelable {
    public static final Parcelable.Creator<JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies> CREATOR = new Parcelable.Creator<JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies>() { // from class: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies.1
        @Override // android.os.Parcelable.Creator
        public JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies createFromParcel(Parcel parcel) {
            return new JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies[] newArray(int i16) {
            return new JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies[i16];
        }
    };

    /* renamed from: d, reason: collision with root package name */
    public int f33998d;

    /* renamed from: e, reason: collision with root package name */
    public String f33999e;

    /* renamed from: f, reason: collision with root package name */
    public long f34000f;

    /* renamed from: g, reason: collision with root package name */
    public int f34001g;

    /* renamed from: h, reason: collision with root package name */
    public List f34002h;

    public JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies(Parcel parcel) {
        this.f33998d = parcel.readInt();
        this.f33999e = parcel.readString();
        this.f34000f = parcel.readLong();
        this.f34001g = parcel.readInt();
        this.f34002h = parcel.createTypedArrayList(IpcThreadJiffies.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f33998d);
        parcel.writeString(this.f33999e);
        parcel.writeLong(this.f34000f);
        parcel.writeInt(this.f34001g);
        parcel.writeTypedList(this.f34002h);
    }

    public static class IpcThreadJiffies implements Parcelable {
        public static final Parcelable.Creator<IpcThreadJiffies> CREATOR = new Parcelable.Creator<IpcThreadJiffies>() { // from class: com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature.UidJiffiesSnapshot.IpcJiffies.IpcProcessJiffies.IpcThreadJiffies.1
            @Override // android.os.Parcelable.Creator
            public IpcThreadJiffies createFromParcel(Parcel parcel) {
                return new IpcThreadJiffies(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public IpcThreadJiffies[] newArray(int i16) {
                return new IpcThreadJiffies[i16];
            }
        };

        /* renamed from: d, reason: collision with root package name */
        public int f34003d;

        /* renamed from: e, reason: collision with root package name */
        public String f34004e;

        /* renamed from: f, reason: collision with root package name */
        public String f34005f;

        /* renamed from: g, reason: collision with root package name */
        public long f34006g;

        public IpcThreadJiffies(Parcel parcel) {
            this.f34003d = parcel.readInt();
            this.f34004e = parcel.readString();
            this.f34005f = parcel.readString();
            this.f34006g = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f34003d);
            parcel.writeString(this.f34004e);
            parcel.writeString(this.f34005f);
            parcel.writeLong(this.f34006g);
        }

        public IpcThreadJiffies() {
        }
    }

    public JiffiesMonitorFeature$UidJiffiesSnapshot$IpcJiffies$IpcProcessJiffies() {
    }
}
