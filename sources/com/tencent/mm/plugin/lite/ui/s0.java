package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import java.util.HashMap;

/* loaded from: classes.dex */
public class s0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f135815a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135816b;

    public s0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135816b = wxaLiteAppApiProxyUI;
        this.f135815a = i16;
    }

    @Override // com.tencent.mm.ui.rc
    public void a(int i16, Intent intent) {
        HashMap map = vz2.j.f387531t;
        int i17 = this.f135815a;
        com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i17));
        if (pVar != null) {
            pVar.g(0, i16, intent);
            map.remove(Integer.valueOf(i17));
        }
        this.f135816b.finish();
    }
}
