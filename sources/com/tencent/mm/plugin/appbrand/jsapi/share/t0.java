package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class t0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f78375a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v9 f78376b;

    public t0(x0 x0Var, v9 v9Var) {
        this.f78375a = x0Var;
        this.f78376b = v9Var;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        if (this.f78375a.f78429g != i16) {
            return false;
        }
        this.f78376b.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
