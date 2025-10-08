package com.tencent.matrix.batterycanary.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class BatteryRecord implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public int f34012d;

    /* renamed from: e, reason: collision with root package name */
    public long f34013e;

    public static class DevStatRecord extends BatteryRecord {
        public static final Parcelable.Creator<DevStatRecord> CREATOR = new b();

        /* renamed from: f, reason: collision with root package name */
        public int f34015f;

        public DevStatRecord(Parcel parcel) {
            super(parcel);
            this.f34015f = parcel.readInt();
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f34015f);
        }
    }

    public BatteryRecord() {
        this.f34012d = 0;
        this.f34013e = System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f34012d);
        parcel.writeLong(this.f34013e);
    }

    public static class AppStatRecord extends BatteryRecord {
        public static final Parcelable.Creator<AppStatRecord> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        public int f34014f;

        public AppStatRecord() {
            this.f34012d = 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f34014f);
        }

        public AppStatRecord(Parcel parcel) {
            super(parcel);
            this.f34014f = parcel.readInt();
        }
    }

    public static class SceneStatRecord extends BatteryRecord {
        public static final Parcelable.Creator<SceneStatRecord> CREATOR = new h();

        /* renamed from: f, reason: collision with root package name */
        public String f34033f;

        public SceneStatRecord() {
            this.f34012d = 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeString(this.f34033f);
        }

        public SceneStatRecord(Parcel parcel) {
            super(parcel);
            this.f34033f = parcel.readString();
        }
    }

    public static class ProcStatRecord extends BatteryRecord {
        public static final Parcelable.Creator<ProcStatRecord> CREATOR = new d();

        /* renamed from: f, reason: collision with root package name */
        public int f34019f;

        /* renamed from: g, reason: collision with root package name */
        public int f34020g;

        public ProcStatRecord() {
            this.f34019f = 1;
            this.f34012d = 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f34019f);
            parcel.writeInt(this.f34020g);
        }

        public ProcStatRecord(Parcel parcel) {
            super(parcel);
            this.f34019f = 1;
            this.f34019f = parcel.readInt();
            this.f34020g = parcel.readInt();
        }
    }

    public static class EventStatRecord extends BatteryRecord {
        public static final Parcelable.Creator<EventStatRecord> CREATOR = new c();

        /* renamed from: f, reason: collision with root package name */
        public long f34016f;

        /* renamed from: g, reason: collision with root package name */
        public String f34017g;

        /* renamed from: h, reason: collision with root package name */
        public Map f34018h;

        public EventStatRecord() {
            this.f34018h = Collections.emptyMap();
            this.f34016f = 0L;
            this.f34012d = 1;
        }

        public boolean b(String str, boolean z16) {
            if (this.f34018h.containsKey(str)) {
                try {
                    return Boolean.parseBoolean(String.valueOf(this.f34018h.get(str)));
                } catch (Exception unused) {
                }
            }
            return z16;
        }

        public long c(String str, long j16) {
            try {
                if (this.f34018h.containsKey(str)) {
                    return Long.parseLong(String.valueOf(this.f34018h.get(str)));
                }
            } catch (Exception unused) {
            }
            return j16;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeLong(this.f34016f);
            parcel.writeString(this.f34017g);
            parcel.writeMap(this.f34018h);
        }

        public EventStatRecord(Parcel parcel) {
            super(parcel);
            this.f34018h = Collections.emptyMap();
            this.f34016f = parcel.readLong();
            this.f34017g = parcel.readString();
            if (this.f34012d >= 1) {
                HashMap map = new HashMap();
                this.f34018h = map;
                parcel.readMap(map, getClass().getClassLoader());
            }
        }
    }

    public BatteryRecord(Parcel parcel) {
        this.f34012d = parcel.readInt();
        this.f34013e = parcel.readLong();
    }

    public static class ReportRecord extends EventStatRecord {
        public static final Parcelable.Creator<ReportRecord> CREATOR = new e();

        /* renamed from: i, reason: collision with root package name */
        public String f34021i;

        /* renamed from: m, reason: collision with root package name */
        public long f34022m;

        /* renamed from: n, reason: collision with root package name */
        public List f34023n;

        /* renamed from: o, reason: collision with root package name */
        public List f34024o;

        public static class EntryInfo implements Parcelable {
            public static final Parcelable.Creator<EntryInfo> CREATOR = new f();

            /* renamed from: d, reason: collision with root package name */
            public String f34025d;

            /* renamed from: e, reason: collision with root package name */
            public final String f34026e;

            /* renamed from: f, reason: collision with root package name */
            public Map f34027f;

            public EntryInfo(Parcel parcel) {
                this.f34027f = Collections.emptyMap();
                this.f34025d = parcel.readString();
                this.f34026e = parcel.readString();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                this.f34027f = linkedHashMap;
                parcel.readMap(linkedHashMap, getClass().getClassLoader());
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i16) {
                parcel.writeString(this.f34025d);
                parcel.writeString(this.f34026e);
                parcel.writeMap(this.f34027f);
            }
        }

        public static class ThreadInfo implements Parcelable {
            public static final Parcelable.Creator<ThreadInfo> CREATOR = new g();

            /* renamed from: d, reason: collision with root package name */
            public int f34028d;

            /* renamed from: e, reason: collision with root package name */
            public String f34029e;

            /* renamed from: f, reason: collision with root package name */
            public String f34030f;

            /* renamed from: g, reason: collision with root package name */
            public long f34031g;

            /* renamed from: h, reason: collision with root package name */
            public Map f34032h;

            public ThreadInfo(Parcel parcel) {
                this.f34032h = Collections.emptyMap();
                this.f34028d = parcel.readInt();
                this.f34029e = parcel.readString();
                this.f34030f = parcel.readString();
                this.f34031g = parcel.readLong();
                ArrayMap arrayMap = new ArrayMap();
                this.f34032h = arrayMap;
                parcel.readMap(arrayMap, getClass().getClassLoader());
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i16) {
                parcel.writeInt(this.f34028d);
                parcel.writeString(this.f34029e);
                parcel.writeString(this.f34030f);
                parcel.writeLong(this.f34031g);
                parcel.writeMap(this.f34032h);
            }
        }

        public ReportRecord() {
            this.f34023n = Collections.emptyList();
            this.f34024o = Collections.emptyList();
            this.f34012d = 1;
            this.f34017g = "REPORT";
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord.EventStatRecord, com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.matrix.batterycanary.stats.BatteryRecord.EventStatRecord, com.tencent.matrix.batterycanary.stats.BatteryRecord, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeString(this.f34021i);
            parcel.writeLong(this.f34022m);
            parcel.writeTypedList(this.f34023n);
            parcel.writeTypedList(this.f34024o);
        }

        public ReportRecord(Parcel parcel) {
            super(parcel);
            this.f34023n = Collections.emptyList();
            this.f34024o = Collections.emptyList();
            this.f34021i = parcel.readString();
            this.f34022m = parcel.readLong();
            this.f34023n = parcel.createTypedArrayList(ThreadInfo.CREATOR);
            this.f34024o = parcel.createTypedArrayList(EntryInfo.CREATOR);
        }
    }
}
