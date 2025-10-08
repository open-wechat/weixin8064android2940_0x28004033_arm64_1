package com.tencent.mm.plugin.lite.storage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        LiteAppConfigInfo liteAppConfigInfo = new LiteAppConfigInfo();
        liteAppConfigInfo.field_appId = parcel.readString();
        liteAppConfigInfo.field_signatureKey = parcel.readString();
        liteAppConfigInfo.field_packageConfigPath = parcel.readString();
        liteAppConfigInfo.field_updateTime = parcel.readLong();
        liteAppConfigInfo.field_md5 = parcel.readString();
        liteAppConfigInfo.field_dynamicConfigPath = parcel.readString();
        liteAppConfigInfo.field_iLinkVersion = parcel.readInt();
        liteAppConfigInfo.field_configJson = parcel.readString();
        return liteAppConfigInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LiteAppConfigInfo[i16];
    }
}
