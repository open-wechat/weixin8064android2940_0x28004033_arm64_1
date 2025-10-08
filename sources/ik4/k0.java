package ik4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes6.dex */
public final class k0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f270643a;

    public k0(t0 t0Var) {
        this.f270643a = t0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "sys:init cost:" + (kc.c() - this.f270643a.f270682c), null);
    }
}
