package com.tencent.mm.plugin.multitask.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import d93.a;
import gl.a8;
import ht4.e0;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.eg4;

/* loaded from: classes6.dex */
public class MultiTaskInfo extends a8 implements Parcelable {
    public static final e0 A = a8.initAutoDBInfo(a8.class);
    public static final Parcelable.Creator<MultiTaskInfo> CREATOR = new a();

    public static JSONObject D0(String str, int i16) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("field_id", str);
            jSONObject.put("field_type", i16);
            return jSONObject;
        } catch (Exception e16) {
            m2.n("MicroMsg.MultiTaskInfo", e16, "convertMultiTaskToJSONObject fail, exception:%s", e16);
            return null;
        }
    }

    public eg4 E0() {
        if (this.field_showData == null) {
            this.field_showData = new eg4();
        }
        return this.field_showData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.a8, ht4.f0
    public e0 getDBInfo() {
        return A;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.field_id);
        parcel.writeInt(this.field_type);
        parcel.writeLong(this.field_createTime);
        parcel.writeLong(this.field_updateTime);
        parcel.writeString(this.field_showData.getString(0));
        parcel.writeString(this.field_showData.getString(1));
        parcel.writeString(this.field_showData.getString(2));
        parcel.writeInt(this.field_showData.getInteger(3));
        parcel.writeString(this.field_showData.getString(4));
        parcel.writeString(this.field_showData.getString(5));
        parcel.writeInt(this.field_showData.getInteger(6));
        parcel.writeInt(this.field_showData.getBoolean(7) ? 1 : 0);
        parcel.writeInt(this.field_data.length);
        parcel.writeByteArray(this.field_data);
    }
}
