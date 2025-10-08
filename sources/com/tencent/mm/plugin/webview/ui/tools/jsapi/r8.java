package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class r8 implements v9 {

    /* renamed from: d */
    public int f175253d;

    /* renamed from: e */
    public boolean f175254e = false;

    /* renamed from: f */
    public int f175255f;

    /* renamed from: g */
    public n8 f175256g;

    /* renamed from: h */
    public String f175257h;

    /* renamed from: i */
    public WeakReference f175258i;

    /* renamed from: m */
    public m8 f175259m;

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        m8 m8Var;
        Context context = (Context) this.f175258i.get();
        m8 m8Var2 = this.f175259m;
        if (m8Var2 != null && context != null) {
            if (!this.f175254e) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenMapNavigator", "onActivityResult called without msgId attached...", null);
            } else if (i16 != 33) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenMapNavigator", "onActivityResult, mismatched request_code = %d", Integer.valueOf(i16));
                ((b3) this.f175259m).a(this.f175253d, "fail");
            } else if (i17 == 4097 || i17 == 0) {
                ((b3) m8Var2).a(this.f175253d, "cancel");
            } else if (i17 == -1) {
                String stringExtra = intent.getStringExtra("selectpkg");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenMapNavigator", "onActivityResult, get null packageName", null);
                    ((b3) this.f175259m).a(this.f175253d, "fail");
                } else {
                    (bs.w.GoogleMap.h().equals(stringExtra) ? new l8(null) : bs.w.BaiduMap.h().equals(stringExtra) ? new j8(null) : bs.w.SogouMap.h().equals(stringExtra) ? new p8(null) : bs.w.AutonaviMap.h().equals(stringExtra) ? new k8(null) : new q8(null)).b(context, null, this.f175256g, this.f175257h);
                    ((b3) this.f175259m).a(this.f175253d, "ok");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenMapNavigator", "onActivityResult, not support result_code = %d", Integer.valueOf(i17));
                ((b3) this.f175259m).a(this.f175253d, "fail");
            }
        }
        if (this.f175254e && (m8Var = this.f175259m) != null) {
            d8 d8Var = (d8) ((HashMap) ((b3) m8Var).f174879a.f174911i.f175443p0).remove(Integer.valueOf(this.f175253d));
            if (d8Var != null) {
                d8Var.f174952a = null;
                d8Var.f174953b = null;
            }
        }
        this.f175254e = false;
        this.f175255f = 0;
        this.f175256g = null;
        this.f175258i = null;
        this.f175259m = null;
        this.f175257h = null;
    }
}
