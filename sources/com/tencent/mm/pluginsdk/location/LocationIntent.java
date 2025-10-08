package com.tencent.mm.pluginsdk.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelgeo.Addr;
import yo4.k;

/* loaded from: classes13.dex */
public class LocationIntent implements Parcelable {
    public static final Parcelable.Creator<LocationIntent> CREATOR = new k();

    /* renamed from: d */
    public double f178522d;

    /* renamed from: e */
    public double f178523e;

    /* renamed from: m */
    public String f178528m;

    /* renamed from: p */
    public String f178531p;

    /* renamed from: q */
    public boolean f178532q;

    /* renamed from: r */
    public String f178533r;

    /* renamed from: s */
    public String f178534s;

    /* renamed from: t */
    public String f178535t;

    /* renamed from: u */
    public float f178536u;

    /* renamed from: v */
    public String f178537v;

    /* renamed from: w */
    public String f178538w;

    /* renamed from: x */
    public String f178539x;

    /* renamed from: f */
    public int f178524f = 0;

    /* renamed from: g */
    public String f178525g = "";

    /* renamed from: h */
    public String f178526h = "";

    /* renamed from: i */
    public String f178527i = "";

    /* renamed from: n */
    public int f178529n = 0;

    /* renamed from: o */
    public Addr f178530o = null;

    public String a() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("lat " + this.f178522d + ";");
        stringBuffer.append("lng " + this.f178523e + ";");
        stringBuffer.append("scale " + this.f178524f + ";");
        stringBuffer.append("label " + this.f178525g + ";");
        stringBuffer.append("poiname " + this.f178526h + ";");
        stringBuffer.append("infourl " + this.f178527i + ";");
        stringBuffer.append("locTypeId " + this.f178528m + ";");
        stringBuffer.append("poiType " + this.f178529n + ";");
        if (this.f178530o != null) {
            stringBuffer.append("addr " + this.f178530o.toString() + ";");
        }
        stringBuffer.append("poiid " + this.f178531p + ";");
        stringBuffer.append("fromPoiList " + this.f178532q + ";");
        stringBuffer.append("categoryTips " + this.f178533r + ";");
        stringBuffer.append("businessHour " + this.f178534s + ";");
        stringBuffer.append("phone " + this.f178535t + ";");
        stringBuffer.append("priceTips " + this.f178536u + ";");
        stringBuffer.append("nearByPoiid " + this.f178537v + ";");
        stringBuffer.append("buildingID:" + this.f178538w + ";");
        stringBuffer.append("floorName:" + this.f178539x + ";");
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.f178522d);
        parcel.writeDouble(this.f178523e);
        parcel.writeInt(this.f178524f);
        parcel.writeString(this.f178525g);
        parcel.writeString(this.f178526h);
        parcel.writeString(this.f178527i);
        parcel.writeString(this.f178528m);
        parcel.writeInt(this.f178529n);
        parcel.writeParcelable(this.f178530o, i16);
        parcel.writeString(this.f178531p);
        parcel.writeInt(this.f178532q ? 1 : 0);
        parcel.writeString(this.f178533r);
        parcel.writeString(this.f178534s);
        parcel.writeString(this.f178535t);
        parcel.writeFloat(this.f178536u);
        parcel.writeString(this.f178537v);
        parcel.writeString(this.f178538w);
        parcel.writeString(this.f178539x);
    }
}
