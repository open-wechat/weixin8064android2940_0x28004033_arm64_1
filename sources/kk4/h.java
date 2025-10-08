package kk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class h extends com.tencent.mm.plugin.wepkg.event.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f291052a;

    public h(q qVar) {
        this.f291052a = qVar;
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void c() {
        q qVar = this.f291052a;
        m2.j("MicroMsg.GameFloatWebView", "float page, reload url:%s from net", qVar.f291088j);
        MMWebView mMWebView = qVar.f291081c;
        if (mMWebView == null || mMWebView.getParent() == null || qVar.f291087i == null || x8.K0(qVar.f291088j)) {
            return;
        }
        qVar.f291081c.stopLoading();
        qVar.f291081c.loadUrl(qVar.f291087i.f177390w);
    }
}
