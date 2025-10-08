package v51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends u51.b {
    public static final int CTRL_INDEX = 269;
    public static final String NAME = "createDownloadTask";

    /* renamed from: h, reason: collision with root package name */
    public final c f378389h;

    public d(ia1.e eVar) {
        this.f378389h = C(eVar);
    }

    public c C(ia1.e eVar) {
        return new c(eVar, this.f369994g);
    }

    @Override // c41.m
    public String a() {
        this.f378389h.getClass();
        return "downloadTaskId";
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f378389h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f378389h.getTaskId();
    }
}
