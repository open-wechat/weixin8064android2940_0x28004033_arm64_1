package com.tencent.mm.plugin.subapp.ui.gallery;

import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
public class c extends r0 {

    /* renamed from: d */
    public final /* synthetic */ j f162476d;

    public c(j jVar) {
        this.f162476d = jVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        x3.h(new b(this));
    }
}
