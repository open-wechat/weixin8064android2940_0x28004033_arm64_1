package ps2;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.ui.tools.z3;
import mh4.e2;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class m extends ob3.a implements a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f330545d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f330546e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f330547f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f330548g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f330549h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f330550i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f330545d = oh5.h.a(new k(activity, this));
        this.f330546e = oh5.h.a(new d(activity));
        this.f330547f = oh5.h.a(new i(activity));
        this.f330548g = oh5.h.a(new c(activity, this));
        this.f330549h = oh5.h.a(new j(this));
        this.f330550i = oh5.h.a(new l(activity));
    }

    public qs2.g I3() {
        return (qs2.g) ((oh5.n) this.f330548g).getValue();
    }

    public final z3 J3() {
        return (z3) ((oh5.n) this.f330546e).getValue();
    }

    public WebSearchWebView K3() {
        return (WebSearchWebView) ((oh5.n) this.f330545d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        if (!e3.f()) {
            ((FrameLayout) ((oh5.n) this.f330550i).getValue()).setVisibility(8);
            return;
        }
        I3().u("onCreate", "");
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.o0(getActivity(), new f(this));
        }
        e2.a(103, String.valueOf(es2.p.f223688d), String.valueOf(es2.p.f223687c), false, "", 0, "", false, "");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        J3().f197543b = new g(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (e3.f()) {
            ((qs2.j) ((oh5.n) this.f330549h).getValue()).e();
            K3().removeJavascriptInterface("ftsJSApi");
            K3().destroy();
        }
        J3().d();
        J3().f197543b = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        if (e3.f()) {
            I3().u("onPause", "");
        }
        J3().d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        if (e3.f()) {
            I3().u("onResume", "");
        }
        getRootView().post(new h(this));
    }
}
