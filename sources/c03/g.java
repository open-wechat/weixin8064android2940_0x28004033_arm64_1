package c03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import vt2.h1;

/* loaded from: classes.dex */
public class g implements h1 {

    /* renamed from: a */
    public final /* synthetic */ h f18965a;

    public g(h hVar) {
        this.f18965a = hVar;
    }

    @Override // vt2.h1
    public void a(Map map) throws JSONException {
        m2.j("LiteAppJsApiOpenGameDetail", "JsApiOpenGameDetail fail", null);
        this.f18965a.f134947f.a("openGameDetail:fail, " + map.get("error"));
    }

    @Override // vt2.h1
    public void b(Map map) throws JSONException {
        m2.j("LiteAppJsApiOpenGameDetail", "JsApiOpenGameDetail success", null);
        map.put("err_msg", "openGameDetail:ok");
        this.f18965a.f134947f.c(map);
    }
}
