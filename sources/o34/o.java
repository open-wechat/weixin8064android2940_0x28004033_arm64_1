package o34;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import pk0.f0;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f316355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f316355d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        final b0 b0Var = b0.f50648d;
        final p pVar = this.f316355d;
        return new IListener<WebViewUIDestroyEvent>(b0Var) { // from class: com.tencent.mm.plugin.surface.magiclivecard.mb.MagicLiveCardService$webViewUIDestroyEventEventListener$2$1
            {
                this.__eventId = -1681666147;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                f0 f0Var;
                WebViewUIDestroyEvent event = (WebViewUIDestroyEvent) iEvent;
                o.g(event, "event");
                m2.j("MicroMsg.SurfaceApp.MagicLiveCardService", "webview destroy!", null);
                for (Map.Entry entry : pVar.f327893p.entrySet()) {
                    if (entry != null && (f0Var = (f0) entry.getValue()) != null) {
                        f0Var.i();
                    }
                }
                return false;
            }
        };
    }
}
