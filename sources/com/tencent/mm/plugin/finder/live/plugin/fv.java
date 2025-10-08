package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import wq4.bq2;

/* loaded from: classes3.dex */
public final class fv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hv f106667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bq2 f106668e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(hv hvVar, bq2 bq2Var) {
        super(0);
        this.f106667d = hvVar;
        this.f106668e = bq2Var;
    }

    @Override // di5.a
    public Object invoke() {
        aj0.c cVar = this.f106667d.f106912p;
        aj0.b bVar = aj0.b.A4;
        Bundle bundle = new Bundle();
        bundle.putByteArray("PARAM_FINDER_LIVE_RECEIVE_LOGO_RESP_KEY", this.f106668e.toByteArray());
        cVar.statusChange(bVar, bundle);
        return oh5.f0.f319900a;
    }
}
