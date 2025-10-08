package com.tencent.mm.component.api.jumper;

import android.os.Parcel;
import android.os.Parcelable;
import go.a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class UICustomParam implements Parcelable {
    public static final Parcelable.Creator<UICustomParam> CREATOR = new a();

    /* renamed from: d */
    public float f61688d;

    /* renamed from: e */
    public float f61689e;

    /* renamed from: f */
    public float f61690f;

    /* renamed from: g */
    public float f61691g;

    /* renamed from: h */
    public final Map f61692h;

    /* renamed from: i */
    public int f61693i;

    /* renamed from: m */
    public int f61694m;

    /* renamed from: n */
    public int f61695n;

    /* renamed from: o */
    public String f61696o;

    /* renamed from: p */
    public String f61697p;

    /* renamed from: q */
    public int f61698q;

    /* renamed from: r */
    public float f61699r;

    /* renamed from: s */
    public int f61700s;

    /* renamed from: t */
    public final int f61701t;

    /* renamed from: u */
    public final int f61702u;

    /* renamed from: v */
    public float f61703v;

    /* renamed from: w */
    public boolean f61704w;

    public UICustomParam(a aVar) {
        this.f61688d = 0.0f;
        this.f61689e = 0.0f;
        this.f61690f = 0.0f;
        this.f61691g = 0.0f;
        this.f61693i = 0;
        this.f61694m = 0;
        this.f61695n = 0;
        this.f61696o = "";
        this.f61697p = "";
        this.f61698q = 0;
        this.f61699r = 0.0f;
        this.f61700s = 0;
        this.f61701t = -1;
        this.f61702u = -1;
        this.f61703v = -1.0f;
        this.f61704w = false;
        this.f61692h = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f61688d);
        parcel.writeFloat(this.f61689e);
        parcel.writeFloat(this.f61690f);
        parcel.writeFloat(this.f61691g);
        Map map = this.f61692h;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeValue(entry.getValue());
        }
        parcel.writeInt(this.f61693i);
        parcel.writeInt(this.f61694m);
        parcel.writeInt(this.f61695n);
        parcel.writeString(this.f61696o);
        parcel.writeString(this.f61697p);
        parcel.writeInt(this.f61698q);
        parcel.writeFloat(this.f61699r);
        parcel.writeInt(this.f61700s);
        parcel.writeInt(this.f61701t);
        parcel.writeInt(this.f61702u);
        parcel.writeFloat(this.f61703v);
        parcel.writeInt(this.f61704w ? 1 : 0);
    }

    public UICustomParam(Parcel parcel) {
        this.f61688d = 0.0f;
        this.f61689e = 0.0f;
        this.f61690f = 0.0f;
        this.f61691g = 0.0f;
        this.f61693i = 0;
        this.f61694m = 0;
        this.f61695n = 0;
        this.f61696o = "";
        this.f61697p = "";
        this.f61698q = 0;
        this.f61699r = 0.0f;
        this.f61700s = 0;
        this.f61701t = -1;
        this.f61702u = -1;
        this.f61703v = -1.0f;
        this.f61704w = false;
        this.f61688d = parcel.readFloat();
        this.f61689e = parcel.readFloat();
        this.f61690f = parcel.readFloat();
        this.f61691g = parcel.readFloat();
        int i16 = parcel.readInt();
        this.f61692h = new HashMap(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            this.f61692h.put(parcel.readString(), (Boolean) parcel.readValue(Boolean.class.getClassLoader()));
        }
        this.f61693i = parcel.readInt();
        this.f61694m = parcel.readInt();
        this.f61695n = parcel.readInt();
        this.f61696o = parcel.readString();
        this.f61697p = parcel.readString();
        this.f61698q = parcel.readInt();
        this.f61699r = parcel.readFloat();
        this.f61700s = parcel.readInt();
        this.f61701t = parcel.readInt();
        this.f61702u = parcel.readInt();
        this.f61703v = parcel.readFloat();
        this.f61704w = parcel.readInt() != 0;
    }
}
