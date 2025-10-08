package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class e0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135742e;

    public e0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135742e = wxaLiteAppApiProxyUI;
        this.f135741d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        int i18 = WxaLiteAppApiProxyUI.f135671e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "startActivityForResult: %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        HashMap map = vz2.j.f387535x;
        int i19 = this.f135741d;
        com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i19));
        if (pVar != null) {
            pVar.u(i16, i17, intent);
            map.remove(Integer.valueOf(i19));
        }
        this.f135742e.finish();
    }
}
