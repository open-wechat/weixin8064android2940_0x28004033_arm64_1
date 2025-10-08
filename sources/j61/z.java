package j61;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f277612d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277613e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f277614f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f277615g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277616h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f277617i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, JSONObject jSONObject, k6 k6Var, String str, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        super(0);
        this.f277612d = a0Var;
        this.f277613e = jSONObject;
        this.f277614f = k6Var;
        this.f277615g = str;
        this.f277616h = yVar;
        this.f277617i = i16;
    }

    @Override // di5.a
    public Object invoke() {
        x3.i(new y(this.f277612d, this.f277613e, this.f277614f, this.f277615g, this.f277616h, this.f277617i), 250L);
        return oh5.f0.f319900a;
    }
}
