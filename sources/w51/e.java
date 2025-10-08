package w51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import ia1.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends u51.b {
    public static final int CTRL_INDEX = 242;
    public static final String NAME = "createRequestTask";

    /* renamed from: h, reason: collision with root package name */
    public final a f389029h;

    public e(int i16, o oVar) {
        this.f389029h = new a(i16, oVar, this.f369994g);
    }

    @Override // c41.m
    public String a() {
        this.f389029h.getClass();
        return "requestTaskId";
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        this.f389029h.d(lVar, jSONObject, str);
    }

    @Override // c41.m
    public String getTaskId() {
        return this.f389029h.getTaskId();
    }
}
