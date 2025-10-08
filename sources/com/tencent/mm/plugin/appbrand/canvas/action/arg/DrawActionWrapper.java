package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import oa.b;
import org.json.JSONException;
import org.json.JSONObject;
import y11.c;

/* loaded from: classes8.dex */
public class DrawActionWrapper implements Parcelable {
    public static final Parcelable.Creator<DrawActionWrapper> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public final int f72624d;

    /* renamed from: e, reason: collision with root package name */
    public final BaseDrawActionArg f72625e;

    /* renamed from: f, reason: collision with root package name */
    public final JSONObject f72626f;

    public DrawActionWrapper(Parcel parcel) {
        int i16 = parcel.readInt();
        this.f72624d = i16;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            this.f72625e = (BaseDrawActionArg) parcel.readParcelable(DrawActionWrapper.class.getClassLoader());
        } else {
            try {
                this.f72626f = new JSONObject(parcel.readString());
            } catch (JSONException e16) {
                m2.n("DrawActionWrapper", e16, "", new Object[0]);
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        Object[] objArr = new Object[2];
        int i16 = this.f72624d;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = i16 != 1 ? i16 != 2 ? "" : this.f72625e.f72619d : this.f72626f.optString(b.METHOD);
        return String.format("type %d ,method %s", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int i17 = this.f72624d;
        parcel.writeInt(i17);
        if (i17 == 1) {
            parcel.writeString(this.f72626f.toString());
        } else {
            if (i17 != 2) {
                return;
            }
            parcel.writeParcelable(this.f72625e, i16);
        }
    }
}
