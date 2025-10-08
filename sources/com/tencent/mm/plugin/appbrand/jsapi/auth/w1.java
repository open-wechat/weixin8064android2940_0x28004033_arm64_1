package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class w1 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ y1 f75301d;

    /* renamed from: e */
    public final /* synthetic */ t8 f75302e;

    /* renamed from: f */
    public final /* synthetic */ int f75303f;

    public w1(y1 y1Var, t8 t8Var, int i16) {
        this.f75301d = y1Var;
        this.f75302e = t8Var;
        this.f75303f = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        y1 y1Var = this.f75301d;
        if (y1Var.f75329g == i16) {
            y1.C(y1Var, intent, this.f75302e, this.f75303f, i17);
        }
    }
}
