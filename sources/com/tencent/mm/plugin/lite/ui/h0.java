package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class h0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135759e;

    public h0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135759e = wxaLiteAppApiProxyUI;
        this.f135758d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        vz2.j.e(this.f135758d, 0, i17, intent);
        this.f135759e.finish();
    }
}
