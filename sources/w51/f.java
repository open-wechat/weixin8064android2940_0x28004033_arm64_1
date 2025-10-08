package w51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import ia1.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends u51.c {
    public static final int CTRL_INDEX = 242;
    public static final String NAME = "createRequestTaskAsync";

    /* renamed from: h, reason: collision with root package name */
    public final a f389030h;

    public f(int i16, o oVar) {
        this.f389030h = new a(i16, oVar, this.f370009g);
    }

    @Override // c41.m
    public String a() {
        this.f389030h.getClass();
        return "requestTaskId";
    }

    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f389030h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f389030h.getTaskId();
    }
}
