package c81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.webview.k f20722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(v0 v0Var, com.tencent.mm.plugin.appbrand.jsapi.webview.k kVar) {
        super(0);
        this.f20721d = v0Var;
        this.f20722e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f20721d.C1(), "revertTrans done", null);
        com.tencent.mm.plugin.appbrand.jsapi.webview.k kVar = this.f20722e;
        if (kVar != null) {
            kVar.onDone();
        }
        return oh5.f0.f319900a;
    }
}
