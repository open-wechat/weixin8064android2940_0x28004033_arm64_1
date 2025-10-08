package tj4;

import com.tencent.mm.plugin.webview.ui.tools.newjsapi.v9;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f365065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f365066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f365067f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f365068g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f365069h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y2 f365070i;

    public d(String str, String str2, Map map, String str3, e eVar, y2 y2Var) {
        this.f365065d = str;
        this.f365066e = str2;
        this.f365067f = map;
        this.f365068g = str3;
        this.f365069h = eVar;
        this.f365070i = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals = this.f365065d.toUpperCase().equals("POST");
        String str = this.f365068g;
        Map map = this.f365067f;
        String str2 = this.f365066e;
        vk4.e eVarF = zEquals ? vk4.f.f(str2, map, str) : vk4.f.e(str2, map, str);
        e eVar = this.f365069h;
        y2 y2Var = this.f365070i;
        if (eVarF == null) {
            a.a(72);
            m2.j("MicroMsg.TmplWebViewJsAPi", "[doRequest]resonse is null, return", null);
            ((v9) eVar).f176456a.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(eVarF.f383993a);
        Map map2 = eVarF.f383994b;
        objArr[1] = Integer.valueOf(map2 != null ? ((HashMap) map2).size() : 0);
        m2.j("MicroMsg.TmplWebViewJsAPi", "[doRequest]resonse stats:%d, header.size:%d", objArr);
        a.a(71);
        HashMap map3 = new HashMap();
        map3.put("statusCode", Integer.valueOf(eVarF.f383993a));
        map3.put("data", eVarF.f383995c);
        if (map2 != null && ((HashMap) map2).size() > 0) {
            f.a(map2);
            map3.put("header", new JSONObject(map2).toString());
        }
        m2.j("MicroMsg.TmplWebViewJsAPi", "[doRequest]values success", null);
        ((v9) eVar).f176456a.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map3);
    }
}
