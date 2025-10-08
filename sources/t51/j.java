package t51;

import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ y f361562d;

    /* renamed from: e */
    public final /* synthetic */ int f361563e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f361564f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.h f361565g;

    /* renamed from: h */
    public final /* synthetic */ Object f361566h;

    /* renamed from: i */
    public final /* synthetic */ l f361567i;

    public j(y yVar, int i16, JSONObject jSONObject, com.tencent.luggage.sdk.launching.h hVar, Object obj, l lVar) {
        this.f361562d = yVar;
        this.f361563e = i16;
        this.f361564f = jSONObject;
        this.f361565g = hVar;
        this.f361566h = obj;
        this.f361567i = lVar;
    }

    @Override // r11.f
    public void a(String appId, r11.b state) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(state, "state");
        if (r11.b.BACKGROUND == state) {
            this.f361562d.getRuntime().M.c(this);
            x3.h(new i(this.f361562d, this.f361563e, this.f361564f, this.f361565g, this.f361566h, this.f361567i));
        }
    }
}
