package w91;

import android.view.View;
import bv4.n0;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.v6;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.b1;
import tk0.a0;

/* loaded from: classes8.dex */
public final class h extends j23.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f389875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f389876b;

    public h(l lVar, p pVar) {
        this.f389875a = lVar;
        this.f389876b = pVar;
    }

    @Override // j23.a, j23.h
    /* renamed from: c */
    public void b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        super.b(view);
        q qVar = (q) this.f389875a.f389888d.get(Integer.valueOf(view.hashCode()));
        p pVar = this.f389876b;
        if (qVar != null) {
            tk0.r rVar = (tk0.r) n0.c(tk0.r.class);
            String str = qVar.f389906a;
            String strA = qVar.f389907b.a();
            String str2 = qVar.f389908c;
            ((a0) rVar).da(str, strA, str2, tk0.a.f365085g, true, str2, b1.d(new oh5.l("appId", pVar.f389899a)));
            qVar.f389909d = false;
        }
        m2.j("MagicAdMiniProgramInstaller", "maliCrash onRequestHide", null);
        ((v6) pVar.f389900b).c();
    }

    @Override // j23.a, j23.h
    /* renamed from: d */
    public void a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        super.a(view);
        q qVar = (q) this.f389875a.f389888d.get(Integer.valueOf(view.hashCode()));
        if (qVar != null) {
            p pVar = this.f389876b;
            tk0.r rVar = (tk0.r) n0.c(tk0.r.class);
            String str = qVar.f389906a;
            String strA = qVar.f389907b.a();
            String str2 = qVar.f389908c;
            ((a0) rVar).da(str, strA, str2, tk0.a.f365084f, true, str2, b1.d(new oh5.l("appId", pVar.f389899a)));
            qVar.f389909d = true;
        }
        m2.j("MagicAdMiniProgramInstaller", "maliCrash onRequestShow", null);
        v6 v6Var = (v6) this.f389876b.f389900b;
        MagicBrush magicBrushA = v6Var.a();
        if (magicBrushA != null) {
            magicBrushA.e();
        }
        m2.j("MicroMsg.AppBrandRuntimeWC", "MagicAdMiniProgramInstaller[%s], onShowMBAD, mb: %s", v6Var.f85396a.f84054b.f70470m, magicBrushA);
    }
}
