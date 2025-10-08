package t91;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f362717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f362718f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f362719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, String str, String str2, JSONObject jSONObject) {
        super(0);
        this.f362716d = zVar;
        this.f362717e = str;
        this.f362718f = str2;
        this.f362719g = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f362716d;
        x0 x0VarA = zVar.a();
        m2.j(zVar.f362730e, "onWXConfigReady appId:" + this.f362717e + ", envVersion:" + this.f362718f + ", bizIsDestroyed:" + x0VarA.G.get(), null);
        kotlinx.coroutines.x0 x0Var = zVar.f362732g;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new w(zVar, x0VarA, this.f362717e, this.f362718f, this.f362719g, null), 2, null);
        return oh5.f0.f319900a;
    }
}
