package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class mf implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f77326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u51.q f77328f;

    public mf(nf nfVar, l lVar, String str, u51.q qVar) {
        this.f77326d = lVar;
        this.f77327e = str;
        this.f77328f = qVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (bVar == r11.b.SUSPEND || bVar == r11.b.DESTROYED) {
            AtomicInteger atomicInteger = ia1.t0.f268858b;
            a81.i iVarA = ia1.s0.f268855a.a(str);
            if (iVarA == null) {
                return;
            }
            String str2 = this.f77327e;
            iVarA.g(iVarA.a(str2));
            HashMap map = new HashMap();
            map.put(TPReportKeys.PlayerStep.PLAYER_REASON, "interrupted");
            map.put("socketTaskId", str2);
            map.put("state", "close");
            String string = new JSONObject(map).toString();
            u51.p pVar = new u51.p();
            pVar.p(this.f77326d);
            pVar.r(string);
            u51.q qVar = this.f77328f;
            pVar.n(qVar.f369994g.a(str2));
            qVar.f369994g.b(str2);
        }
    }
}
