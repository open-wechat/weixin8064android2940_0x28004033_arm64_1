package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(jb jbVar) {
        super(0);
        this.f71065d = jbVar;
    }

    @Override // di5.a
    public Object invoke() {
        h8 h8Var;
        x3 x3Var = (x3) this.f71065d.f71228f.get(ModulePkgInfo.MAIN_MODULE_NAME);
        if (x3Var == null || (h8Var = x3Var.f71639d) == null) {
            return null;
        }
        return h8Var.j();
    }
}
