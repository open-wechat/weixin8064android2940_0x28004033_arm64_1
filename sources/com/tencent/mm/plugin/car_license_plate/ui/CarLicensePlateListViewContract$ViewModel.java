package com.tencent.mm.plugin.car_license_plate.ui;

import am1.c1;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.p0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListViewContract$ViewModel", "Landroid/os/Parcelable;", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CarLicensePlateListViewContract$ViewModel implements Parcelable {
    public static final Parcelable.Creator<CarLicensePlateListViewContract$ViewModel> CREATOR = new c1();

    /* renamed from: d, reason: collision with root package name */
    public MMCarLicensePlateInfo f89253d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f89254e;

    /* renamed from: f, reason: collision with root package name */
    public String f89255f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f89256g;

    public CarLicensePlateListViewContract$ViewModel(MMCarLicensePlateInfo mMCarLicensePlateInfo, boolean z16, String str, boolean z17) {
        this.f89253d = mMCarLicensePlateInfo;
        this.f89254e = z16;
        this.f89255f = str;
        this.f89256g = z17;
    }

    public final void a(String plate) {
        o.g(plate, "plate");
        if (o.b(null, this.f89253d)) {
            MMCarLicensePlateInfo mMCarLicensePlateInfo = new MMCarLicensePlateInfo(null, null, false, 0, 15, null);
            mMCarLicensePlateInfo.f89234d.add(plate);
            this.f89253d = mMCarLicensePlateInfo;
        } else {
            MMCarLicensePlateInfo mMCarLicensePlateInfo2 = this.f89253d;
            o.d(mMCarLicensePlateInfo2);
            mMCarLicensePlateInfo2.f89234d.add(plate);
        }
    }

    public final void b(List list) {
        if (o.b(null, this.f89253d)) {
            this.f89253d = new MMCarLicensePlateInfo(null, null, false, 0, 15, null);
        }
        MMCarLicensePlateInfo mMCarLicensePlateInfo = this.f89253d;
        o.d(mMCarLicensePlateInfo);
        ArrayList arrayList = mMCarLicensePlateInfo.f89234d;
        arrayList.clear();
        if (list == null) {
            list = p0.f327427d;
        }
        arrayList.addAll(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        MMCarLicensePlateInfo mMCarLicensePlateInfo = this.f89253d;
        if (mMCarLicensePlateInfo == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            mMCarLicensePlateInfo.writeToParcel(out, i16);
        }
        out.writeInt(this.f89254e ? 1 : 0);
        out.writeString(this.f89255f);
        out.writeInt(this.f89256g ? 1 : 0);
    }
}
