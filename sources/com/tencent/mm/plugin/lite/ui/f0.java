package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class f0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135747e;

    public f0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135747e = wxaLiteAppApiProxyUI;
        this.f135746d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        int i18 = WxaLiteAppApiProxyUI.f135671e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "startActivityForResult: %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        HashMap map = vz2.j.B;
        int i19 = this.f135746d;
        com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i19));
        if (pVar != null) {
            pVar.h(i16, i17, intent);
            map.remove(Integer.valueOf(i19));
        }
        this.f135747e.finish();
    }
}
