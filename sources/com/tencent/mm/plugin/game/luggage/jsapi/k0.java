package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

@ve0.a
/* loaded from: classes.dex */
class k0 implements com.tencent.mm.ipcinvoker.j {
    private k0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        xi4.a aVarA = xi4.c.c().a(bundle.getString("appId"), bundle.getString("key"));
        Bundle bundle2 = new Bundle();
        bundle2.putString("value", aVarA.field_value);
        bundle2.putString("weight", aVarA.field_weight);
        bundle2.putLong("expireTime", aVarA.field_expireTime - (System.currentTimeMillis() / 1000));
        bundle2.putString(DownloadInfo.FILENAME, aVarA.field_localFile);
        rVar.a(bundle2);
    }
}
