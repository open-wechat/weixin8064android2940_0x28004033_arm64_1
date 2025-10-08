package x51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import ia1.d0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends u51.c {
    public static final int CTRL_INDEX = 272;
    public static final String NAME = "createUploadTaskAsync";

    /* renamed from: h, reason: collision with root package name */
    public final c f420053h;

    public e(d0 d0Var) {
        this.f420053h = new c(d0Var, this.f370009g);
    }

    @Override // c41.m
    public String a() {
        this.f420053h.getClass();
        return "uploadTaskId";
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f420053h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f420053h.getTaskId();
    }
}
