package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public class i5 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172312d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f172313e;

    /* renamed from: f */
    public final /* synthetic */ j5 f172314f;

    public i5(j5 j5Var, zc.b bVar, MMActivity mMActivity) {
        this.f172314f = j5Var;
        this.f172312d = bVar;
        this.f172313e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172314f.hashCode() & 65535)) {
            zc.b bVar = this.f172312d;
            if (i17 == -1) {
                bVar.a();
            } else {
                bVar.c("cancel", null);
            }
            this.f172313e.mmSetOnActivityResultCallback(null);
        }
    }
}
