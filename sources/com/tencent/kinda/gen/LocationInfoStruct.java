package com.tencent.kinda.gen;

/* loaded from: classes10.dex */
public final class LocationInfoStruct {
    public String mCity;
    public String mCountryCode;
    public String mDistrict;
    public String mProvince;

    public LocationInfoStruct() {
    }

    public LocationInfoStruct(String str, String str2, String str3, String str4) {
        this.mProvince = str;
        this.mCity = str2;
        this.mDistrict = str3;
        this.mCountryCode = str4;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getCountryCode() {
        return this.mCountryCode;
    }

    public String getDistrict() {
        return this.mDistrict;
    }

    public String getProvince() {
        return this.mProvince;
    }

    public String toString() {
        return "LocationInfoStruct{mProvince=" + this.mProvince + ",mCity=" + this.mCity + ",mDistrict=" + this.mDistrict + ",mCountryCode=" + this.mCountryCode + "}";
    }
}
