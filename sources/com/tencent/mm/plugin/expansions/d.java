package com.tencent.mm.plugin.expansions;

import android.content.res.AssetManager;

/* loaded from: classes11.dex */
public class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f94201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lz.a f94202b;

    public d(f fVar, lz.a aVar) {
        this.f94201a = fVar;
        this.f94202b = aVar;
    }

    @Override // com.tencent.mm.plugin.expansions.e
    public void onSuccess(String str) {
        h0 h0VarC = h0.c();
        f fVar = this.f94201a;
        fVar.f94204e = h0VarC;
        fVar.f94203d.countDown();
        lz.a aVar = this.f94202b;
        if (aVar != null) {
            AssetManager assetManager = Delivery.sBehavior.getAssets();
            kotlin.jvm.internal.o.g(assetManager, "assetManager");
            di5.l lVar = ((u) aVar).f94230a.f94232a;
            if (lVar != null) {
                lVar.invoke(assetManager);
            }
        }
    }
}
