package com.tencent.tmassistantsdk.channel;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.util.Base64;
import com.tencent.tmassistantsdk.util.Cryptor;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class TMAssistantSDKChannelDataItem {
    public static final int DATEITEM_VERSION = 1;
    private static final String ENCRYPT_KEY = "&-*)Wb5_U,[^!9'+";
    public static final int IPCDATA_MIN_VERSION = 1;
    private static final String TAG = "MicroMsg.TMAssistantSDKChannelDataItem";
    public int mDBIdentity = -1;
    public String mDataItemAction;
    public long mDataItemEndTime;
    public long mDataItemStartTime;
    public int mDataItemType;
    public int mDataItemVersion;
    public String mHostPackageName;
    public String mHostUserIdentity;
    public int mHostVersion;
    public byte[] mIPCData;

    public TMAssistantSDKChannelDataItem(String str, int i16, String str2, int i17, String str3, long j16, long j17, int i18, byte[] bArr) {
        this.mHostVersion = 0;
        this.mHostUserIdentity = "";
        this.mDataItemType = 0;
        this.mDataItemAction = "";
        this.mDataItemStartTime = 0L;
        this.mDataItemEndTime = 0L;
        this.mDataItemVersion = 0;
        this.mIPCData = null;
        this.mHostPackageName = str;
        if (str == null) {
            this.mHostPackageName = "";
        }
        this.mHostVersion = i16;
        this.mHostUserIdentity = str2;
        if (str2 == null) {
            this.mHostUserIdentity = "";
        }
        this.mDataItemType = i17;
        this.mDataItemAction = str3;
        if (str3 == null) {
            this.mDataItemAction = "";
        }
        this.mDataItemStartTime = j16;
        this.mDataItemEndTime = j17;
        this.mDataItemVersion = i18;
        this.mIPCData = bArr;
    }

    public static TMAssistantSDKChannelDataItem getDataItemFromByte(byte[] bArr) throws JSONException {
        byte[] bArrDecrypt;
        String string;
        if (bArr != null && bArr.length > 0 && (bArrDecrypt = new Cryptor().decrypt(bArr, ENCRYPT_KEY.getBytes())) != null) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrDecrypt, rv.f32703b));
                String string2 = jSONObject.getString("mHostPackageName");
                int i16 = jSONObject.getInt("mHostVersion");
                String string3 = jSONObject.getString("mHostUserIdentity");
                int i17 = jSONObject.getInt("mDataItemType");
                String string4 = jSONObject.getString("mDataItemAction");
                long j16 = jSONObject.getLong("mDataItemStartTime");
                long j17 = jSONObject.getLong("mDataItemEndTime");
                int i18 = jSONObject.getInt("mDataItemVersion");
                return new TMAssistantSDKChannelDataItem(string2, i16, string3, i17, string4, j16, j17, i18, (i18 < 1 || (string = jSONObject.getString("mIPCData")) == null) ? null : Base64.decode(string, 0));
            } catch (UnsupportedEncodingException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            } catch (JSONException e17) {
                m2.n(TAG, e17, "", new Object[0]);
            }
        }
        return null;
    }

    public byte[] getBuffer() throws JSONException {
        byte[] bytes;
        byte[] bArr;
        String strEncodeToString;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mHostPackageName", this.mHostPackageName);
            jSONObject.put("mHostVersion", this.mHostVersion);
            jSONObject.put("mHostUserIdentity", this.mHostUserIdentity);
            jSONObject.put("mDataItemType", this.mDataItemType);
            jSONObject.put("mDataItemAction", this.mDataItemAction);
            jSONObject.put("mDataItemStartTime", this.mDataItemStartTime);
            jSONObject.put("mDataItemEndTime", this.mDataItemEndTime);
            jSONObject.put("mDataItemVersion", this.mDataItemVersion);
            if (this.mDataItemVersion >= 1 && (bArr = this.mIPCData) != null && (strEncodeToString = Base64.encodeToString(bArr, 0)) != null) {
                jSONObject.put("mIPCData", strEncodeToString);
            }
            String string = jSONObject.toString();
            if (string == null || (bytes = string.getBytes(rv.f32703b)) == null) {
                return null;
            }
            return new Cryptor().encrypt(bytes, ENCRYPT_KEY.getBytes());
        } catch (UnsupportedEncodingException e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return null;
        } catch (JSONException e17) {
            m2.n(TAG, e17, "", new Object[0]);
            return null;
        }
    }
}
