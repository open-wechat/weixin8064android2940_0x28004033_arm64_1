package ti4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f364799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f364800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f364799d = lVar;
        this.f364800e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f364799d, this.f364800e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        BaseWebSearchWebView webView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.g gVar = l.f364831d;
        o oVarI = this.f364799d.i();
        if (oVarI != null && (webView = oVarI.getWebView()) != null) {
            String params = this.f364800e;
            kotlin.jvm.internal.o.g(params, "params");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onFinderItemDetailReady", params);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onFinderItemDetailReady", "onFinderItemDetailReady", params}, 3));
                kotlin.jvm.internal.o.f(str, "format(...)");
                ah0.v.V(new vh4.h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
        return oh5.f0.f319900a;
    }
}
