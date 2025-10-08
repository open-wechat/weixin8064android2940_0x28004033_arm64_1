package j52;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b5 implements vc2.b {

    /* renamed from: d */
    public final /* synthetic */ d5 f276923d;

    public b5(d5 d5Var) {
        this.f276923d = d5Var;
    }

    @Override // vc2.b
    public void a0(uc2.a verifyData) {
        kotlin.jvm.internal.o.g(verifyData, "verifyData");
        Intent intent = new Intent();
        d5 d5Var = this.f276923d;
        d5Var.f276966i = true;
        HashMap map = d5Var.f276965h;
        int i16 = verifyData.f372062a + 194735;
        map.put(Integer.valueOf(i16), verifyData);
        intent.putExtra("open_custom_style_url", true);
        intent.putExtra("forceHideShare", true);
        intent.putExtra("show_native_web_view", true);
        intent.putExtra("rawUrl", verifyData.f372064c);
        intent.putExtra("screen_orientation", 1);
        oq4.l.n(d5Var.getContext(), "webview", ".ui.tools.WebViewUI", intent, i16);
    }

    @Override // vc2.b
    public void l0(int i16, long j16, di5.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(us4.m.b(this.f276923d.getActivity()), null, null, new a5(this.f276923d, j16, callback, null), 3, null);
    }
}
