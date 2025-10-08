package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f170840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f170841e;

    public e(m mVar, Context context) {
        this.f170841e = mVar;
        this.f170840d = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1650, this);
        m mVar = this.f170841e;
        mVar.f170893d = null;
        LinkedList linkedList = mVar.f170894e;
        if (linkedList != null) {
            mVar.c(this.f170840d, linkedList);
            mVar.f170894e = null;
        }
    }
}
