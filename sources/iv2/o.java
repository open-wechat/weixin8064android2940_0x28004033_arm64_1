package iv2;

import com.tencent.mm.autogen.events.LiteAppShowStatusChangeEvent;
import com.tencent.mm.plugin.game.commlib.util.g;
import com.tencent.mm.plugin.game.commlib.util.i;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.vi;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import nv2.d;
import nv2.e;
import org.json.JSONException;
import org.json.JSONObject;
import xd0.a;

/* loaded from: classes12.dex */
public class o extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        HashMap map = new HashMap();
        com.tencent.mm.plugin.game.commlib.util.e eVar = com.tencent.mm.plugin.game.commlib.util.g.f130999b;
        eVar.a();
        eVar.getClass();
        map.put("sessionId", (String) com.tencent.mm.plugin.game.commlib.util.g.f131000c.b(eVar, com.tencent.mm.plugin.game.commlib.util.e.f130997a[0]));
        long jOptLong = jSONObject.optLong(TPDownloadProxyEnum.USER_SSID);
        String url = jSONObject.optString("url");
        jSONObject.optString("liteAppPath");
        String extInfo = jSONObject.optString("liteAppReportExtInfoDict");
        if (!"".equals(extInfo)) {
            nv2.e eVar2 = nv2.e.f314821a;
            kotlin.jvm.internal.o.g(url, "url");
            kotlin.jvm.internal.o.g(extInfo, "extInfo");
            nv2.e.f314824d.put(url, extInfo);
        }
        qc.c cVar = this.f134946e;
        long j16 = cVar.f335423a;
        nv2.e.f314826f = j16;
        List list = nv2.e.f314825e;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            long j17 = cVar.f335425c;
            if (zHasNext) {
                nv2.d dVar = (nv2.d) it.next();
                if (kotlin.jvm.internal.o.b(dVar.f314815a, str) && dVar.f314819e == j16 && dVar.f314820f == j17) {
                    dVar.f314816b = System.currentTimeMillis();
                    break;
                }
            } else {
                nv2.d dVar2 = new nv2.d();
                dVar2.f314815a = str;
                dVar2.f314819e = j16;
                dVar2.f314820f = j17;
                dVar2.f314816b = System.currentTimeMillis();
                dVar2.f314817c = jOptLong;
                dVar2.f314818d = url;
                ((LinkedList) list).add(dVar2);
                if (nv2.e.f314822b == null) {
                    final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                    nv2.e.f314822b = new IListener<LiteAppShowStatusChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.luggage.report.PageTimeReport27743$registerReportListener$1
                        {
                            this.__eventId = 353844568;
                        }

                        @Override // com.tencent.mm.sdk.event.IListener
                        public boolean callback(IEvent iEvent) throws JSONException {
                            long j18;
                            LiteAppShowStatusChangeEvent event = (LiteAppShowStatusChangeEvent) iEvent;
                            o.g(event, "event");
                            vi viVar = event.f51818g;
                            if (viVar != null) {
                                Long appUuid = viVar.f214373c;
                                o.f(appUuid, "appUuid");
                                long jLongValue = appUuid.longValue();
                                Long pageId = event.f51818g.f214374d;
                                o.f(pageId, "pageId");
                                long jLongValue2 = pageId.longValue();
                                vi viVar2 = event.f51818g;
                                if (viVar2.f214375e) {
                                    for (d dVar3 : e.f314825e) {
                                        if (o.b(dVar3.f314815a, event.f51818g.f214371a) && dVar3.f314819e == jLongValue && dVar3.f314820f == jLongValue2) {
                                            dVar3.f314816b = System.currentTimeMillis();
                                        }
                                    }
                                } else {
                                    String str2 = viVar2.f214372b;
                                    if (str2 != null && !"".equals(str2)) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        for (d dVar4 : e.f314825e) {
                                            if (o.b(dVar4.f314815a, event.f51818g.f214371a) && dVar4.f314819e == jLongValue && dVar4.f314820f == jLongValue2) {
                                                String str3 = (String) e.f314824d.get(dVar4.f314818d);
                                                JSONObject jSONObject2 = new JSONObject();
                                                try {
                                                    jSONObject2.put("a8keyScene", 32);
                                                    if (!(str3 == null || str3.length() == 0)) {
                                                        jSONObject2.put("ext", str3);
                                                    }
                                                } catch (JSONException unused) {
                                                }
                                                String strD = a.d(jSONObject2.toString());
                                                q3 q3Var = i.f131004a;
                                                com.tencent.mm.plugin.game.commlib.util.e eVar3 = g.f130999b;
                                                eVar3.getClass();
                                                if (g.f131002e == null) {
                                                    synchronized (g.class) {
                                                        if (g.f131002e == null) {
                                                            g.f131002e = new g(null);
                                                        } else {
                                                            g.f131001d.c(eVar3, com.tencent.mm.plugin.game.commlib.util.e.f130997a[1], Long.valueOf(System.currentTimeMillis()));
                                                        }
                                                    }
                                                    j18 = jLongValue;
                                                    e.f314821a.a((int) ((jCurrentTimeMillis - dVar4.f314816b) / 1000), 0L, dVar4.f314817c, dVar4.f314818d, strD);
                                                } else {
                                                    g.f131001d.c(eVar3, com.tencent.mm.plugin.game.commlib.util.e.f130997a[1], Long.valueOf(System.currentTimeMillis()));
                                                    j18 = jLongValue;
                                                    e.f314821a.a((int) ((jCurrentTimeMillis - dVar4.f314816b) / 1000), 0L, dVar4.f314817c, dVar4.f314818d, strD);
                                                }
                                            } else {
                                                j18 = jLongValue;
                                            }
                                            jLongValue = j18;
                                        }
                                    }
                                }
                                return true;
                            }
                            return false;
                        }
                    };
                }
                IListener iListener = nv2.e.f314822b;
                if (iListener != null) {
                    iListener.alive();
                }
                nv2.e.f314823c.alive();
            }
        }
        this.f134947f.c(map);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
