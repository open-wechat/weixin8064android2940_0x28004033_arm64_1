package com.tencent.mm.plugin.lite.api;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiteAppHalfScreenConfig implements Parcelable {
    public static final Parcelable.Creator<LiteAppHalfScreenConfig> CREATOR = new k();

    /* renamed from: d, reason: collision with root package name */
    public double f134917d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f134918e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f134919f;

    /* renamed from: g, reason: collision with root package name */
    public LiteAppHalfScreenStatusChangeListener f134920g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f134921h;

    public LiteAppHalfScreenConfig() {
        this.f134917d = 0.0d;
        this.f134918e = false;
        this.f134919f = false;
        this.f134920g = null;
        this.f134921h = false;
    }

    public static final LiteAppHalfScreenConfig a(JSONObject jSONObject) {
        LiteAppHalfScreenConfig liteAppHalfScreenConfig = new LiteAppHalfScreenConfig();
        try {
            if (jSONObject.has("heightPercent")) {
                liteAppHalfScreenConfig.f134917d = jSONObject.getDouble("heightPercent");
            }
            if (jSONObject.has("enableDragToClose")) {
                liteAppHalfScreenConfig.f134918e = jSONObject.getBoolean("enableDragToClose");
            }
            if (jSONObject.has("enableDragToFullScreen")) {
                liteAppHalfScreenConfig.f134919f = jSONObject.getBoolean("enableDragToFullScreen");
            }
            if (jSONObject.has("hideBgMask")) {
                liteAppHalfScreenConfig.f134921h = jSONObject.getBoolean("hideBgMask");
            }
        } catch (JSONException unused) {
        }
        return liteAppHalfScreenConfig;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.f134917d);
        parcel.writeInt(this.f134918e ? 1 : 0);
        parcel.writeInt(this.f134919f ? 1 : 0);
        parcel.writeParcelable(this.f134920g, i16);
        parcel.writeInt(this.f134921h ? 1 : 0);
    }

    public LiteAppHalfScreenConfig(Parcel parcel) {
        this.f134917d = 0.0d;
        this.f134918e = false;
        this.f134919f = false;
        this.f134920g = null;
        this.f134921h = false;
        this.f134917d = parcel.readDouble();
        this.f134918e = parcel.readInt() == 1;
        this.f134919f = parcel.readInt() == 1;
        this.f134920g = (LiteAppHalfScreenStatusChangeListener) parcel.readParcelable(LiteAppHalfScreenStatusChangeListener.class.getClassLoader());
        this.f134921h = parcel.readInt() == 1;
    }
}
