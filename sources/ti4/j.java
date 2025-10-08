package ti4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class j implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f364828a;

    public j(l lVar) {
        this.f364828a = lVar;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "JsApiOpenLiteApp fail", null);
        this.f364828a.l(false);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.WebSearch.BaseWebSearchJSApi", "JsApiOpenLiteApp success", null);
        this.f364828a.l(true);
    }
}
