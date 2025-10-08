package com.tencent.liteapp.storage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class WxaLiteAppBaselibInfo implements Parcelable {
    public static final Parcelable.Creator<WxaLiteAppBaselibInfo> CREATOR = new Parcelable.Creator<WxaLiteAppBaselibInfo>() { // from class: com.tencent.liteapp.storage.WxaLiteAppBaselibInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WxaLiteAppBaselibInfo createFromParcel(Parcel parcel) {
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = new WxaLiteAppBaselibInfo();
            wxaLiteAppBaselibInfo.majorVersion = parcel.readString();
            wxaLiteAppBaselibInfo.url = parcel.readString();
            wxaLiteAppBaselibInfo.f27544md5 = parcel.readString();
            wxaLiteAppBaselibInfo.signatureKey = parcel.readString();
            wxaLiteAppBaselibInfo.path = parcel.readString();
            wxaLiteAppBaselibInfo.type = parcel.readString();
            wxaLiteAppBaselibInfo.patchId = parcel.readString();
            wxaLiteAppBaselibInfo.version = parcel.readString();
            wxaLiteAppBaselibInfo.iLinkVersion = parcel.readInt();
            wxaLiteAppBaselibInfo.updateTime = parcel.readLong();
            wxaLiteAppBaselibInfo.lastUseTime = parcel.readLong();
            return wxaLiteAppBaselibInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WxaLiteAppBaselibInfo[] newArray(int i16) {
            return new WxaLiteAppBaselibInfo[i16];
        }
    };
    public static final String KEY_LITE_APP_BASE_LIB = "LiteAppBaselib";
    public static final String KEY_LITE_APP_BASE_LIB_LIST = "LiteAppBaselibList";
    public static final String KEY_MAJOR_VERSION = "majorVersion";
    public static final String TYPE_BUNDLE = "bundle";
    public static final String TYPE_DEBUG = "debug";
    public static final String TYPE_RELEASE = "release";
    public static final String TYPE_TEST = "test";
    public int iLinkVersion;
    public long lastUseTime;
    public String majorVersion;

    /* renamed from: md5, reason: collision with root package name */
    public String f27544md5;
    public String patchId;
    public String path;
    public String signatureKey;
    public String type;
    public long updateTime;
    public String url;
    public String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isDebug() {
        return "debug".equalsIgnoreCase(this.type);
    }

    public String toString() {
        return "WxaLiteAppBaseLibInfo{majorVersion='" + this.majorVersion + "', url='" + this.url + "', md5='" + this.f27544md5 + "', signatureKey='" + this.signatureKey + "', path='" + this.path + "', type='" + this.type + "', patchId='" + this.patchId + "', version='" + this.version + "', iLinkVersion='" + this.iLinkVersion + "', updateTime=" + this.updateTime + ", lastUseTime=" + this.lastUseTime + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.majorVersion);
        parcel.writeString(this.url);
        parcel.writeString(this.f27544md5);
        parcel.writeString(this.signatureKey);
        parcel.writeString(this.path);
        parcel.writeString(this.type);
        parcel.writeString(this.patchId);
        parcel.writeString(this.version);
        parcel.writeInt(this.iLinkVersion);
        parcel.writeLong(this.updateTime);
        parcel.writeLong(this.lastUseTime);
    }
}
