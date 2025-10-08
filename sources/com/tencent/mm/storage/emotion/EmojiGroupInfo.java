package com.tencent.mm.storage.emotion;

import android.os.Parcel;
import android.os.Parcelable;
import gl.p2;
import ht4.e0;
import uu4.c;
import vj.a7;
import wq4.gg0;

/* loaded from: classes10.dex */
public class EmojiGroupInfo extends p2 implements Parcelable, a7 {
    public static final e0 F1 = p2.initAutoDBInfo(EmojiGroupInfo.class);
    public static final Parcelable.Creator<EmojiGroupInfo> CREATOR = new c();

    public EmojiGroupInfo() {
    }

    public void D0(String str) {
        this.field_packGrayIconUrl = str;
    }

    public void E0(long j16) {
        this.field_lastUseTime = j16;
    }

    public void F0(String str) {
        this.field_packIconUrl = str;
    }

    public void G0(String str) {
        this.field_packName = str;
    }

    public void I0(int i16) {
        this.field_packStatus = i16;
    }

    public void J0(String str) {
        this.field_productID = str;
    }

    public void K0(int i16) {
        this.field_status = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.p2, ht4.f0
    public e0 getDBInfo() {
        return F1;
    }

    public void setType(int i16) {
        this.field_type = i16;
    }

    public String toString() {
        return "field_productID:" + this.field_productID + "\nfield_packIconUrl:" + this.field_packIconUrl + "\nfield_packGrayIconUrl:" + this.field_packGrayIconUrl + "\nfield_packCoverUrl:" + this.field_packCoverUrl + "\nfield_packName:" + this.field_packName + "\nfield_packDesc:" + this.field_packDesc + "\nfield_packAuthInfo:" + this.field_packAuthInfo + "\nfield_packPrice:" + this.field_packPrice + "\nfield_packType:" + this.field_packType + "\nfield_packFlag:" + this.field_packFlag + "\nfield_packExpire:" + this.field_packExpire + "\nfield_packTimeStamp:" + this.field_packTimeStamp + "\nfield_packCopyright:" + this.field_packCopyright + "\nfield_type:" + this.field_type + "\nfield_status:" + this.field_status + "\nfield_sort:" + this.field_sort + "\nfield_lastUseTime:" + this.field_lastUseTime + "\nfield_packStatus:" + this.field_packStatus + "\nfield_recommand:" + this.field_recommand + "\nfield_sync:" + this.field_sync + "\nfield_idx:" + this.field_idx + "\nfield_BigIconUrl:" + this.field_BigIconUrl + "\nfield_MutiLanName:" + this.field_MutiLanName + "\nfield_count:" + this.field_count + "\n";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.field_productID);
        parcel.writeString(this.field_packIconUrl);
        parcel.writeString(this.field_packGrayIconUrl);
        parcel.writeString(this.field_packCoverUrl);
        parcel.writeString(this.field_packName);
        parcel.writeString(this.field_packDesc);
        parcel.writeString(this.field_packAuthInfo);
        parcel.writeString(this.field_packPrice);
        parcel.writeInt(this.field_packType);
        parcel.writeInt(this.field_packFlag);
        parcel.writeLong(this.field_packExpire);
        parcel.writeLong(this.field_packTimeStamp);
        parcel.writeString(this.field_packCopyright);
        parcel.writeInt(this.field_type);
        parcel.writeInt(this.field_status);
        parcel.writeInt(this.field_sort);
        parcel.writeLong(this.field_lastUseTime);
        parcel.writeInt(this.field_packStatus);
        parcel.writeInt(this.field_flag);
        parcel.writeInt(this.field_recommand);
        parcel.writeInt(this.field_sync);
        parcel.writeInt(this.field_idx);
        parcel.writeString(this.field_BigIconUrl);
        parcel.writeString(this.field_MutiLanName);
        parcel.writeInt(this.field_recommandType);
        parcel.writeString(this.field_lang);
        parcel.writeString(this.field_recommandWord);
        parcel.writeInt(this.field_buttonType);
        parcel.writeInt(this.field_count);
        parcel.writeLong(this.systemRowid);
        parcel.writeString(this.field_ipKey);
    }

    public gg0 y0() {
        gg0 gg0Var = new gg0();
        gg0Var.f399871d = this.field_productID;
        gg0Var.f399872e = this.field_packGrayIconUrl;
        gg0Var.f399873f = this.field_packName;
        gg0Var.f399874g = this.field_packDesc;
        gg0Var.f399875h = this.field_packAuthInfo;
        String str = this.field_packPrice;
        gg0Var.f399876i = str;
        gg0Var.f399877m = this.field_packType;
        gg0Var.f399878n = this.field_packFlag;
        gg0Var.f399879o = this.field_packCoverUrl;
        gg0Var.f399880p = (int) this.field_packExpire;
        gg0Var.f399881q = this.field_packCopyright;
        gg0Var.f399882r = (int) this.field_packTimeStamp;
        gg0Var.f399884t = str;
        return gg0Var;
    }

    public EmojiGroupInfo(Parcel parcel) {
        this.field_productID = parcel.readString();
        this.field_packIconUrl = parcel.readString();
        this.field_packGrayIconUrl = parcel.readString();
        this.field_packCoverUrl = parcel.readString();
        this.field_packName = parcel.readString();
        this.field_packDesc = parcel.readString();
        this.field_packAuthInfo = parcel.readString();
        this.field_packPrice = parcel.readString();
        this.field_packType = parcel.readInt();
        this.field_packFlag = parcel.readInt();
        this.field_packExpire = parcel.readLong();
        this.field_packTimeStamp = parcel.readLong();
        this.field_packCopyright = parcel.readString();
        this.field_type = parcel.readInt();
        this.field_status = parcel.readInt();
        this.field_sort = parcel.readInt();
        this.field_lastUseTime = parcel.readLong();
        this.field_packStatus = parcel.readInt();
        this.field_flag = parcel.readInt();
        this.field_recommand = parcel.readInt();
        this.field_sync = parcel.readInt();
        this.field_idx = parcel.readInt();
        this.field_BigIconUrl = parcel.readString();
        this.field_MutiLanName = parcel.readString();
        this.field_recommandType = parcel.readInt();
        this.field_lang = parcel.readString();
        this.field_recommandWord = parcel.readString();
        this.field_buttonType = parcel.readInt();
        this.field_count = parcel.readInt();
        this.systemRowid = parcel.readLong();
        this.field_ipKey = parcel.readString();
    }
}
