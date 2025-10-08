package com.tencent.mm.plugin.nearlife.ui;

import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class w implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ NearLifeCreatePoiUI f143525a;

    public w(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143525a = nearLifeCreatePoiUI;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        String str = addr.f66776g;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = addr.f66778i;
        if (str2 == null) {
            str2 = "";
        }
        String strConcat = str.concat(str2);
        String str3 = addr.f66779m;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = addr.f66780n;
        String strConcat2 = str3.concat(str4 != null ? str4 : "");
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143525a;
        if (x8.K0(nearLifeCreatePoiUI.f143448o.getText().toString())) {
            nearLifeCreatePoiUI.f143448o.setText(strConcat);
        }
        if (x8.K0(nearLifeCreatePoiUI.f143447n.getText().toString()) && !x8.K0(strConcat2)) {
            nearLifeCreatePoiUI.f143447n.setText(strConcat2);
        }
        nearLifeCreatePoiUI.f143444h = addr;
    }
}
