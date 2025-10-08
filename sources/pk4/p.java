package pk4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import rg0.j1;
import rj1.f0;

/* loaded from: classes6.dex */
public final class p implements p35.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f328052b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f328053c;

    public p(WebViewUI webViewUI, boolean z16, d0 d0Var) {
        this.f328051a = webViewUI;
        this.f328052b = z16;
        this.f328053c = d0Var;
    }

    @Override // p35.j
    public un4.k a() {
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        WebViewUI webViewUI = this.f328051a;
        if (!((f0) uVar).n(webViewUI.t7())) {
            return null;
        }
        un4.k kVar = new un4.k();
        un4.j jVar = new un4.j();
        jVar.p(webViewUI.t7());
        jVar.o(11);
        kVar.p(jVar);
        return kVar;
    }

    @Override // p35.j
    public String b() {
        return this.f328051a.getString(R.string.obb);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // p35.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pk4.p.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p35.j
    public int e() {
        return ((f0) ((sj1.u) j1.s(sj1.u.class))).n(this.f328051a.t7()) ? 0 : 8;
    }
}
