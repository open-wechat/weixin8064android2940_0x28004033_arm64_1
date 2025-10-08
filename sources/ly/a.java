package ly;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.s5;
import i40.f0;
import oq4.l;

/* loaded from: classes7.dex */
public final class a implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s5 f301305a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ np.a f301306b;

    public a(s5 s5Var, np.a aVar) {
        this.f301305a = s5Var;
        this.f301306b = aVar;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("ECS_O.Router.LiteApp", "start liteApp fail", null);
        s5 s5Var = this.f301305a;
        String str = s5Var.f244164h[4] ? s5Var.f244163g : "";
        if (str == null || str.length() == 0) {
            return;
        }
        m2.e("ECS_O.Router.LiteApp", "start liteApp fail go default_url", null);
        Context context = this.f301306b.f313045a;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", s5Var.f244164h[4] ? s5Var.f244163g : "");
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("ECS_O.Router.LiteApp", "start liteApp success", null);
    }
}
