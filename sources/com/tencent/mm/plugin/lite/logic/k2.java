package com.tencent.mm.plugin.lite.logic;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.LiteAppPackageUpdateEvent;
import com.tencent.mm.sdk.platformtools.a3;
import dl.ui;

/* loaded from: classes6.dex */
public class k2 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ String[] f135361a;

    /* renamed from: b */
    public final /* synthetic */ int f135362b;

    /* renamed from: c */
    public final /* synthetic */ double f135363c;

    public k2(m2 m2Var, String[] strArr, int i16, double d16) {
        this.f135361a = strArr;
        this.f135362b = i16;
        this.f135363c = d16;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        LiteAppPackageUpdateEvent liteAppPackageUpdateEvent = new LiteAppPackageUpdateEvent();
        ui uiVar = liteAppPackageUpdateEvent.f51817g;
        uiVar.f214252a = false;
        uiVar.f214253b = str;
        liteAppPackageUpdateEvent.e();
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", wxaLiteAppInfo.appId);
        String[] strArr = this.f135361a;
        String str = strArr[0];
        if (str != null) {
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str);
        }
        String str2 = strArr[1];
        if (str2 != null) {
            bundle.putString("query", str2);
        }
        int i17 = this.f135362b;
        if (1 == i17) {
            bundle.putBoolean("isHalfScreen", true);
            double d16 = this.f135363c;
            if (d16 != 0.0d) {
                bundle.putDouble("heightPercent", d16);
            }
        }
        if (2 != i17) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a3.f181960a, bundle, true, false, null);
        }
        LiteAppPackageUpdateEvent liteAppPackageUpdateEvent = new LiteAppPackageUpdateEvent();
        ui uiVar = liteAppPackageUpdateEvent.f51817g;
        uiVar.f214252a = true;
        uiVar.f214253b = wxaLiteAppInfo.appId;
        uiVar.f214254c = wxaLiteAppInfo.path;
        uiVar.f214255d = wxaLiteAppInfo.version;
        liteAppPackageUpdateEvent.e();
    }
}
