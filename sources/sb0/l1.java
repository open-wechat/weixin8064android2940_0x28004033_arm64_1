package sb0;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f354340d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(WeakReference weakReference) {
        super(1);
        this.f354340d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject result = (JSONObject) obj;
        kotlin.jvm.internal.o.g(result, "result");
        BaseWebSearchWebView baseWebSearchWebView = (BaseWebSearchWebView) this.f354340d.get();
        if (baseWebSearchWebView != null) {
            ah0.v.V(new k1(result, baseWebSearchWebView));
        }
        return oh5.f0.f319900a;
    }
}
