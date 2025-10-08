package com.tencent.mm.mj_publisher.finder.shoot_composing.beautify;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import yq0.w2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/beautify/LegacyBeautyPartDescWrapper;", "Landroid/os/Parcelable;", "CREATOR", "yq0/w2", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class LegacyBeautyPartDescWrapper implements Parcelable {
    public static final w2 CREATOR = new w2(null);

    /* renamed from: d */
    public final MJBeautyAdjustmentDesc f65520d;

    public LegacyBeautyPartDescWrapper(Parcel parcel) {
        o.g(parcel, "parcel");
        MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc = new MJBeautyAdjustmentDesc();
        mJBeautyAdjustmentDesc.setSkinSmoothness(parcel.readFloat());
        mJBeautyAdjustmentDesc.setTwowayBrightRate(parcel.readFloat());
        mJBeautyAdjustmentDesc.setFaceSlimness(parcel.readFloat());
        mJBeautyAdjustmentDesc.setEyeEnhancement(parcel.readFloat());
        mJBeautyAdjustmentDesc.setNoseShrinkage(parcel.readFloat());
        mJBeautyAdjustmentDesc.setSmileFoldReduction(parcel.readFloat());
        mJBeautyAdjustmentDesc.setLipShape(parcel.readFloat());
        mJBeautyAdjustmentDesc.setEyeDistanceFactor(parcel.readFloat());
        mJBeautyAdjustmentDesc.setCheekboneShrinkage(parcel.readFloat());
        mJBeautyAdjustmentDesc.setInnerEyeCorner(parcel.readFloat());
        this.f65520d = mJBeautyAdjustmentDesc;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc = this.f65520d;
        parcel.writeFloat(mJBeautyAdjustmentDesc.getSkinSmoothness());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getTwowayBrightRate());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getFaceSlimness());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getEyeEnhancement());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getNoseShrinkage());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getSmileFoldReduction());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getLipShape());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getEyeDistanceFactor());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getCheekboneShrinkage());
        parcel.writeFloat(mJBeautyAdjustmentDesc.getInnerEyeCorner());
    }
}
