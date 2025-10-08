package v51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends u51.c {
    public static final int CTRL_INDEX = 269;
    public static final String NAME = "createDownloadTaskAsync";

    /* renamed from: h, reason: collision with root package name */
    public final c f378390h;

    public e(ia1.e eVar) {
        this.f378390h = new c(eVar, this.f370009g);
    }

    @Override // c41.m
    public String a() {
        this.f378390h.getClass();
        return "downloadTaskId";
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f378390h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f378390h.getTaskId();
    }
}
