package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class de extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "uploadToCommonCDN";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws NoSuchAlgorithmException {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:data is null"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadToCommonCDN", "data is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadToCommonCDN", "JsApiUploadToCommonCDN data=" + jSONObject, null);
        int iOptInt = jSONObject.optInt("appType");
        int iOptInt2 = jSONObject.optInt("fileType");
        String strOptString = jSONObject.optString("fileKey");
        String strOptString2 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        Object objOpt = jSONObject.opt("fileData");
        ByteBuffer byteBufferWrap = objOpt instanceof String ? ByteBuffer.wrap(((String) objOpt).getBytes()) : objOpt instanceof ByteBuffer ? (ByteBuffer) objOpt : null;
        String strOptString3 = jSONObject.optString("thumbFilePath");
        Object objOpt2 = jSONObject.opt("thumbFileData");
        ByteBuffer byteBufferWrap2 = objOpt2 instanceof String ? ByteBuffer.wrap(((String) objOpt2).getBytes()) : objOpt2 instanceof ByteBuffer ? (ByteBuffer) objOpt2 : null;
        boolean zOptBoolean = jSONObject.optBoolean("isStorageMode");
        int iOptInt3 = jSONObject.optInt("snsUploadVersion");
        String strOptString4 = jSONObject.optString("action");
        if (TextUtils.isEmpty(strOptString2) && byteBufferWrap == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiUploadToCommonCDN", "filePath and fileData invalid", null);
            t8Var.a(i16, o("fail:filePath and fileData invalid"));
            return;
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            com.tencent.mm.vfs.r6 absoluteFile = t8Var.getRuntime().Z().getAbsoluteFile(strOptString2);
            strOptString2 = absoluteFile == null ? "" : absoluteFile.o();
            if (strOptString2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiUploadToCommonCDN", "get full file path fail: ".concat(strOptString2), null);
                t8Var.a(i16, o("fail:get full file path fail"));
                return;
            }
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            com.tencent.mm.vfs.r6 absoluteFile2 = t8Var.getRuntime().Z().getAbsoluteFile(strOptString3);
            strOptString3 = absoluteFile2 == null ? "" : absoluteFile2.o();
            if (strOptString3.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiUploadToCommonCDN", "get full thumb file path fail: " + strOptString2, null);
                t8Var.a(i16, o("fail:get full thumb file path fail"));
                return;
            }
        }
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = rj.k.g(strOptString2.getBytes());
        }
        Bundle bundle = new Bundle();
        bundle.putInt("appType", iOptInt);
        bundle.putInt("fileType", iOptInt2);
        bundle.putString("fileKey", strOptString);
        bundle.putString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strOptString2);
        bundle.putBoolean("isCancel", strOptString4.equals("cancel"));
        if (byteBufferWrap != null) {
            byte[] bArr = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr);
            oh5.l lVarB = v31.b.f377998a.b(bArr);
            if (((Boolean) lVarB.f319907d).booleanValue()) {
                bundle.putString("fileDataKey", (String) lVarB.f319908e);
            } else {
                bundle.putByteArray("fileData", bArr);
            }
        }
        bundle.putString("thumbFilePath", strOptString3);
        if (byteBufferWrap2 != null) {
            byte[] bArr2 = new byte[byteBufferWrap2.remaining()];
            byteBufferWrap2.get(bArr2);
            oh5.l lVarB2 = v31.b.f377998a.b(bArr2);
            if (((Boolean) lVarB2.f319907d).booleanValue()) {
                bundle.putString("thumbFileDataKey", (String) lVarB2.f319908e);
            } else {
                bundle.putByteArray("thumbFileData", bArr2);
            }
        }
        bundle.putBoolean("isStorageMode", zOptBoolean);
        bundle.putInt("snsUploadVersion", iOptInt3);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, ce.class, new ae(this, t8Var, i16));
    }
}
