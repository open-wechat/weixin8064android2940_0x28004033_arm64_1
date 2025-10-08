package com.tencent.mm.plugin.game.luggage;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class l1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f131392d;

    public l1(m1 m1Var) {
        this.f131392d = m1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        boolean z16 = bundle.getBoolean("preload_success");
        boolean z17 = bundle.getBoolean("has_preload");
        m1 m1Var = this.f131392d;
        if (m1Var != null) {
            m1Var.a(z17, z16);
        }
    }
}
