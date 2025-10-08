package uq3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        SnsMethodCalculate.markStartTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        kotlin.jvm.internal.o.g(parcel, "parcel");
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfo = new AdJumpKefuConfirmInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        SnsMethodCalculate.markEndTimeMs("createFromParcel", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        return adJumpKefuConfirmInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        SnsMethodCalculate.markStartTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        AdJumpKefuConfirmInfo[] adJumpKefuConfirmInfoArr = new AdJumpKefuConfirmInfo[i16];
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        SnsMethodCalculate.markEndTimeMs("newArray", "com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo$Creator");
        return adJumpKefuConfirmInfoArr;
    }
}
