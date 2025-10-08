package com.tencent.mm.modelscan;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qv0.a;
import qv0.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/modelscan/ScanCodeInfo;", "Landroid/os/Parcelable;", "qv0/a", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class ScanCodeInfo implements Parcelable {
    public static final Parcelable.Creator<ScanCodeInfo> CREATOR;

    /* renamed from: d, reason: collision with root package name */
    public final String f67132d;

    /* renamed from: e, reason: collision with root package name */
    public final int f67133e;

    static {
        new a(null);
        CREATOR = new b();
    }

    public ScanCodeInfo(String codeContent, int i16) {
        o.g(codeContent, "codeContent");
        this.f67132d = codeContent;
        this.f67133e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanCodeInfo)) {
            return false;
        }
        ScanCodeInfo scanCodeInfo = (ScanCodeInfo) obj;
        return o.b(this.f67132d, scanCodeInfo.f67132d) && this.f67133e == scanCodeInfo.f67133e;
    }

    public int hashCode() {
        return (this.f67132d.hashCode() * 31) + Integer.hashCode(this.f67133e);
    }

    public String toString() {
        return "ScanCodeInfo{codeContent: " + this.f67132d + ", sourceBizType: " + this.f67133e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f67132d);
        out.writeInt(this.f67133e);
    }
}
