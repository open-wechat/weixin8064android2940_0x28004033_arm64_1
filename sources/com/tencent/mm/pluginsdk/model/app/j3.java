package com.tencent.mm.pluginsdk.model.app;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes9.dex */
public class j3 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null || !z9.f182649a.equals(com.tencent.mm.ipcinvoker.y.a())) {
            return;
        }
        String string = bundle.getString("appId");
        String string2 = bundle.getString("extInfo");
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        m mVarJ = w.j(string, true);
        if (mVarJ == null) {
            return;
        }
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = string2;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = string2;
        boolean zMa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(com.tencent.mm.sdk.platformtools.a3.f181960a, mVarJ.field_appId, wXMediaMessage, 2, null, null);
        if (rVar != null) {
            rVar.a(new IPCBoolean(zMa));
        }
    }
}
