package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes6.dex */
public final class a6 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c6 f135003a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v9 f135004b;

    public a6(c6 c6Var, v9 v9Var) {
        this.f135003a = c6Var;
        this.f135004b = v9Var;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        if (this.f135003a.f135016a != i16) {
            return false;
        }
        this.f135004b.mmOnActivityResult(i16, i17, intent);
        return true;
    }
}
