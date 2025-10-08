package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class c2 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v9 f78224a;

    public c2(v9 v9Var) {
        this.f78224a = v9Var;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        if (e2.f78237a != i16) {
            return false;
        }
        this.f78224a.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
