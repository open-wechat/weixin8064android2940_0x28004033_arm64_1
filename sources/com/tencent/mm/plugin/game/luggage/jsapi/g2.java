package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class g2 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f131235d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f131236e;

    /* renamed from: f */
    public final /* synthetic */ h2 f131237f;

    public g2(h2 h2Var, zc.b bVar, MMActivity mMActivity) {
        this.f131237f = h2Var;
        this.f131235d = bVar;
        this.f131236e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f131237f.hashCode() & 65535)) {
            zc.b bVar = this.f131235d;
            if (i17 == -1) {
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("gameRegionName");
                    boolean z16 = x8.f182599a;
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    HashMap map = new HashMap();
                    map.put("gameRegionName", stringExtra);
                    bVar.d(map);
                } else {
                    bVar.c("fail", null);
                }
            } else if (i17 == 1) {
                bVar.c("fail", null);
            } else {
                bVar.c("cancel", null);
            }
            this.f131236e.mmSetOnActivityResultCallback(null);
        }
    }
}
