package com.tencent.mm.plugin.appbrand.canvas.action.arg.path;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg;
import java.util.ArrayList;
import java.util.List;
import z11.b;

/* loaded from: classes8.dex */
public class PathActionArgWrapper extends BaseDrawActionArg {
    public static final Parcelable.Creator<PathActionArgWrapper> CREATOR = new b();

    /* renamed from: e, reason: collision with root package name */
    public final List f72724e;

    public PathActionArgWrapper(Parcel parcel) {
        super(parcel, null);
        this.f72724e = new ArrayList();
        this.f72724e = parcel.readArrayList(PathActionArgWrapper.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg
    public boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof PathActionArgWrapper)) {
            return this.f72724e.equals(((PathActionArgWrapper) obj).f72724e);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.canvas.action.arg.BaseDrawActionArg, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
        parcel.writeList(this.f72724e);
    }
}
