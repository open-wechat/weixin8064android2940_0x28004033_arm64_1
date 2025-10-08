package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/tc;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class tc implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("key_appid");
        int i16 = bundle.getInt("key_type", -1);
        String string2 = bundle.getString("key_app_icon");
        if ((string == null || string.length() == 0) || i16 == -1) {
            if (rVar != null) {
                rVar.a(new IPCBoolean(false));
                return;
            }
            return;
        }
        com.tencent.mm.plugin.appbrand.ui.a5 a5VarBa = com.tencent.mm.plugin.appbrand.app.h9.Ba();
        if (a5VarBa != null && i16 < a5VarBa.f84275d) {
            a5VarBa.f84275d = i16;
            a5VarBa.f84277f = string;
            a5VarBa.f84278g = string2;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(true));
        }
    }
}
