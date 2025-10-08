package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public class d2 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ v9 f77723a;

    public d2(e2 e2Var, v9 v9Var) {
        this.f77723a = v9Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        this.f77723a.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
