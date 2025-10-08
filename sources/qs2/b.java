package qs2;

import ah0.v;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import vh4.h0;
import vh5.l;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ g f339508d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f339509e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f339508d = gVar;
        this.f339509e = jSONObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f339508d, this.f339509e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        BaseWebSearchWebView webView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        vh4.c cVar = this.f339508d.f381850a;
        if (cVar != null && (webView = cVar.getWebView()) != null) {
            String string = this.f339509e.toString();
            o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onFTSHotDataReady", string);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onFTSHotDataReady", "onFTSHotDataReady", string}, 3));
                o.f(str, "format(...)");
                v.V(new h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
