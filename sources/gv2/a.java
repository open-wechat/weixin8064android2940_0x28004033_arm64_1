package gv2;

import com.tencent.mm.plugin.game.luggage.p1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import zc.o0;

/* loaded from: classes6.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        HashMap map = p1.f131450a;
        map.size();
        m2.j("MicroMsg.PreloadGameWebCoreHelp", "MultiWebView-Trace destroy 1 webView for GameCenter", null);
        for (o0 o0Var : map.values()) {
            o0Var.k();
            we.b bVar = o0Var.f443429i;
            if (bVar != null) {
                bVar.destroy();
            }
        }
        map.clear();
        return false;
    }
}
