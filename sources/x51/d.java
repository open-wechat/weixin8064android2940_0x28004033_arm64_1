package x51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import ia1.d0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends u51.b {
    public static final int CTRL_INDEX = 272;
    public static final String NAME = "createUploadTask";

    /* renamed from: h, reason: collision with root package name */
    public final c f420052h;

    public d(d0 d0Var) {
        this.f420052h = new c(d0Var, this.f369994g);
    }

    @Override // c41.m
    public String a() {
        this.f420052h.getClass();
        return "uploadTaskId";
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f420052h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f420052h.getTaskId();
    }
}
