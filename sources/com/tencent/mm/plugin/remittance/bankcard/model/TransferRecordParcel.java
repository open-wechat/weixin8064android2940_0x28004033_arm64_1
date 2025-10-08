package com.tencent.mm.plugin.remittance.bankcard.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wk3.i;
import wq4.jc6;

/* loaded from: classes8.dex */
public class TransferRecordParcel implements Parcelable {
    public static final Parcelable.Creator<TransferRecordParcel> CREATOR = new i();

    /* renamed from: d, reason: collision with root package name */
    public final String f147164d;

    /* renamed from: e, reason: collision with root package name */
    public final String f147165e;

    /* renamed from: f, reason: collision with root package name */
    public final String f147166f;

    /* renamed from: g, reason: collision with root package name */
    public final String f147167g;

    /* renamed from: h, reason: collision with root package name */
    public final String f147168h;

    /* renamed from: i, reason: collision with root package name */
    public final String f147169i;

    /* renamed from: m, reason: collision with root package name */
    public String f147170m;

    public TransferRecordParcel(jc6 jc6Var) {
        this.f147164d = jc6Var.f402275d;
        this.f147165e = jc6Var.f402276e;
        this.f147166f = jc6Var.f402277f;
        this.f147167g = jc6Var.f402278g;
        this.f147168h = jc6Var.f402279h;
        this.f147169i = jc6Var.f402280i;
        this.f147170m = jc6Var.f402281m;
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TransferRecordParcel((jc6) it.next()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f147164d);
        parcel.writeString(this.f147165e);
        parcel.writeString(this.f147166f);
        parcel.writeString(this.f147167g);
        parcel.writeString(this.f147168h);
        parcel.writeString(this.f147169i);
        parcel.writeString(this.f147170m);
    }

    public TransferRecordParcel(Parcel parcel) {
        this.f147164d = parcel.readString();
        this.f147165e = parcel.readString();
        this.f147166f = parcel.readString();
        this.f147167g = parcel.readString();
        this.f147168h = parcel.readString();
        this.f147169i = parcel.readString();
        this.f147170m = parcel.readString();
    }
}
