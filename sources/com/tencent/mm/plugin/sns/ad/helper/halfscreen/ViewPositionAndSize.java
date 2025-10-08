package com.tencent.mm.plugin.sns.ad.helper.halfscreen;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pr3.i1;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/helper/halfscreen/ViewPositionAndSize;", "Landroid/os/Parcelable;", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ViewPositionAndSize implements Parcelable {
    public static final Parcelable.Creator<ViewPositionAndSize> CREATOR = new i1();

    /* renamed from: d */
    public final int f152942d;

    /* renamed from: e */
    public final int f152943e;

    /* renamed from: f */
    public final int f152944f;

    /* renamed from: g */
    public final int f152945g;

    public ViewPositionAndSize(int i16, int i17, int i18, int i19) {
        this.f152942d = i16;
        this.f152943e = i17;
        this.f152944f = i18;
        this.f152945g = i19;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        SnsMethodCalculate.markStartTimeMs("describeContents", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize");
        SnsMethodCalculate.markEndTimeMs("describeContents", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize");
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        SnsMethodCalculate.markStartTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize");
        o.g(out, "out");
        out.writeInt(this.f152942d);
        out.writeInt(this.f152943e);
        out.writeInt(this.f152944f);
        out.writeInt(this.f152945g);
        SnsMethodCalculate.markEndTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.ViewPositionAndSize");
    }
}
