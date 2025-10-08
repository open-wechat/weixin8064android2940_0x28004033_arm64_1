package mf;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.k2;

/* loaded from: classes12.dex */
public final class f0 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ i0 f304661d;

    public f0(i0 i0Var) {
        this.f304661d = i0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public final void onDestroy() {
        m2.j("MicroMsg.WebviewExtendSecureKeyboard", "onDestroy", null);
        k2.d().e(this.f304661d.f304676h);
    }
}
