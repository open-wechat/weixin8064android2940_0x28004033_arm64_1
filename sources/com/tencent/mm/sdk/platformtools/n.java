package com.tencent.mm.sdk.platformtools;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class n {
    public static String a(String str) throws IOException {
        fo.d dVar = new fo.d();
        try {
            dVar.setDataSource(str);
            String strExtractMetadata = dVar.extractMetadata(5);
            try {
                dVar.release();
            } catch (IOException unused) {
            }
            m2.j("MicroMsg.SDK.BackwardSupportUtil", "getVideoTakeTime timeString " + strExtractMetadata, null);
            return strExtractMetadata;
        } catch (Exception e16) {
            m2.e("MicroMsg.SDK.BackwardSupportUtil", "getVideoLatLong setDataSource failure: " + e16.getMessage(), null);
            return null;
        }
    }
}
