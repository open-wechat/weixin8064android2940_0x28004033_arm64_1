package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class b3 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172235d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f172236e;

    /* renamed from: f */
    public final /* synthetic */ c3 f172237f;

    public b3(c3 c3Var, zc.b bVar, MMActivity mMActivity) {
        this.f172237f = c3Var;
        this.f172235d = bVar;
        this.f172236e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172237f.hashCode() & 65535)) {
            zc.b bVar = this.f172235d;
            if (i17 == -1) {
                bVar.a();
            } else if (i17 != 0) {
                bVar.c("fail", null);
            } else {
                bVar.c("cancel", null);
            }
            this.f172236e.mmSetOnActivityResultCallback(null);
        }
    }
}
