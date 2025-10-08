package com.tencent.mm.plugin.scanner.model;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/scanner/model/OfflineScanContext;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/scanner/model/n0", "scan-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OfflineScanContext implements Parcelable {
    public static final n0 CREATOR = new n0(null);

    /* renamed from: d */
    public Activity f149431d;

    /* renamed from: e */
    public final int f149432e;

    /* renamed from: f */
    public final String f149433f;

    /* renamed from: g */
    public final int f149434g;

    /* renamed from: h */
    public final int f149435h;

    /* renamed from: i */
    public final int f149436i;

    /* renamed from: m */
    public final Bundle f149437m;

    /* renamed from: n */
    public final long f149438n;

    /* renamed from: o */
    public final boolean f149439o;

    /* renamed from: p */
    public final String f149440p;

    /* renamed from: q */
    public final int f149441q;

    /* renamed from: r */
    public final long f149442r;

    public OfflineScanContext(String str, Activity activity, int i16, String qBarString, int i17, int i18, int i19, String typeName, boolean z16, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(qBarString, "qBarString");
        kotlin.jvm.internal.o.g(typeName, "typeName");
        this.f149433f = "";
        this.f149440p = "";
        this.f149442r = str != null ? Long.parseLong(str) : 0L;
        this.f149431d = activity;
        this.f149441q = i16;
        this.f149433f = qBarString;
        this.f149434g = i17;
        this.f149435h = i18;
        this.f149436i = i19;
        this.f149440p = typeName;
        this.f149437m = bundle;
        this.f149438n = System.currentTimeMillis();
        this.f149439o = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("codeString: ");
        sb6.append(this.f149433f);
        sb6.append(", source: ");
        sb6.append(this.f149434g);
        sb6.append(", codeType: ");
        sb6.append(this.f149435h);
        sb6.append(", codeVersion");
        sb6.append(this.f149436i);
        sb6.append(", statObj: ");
        Bundle bundle = this.f149437m;
        sb6.append(bundle != null ? bundle.toString() : null);
        sb6.append(", time: ");
        sb6.append(this.f149438n);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f149432e);
        parcel.writeString(this.f149433f);
        parcel.writeInt(this.f149434g);
        parcel.writeInt(this.f149435h);
        parcel.writeInt(this.f149436i);
        parcel.writeString(this.f149440p);
        parcel.writeBundle(this.f149437m);
        parcel.writeLong(this.f149438n);
        parcel.writeByte(this.f149439o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f149441q);
        parcel.writeLong(this.f149442r);
    }

    public OfflineScanContext(String str, Activity activity, int i16, String qBarString, int i17, int i18, String typeName, boolean z16, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(qBarString, "qBarString");
        kotlin.jvm.internal.o.g(typeName, "typeName");
        this.f149433f = "";
        this.f149440p = "";
        this.f149442r = str != null ? Long.parseLong(str) : 0L;
        this.f149431d = activity;
        this.f149441q = i16;
        this.f149433f = qBarString;
        this.f149435h = i17;
        this.f149436i = i18;
        this.f149440p = typeName;
        this.f149437m = bundle;
        this.f149438n = System.currentTimeMillis();
        this.f149439o = z16;
    }

    public OfflineScanContext(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f149433f = "";
        this.f149440p = "";
        this.f149432e = parcel.readInt();
        String string = parcel.readString();
        this.f149433f = string == null ? "" : string;
        this.f149434g = parcel.readInt();
        this.f149435h = parcel.readInt();
        this.f149436i = parcel.readInt();
        String string2 = parcel.readString();
        this.f149440p = string2 != null ? string2 : "";
        this.f149437m = parcel.readBundle(Bundle.class.getClassLoader());
        this.f149438n = parcel.readLong();
        this.f149439o = parcel.readByte() != 0;
        this.f149441q = parcel.readInt();
        this.f149442r = parcel.readLong();
    }
}
