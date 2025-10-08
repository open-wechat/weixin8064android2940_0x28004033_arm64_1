package com.tencent.liteapp.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import rc.c;

/* loaded from: classes8.dex */
public class LiteAppReferrerInfo implements Parcelable {
    public static final Parcelable.Creator<LiteAppReferrerInfo> CREATOR = new Parcelable.Creator<LiteAppReferrerInfo>() { // from class: com.tencent.liteapp.storage.LiteAppReferrerInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiteAppReferrerInfo createFromParcel(Parcel parcel) {
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            liteAppReferrerInfo.scene = LiteAppOpenScene.values()[parcel.readInt()];
            liteAppReferrerInfo.sceneId = parcel.readString();
            String string = parcel.readString();
            if (string != null && !string.isEmpty()) {
                try {
                    liteAppReferrerInfo.extraData = new JSONObject(string);
                } catch (JSONException e16) {
                    c.b(LiteAppReferrerInfo.TAG, "json parse error: ", e16.toString());
                }
            }
            String string2 = parcel.readString();
            if (string2 != null && !string2.isEmpty()) {
                try {
                    liteAppReferrerInfo.innerData = new JSONObject(string2);
                } catch (JSONException e17) {
                    c.b(LiteAppReferrerInfo.TAG, "json parse error: ", e17.toString());
                }
            }
            return liteAppReferrerInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiteAppReferrerInfo[] newArray(int i16) {
            return new LiteAppReferrerInfo[i16];
        }
    };
    public static final String KEY_LITE_APP_REFERRER_EXTRA_DATA = "LiteAppReferrerExtraData";
    public static final String KEY_LITE_APP_REFERRER_SCENE = "LiteAppReferrerScene";
    public static final String KEY_LITE_APP_REFERRER_SCENE_ID = "LiteAppReferrerSceneId";
    private static final String TAG = "WxaLiteApp.LiteAppReferrerInfo";
    public JSONObject extraData;
    public JSONObject innerData;
    public LiteAppOpenScene scene = LiteAppOpenScene.APP;
    public String sceneId = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.scene.getValue());
        jSONObject.put("sceneId", this.sceneId);
        JSONObject jSONObject2 = this.extraData;
        if (jSONObject2 != null) {
            jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject2);
        }
        JSONObject jSONObject3 = this.innerData;
        if (jSONObject3 != null) {
            jSONObject.put("innerData", jSONObject3);
        }
        return jSONObject.toString();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LiteAppReferrerInfo{scene=");
        sb6.append(this.scene);
        sb6.append(", sceneId='");
        sb6.append(this.sceneId);
        sb6.append("', extraData='");
        JSONObject jSONObject = this.extraData;
        sb6.append(jSONObject == null ? "{}" : jSONObject.toString());
        sb6.append("', innerData='");
        JSONObject jSONObject2 = this.innerData;
        sb6.append(jSONObject2 != null ? jSONObject2.toString() : "{}");
        sb6.append("'}");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.scene.ordinal());
        parcel.writeString(this.sceneId);
        JSONObject jSONObject = this.extraData;
        parcel.writeString(jSONObject == null ? "{}" : jSONObject.toString());
        JSONObject jSONObject2 = this.innerData;
        parcel.writeString(jSONObject2 != null ? jSONObject2.toString() : "{}");
    }
}
