package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172426d;

    /* renamed from: e */
    public final /* synthetic */ u f172427e;

    public t(u uVar, zc.b bVar) {
        this.f172427e = uVar;
        this.f172426d = bVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172427e.hashCode() & 65535)) {
            HashMap map = new HashMap();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("card_list");
                boolean z16 = x8.f182599a;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                map.put("card_list", stringExtra);
            }
            zc.b bVar = this.f172426d;
            if (i17 == -1) {
                bVar.d(map);
                return;
            }
            if ((intent != null ? intent.getIntExtra("result_code", 2) : 2) == 2) {
                bVar.b("fail", map);
            } else {
                bVar.b("cancel", map);
            }
        }
    }
}
