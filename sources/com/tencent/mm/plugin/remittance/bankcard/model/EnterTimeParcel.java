package com.tencent.mm.plugin.remittance.bankcard.model;

import android.os.Parcel;
import android.os.Parcelable;
import wk3.d;
import wq4.eh0;

/* loaded from: classes4.dex */
public class EnterTimeParcel implements Parcelable {
    public static final Parcelable.Creator<EnterTimeParcel> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public final int f147159d;

    /* renamed from: e, reason: collision with root package name */
    public final String f147160e;

    /* renamed from: f, reason: collision with root package name */
    public final String f147161f;

    /* renamed from: g, reason: collision with root package name */
    public final int f147162g;

    /* renamed from: h, reason: collision with root package name */
    public final String f147163h;

    public EnterTimeParcel(eh0 eh0Var) {
        this.f147159d = eh0Var.f398197d;
        this.f147160e = eh0Var.f398198e;
        this.f147161f = eh0Var.f398199f;
        this.f147162g = eh0Var.f398200g;
        this.f147163h = eh0Var.f398201h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f147159d);
        parcel.writeString(this.f147160e);
        parcel.writeString(this.f147161f);
        parcel.writeInt(this.f147162g);
        parcel.writeString(this.f147163h);
    }

    public EnterTimeParcel(Parcel parcel) {
        this.f147159d = parcel.readInt();
        this.f147160e = parcel.readString();
        this.f147161f = parcel.readString();
        this.f147162g = parcel.readInt();
        this.f147163h = parcel.readString();
    }
}
