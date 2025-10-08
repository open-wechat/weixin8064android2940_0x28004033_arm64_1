package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class r0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135812e;

    public r0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16, int i17) {
        this.f135812e = wxaLiteAppApiProxyUI;
        this.f135811d = i17;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 3345) {
            HashMap map = vz2.j.f387529r;
            int i18 = this.f135811d;
            com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i18));
            if (pVar != null) {
                pVar.r();
                map.remove(Integer.valueOf(i18));
            }
            this.f135812e.finish();
        }
    }
}
