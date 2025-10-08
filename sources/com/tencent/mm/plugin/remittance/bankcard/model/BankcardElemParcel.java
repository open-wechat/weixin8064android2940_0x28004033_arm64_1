package com.tencent.mm.plugin.remittance.bankcard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import wk3.c;
import wq4.eh0;
import wq4.sc;

/* loaded from: classes4.dex */
public class BankcardElemParcel implements Parcelable {
    public static final Parcelable.Creator<BankcardElemParcel> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public final String f147148d;

    /* renamed from: e, reason: collision with root package name */
    public final String f147149e;

    /* renamed from: f, reason: collision with root package name */
    public final String f147150f;

    /* renamed from: g, reason: collision with root package name */
    public final int f147151g;

    /* renamed from: h, reason: collision with root package name */
    public final int f147152h;

    /* renamed from: i, reason: collision with root package name */
    public final String f147153i;

    /* renamed from: m, reason: collision with root package name */
    public final String f147154m;

    /* renamed from: n, reason: collision with root package name */
    public final String f147155n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f147156o;

    /* renamed from: p, reason: collision with root package name */
    public final String f147157p;

    /* renamed from: q, reason: collision with root package name */
    public final long f147158q;

    public BankcardElemParcel(sc scVar) {
        this.f147148d = scVar.f409780d;
        this.f147149e = scVar.f409781e;
        this.f147150f = scVar.f409782f;
        this.f147151g = scVar.f409783g;
        this.f147152h = scVar.f409784h;
        this.f147153i = scVar.f409786m;
        this.f147154m = scVar.f409787n;
        this.f147155n = scVar.f409788o;
        this.f147156o = new ArrayList();
        Iterator it = scVar.f409785i.iterator();
        while (it.hasNext()) {
            this.f147156o.add(new EnterTimeParcel((eh0) it.next()));
        }
        this.f147157p = scVar.f409790q;
        this.f147158q = scVar.f409791r;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f147148d);
        parcel.writeString(this.f147149e);
        parcel.writeString(this.f147150f);
        parcel.writeInt(this.f147151g);
        parcel.writeInt(this.f147152h);
        parcel.writeTypedList(this.f147156o);
        parcel.writeString(this.f147153i);
        parcel.writeString(this.f147154m);
        parcel.writeString(this.f147155n);
        parcel.writeString(this.f147157p);
        parcel.writeLong(this.f147158q);
    }

    public BankcardElemParcel(Parcel parcel) {
        this.f147148d = parcel.readString();
        this.f147149e = parcel.readString();
        this.f147150f = parcel.readString();
        this.f147151g = parcel.readInt();
        this.f147152h = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.f147156o = arrayList;
        parcel.readTypedList(arrayList, EnterTimeParcel.CREATOR);
        this.f147153i = parcel.readString();
        this.f147154m = parcel.readString();
        this.f147155n = parcel.readString();
        this.f147157p = parcel.readString();
        this.f147158q = parcel.readLong();
    }
}
