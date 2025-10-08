package ik4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes6.dex */
public final class j0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f270641a;

    public j0(t0 t0Var) {
        this.f270641a = t0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "load wxjs cost:" + (kc.c() - this.f270641a.f270682c), null);
    }
}
