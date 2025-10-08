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
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f339519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f339520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f339519d = gVar;
        this.f339520e = jSONObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f339519d, this.f339520e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        BaseWebSearchWebView webView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        vh4.c cVar = this.f339519d.f381850a;
        if (cVar != null && (webView = cVar.getWebView()) != null) {
            String string = this.f339520e.toString();
            o.f(string, "toString(...)");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onActivityStateChanged", string);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onActivityStateChanged", "onActivityStateChanged", string}, 3));
                o.f(str, "format(...)");
                v.V(new h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
        return f0.f319900a;
    }
}
