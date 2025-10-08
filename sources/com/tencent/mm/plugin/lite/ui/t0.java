package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135822e;

    public t0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135822e = wxaLiteAppApiProxyUI;
        this.f135821d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        HashMap map = vz2.j.f387533v;
        int i18 = this.f135821d;
        com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i18));
        if (pVar != null) {
            pVar.l(0, i17, intent);
            map.remove(Integer.valueOf(i18));
        }
        this.f135822e.finish();
    }
}
