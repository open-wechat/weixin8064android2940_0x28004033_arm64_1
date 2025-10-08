package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import y11.l;

/* loaded from: classes8.dex */
public class RealSetFillStyleActionPatternArg extends RealSetFillStyleActionArg {
    public static final Parcelable.Creator<RealSetFillStyleActionPatternArg> CREATOR = new l();

    /* renamed from: e, reason: collision with root package name */
    public String f72661e;

    /* renamed from: f, reason: collision with root package name */
    public String f72662f;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(w11.i r23, android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.canvas.action.arg.RealSetFillStyleActionPatternArg.a(w11.i, android.graphics.Canvas):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
        this.f72661e = parcel.readString();
        this.f72662f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.RealSetFillStyleActionArg, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealSetFillStyleActionPatternArg) || !super.equals(obj)) {
            return false;
        }
        RealSetFillStyleActionPatternArg realSetFillStyleActionPatternArg = (RealSetFillStyleActionPatternArg) obj;
        return Objects.equals(this.f72661e, realSetFillStyleActionPatternArg.f72661e) && Objects.equals(this.f72662f, realSetFillStyleActionPatternArg.f72662f);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f72661e, this.f72662f);
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeString(this.f72661e);
        parcel.writeString(this.f72662f);
    }
}
