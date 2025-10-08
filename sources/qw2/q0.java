package qw2;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f340634d;

    /* renamed from: e */
    public final /* synthetic */ Context f340635e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f340636f;

    /* renamed from: g */
    public final /* synthetic */ String f340637g;

    /* renamed from: h */
    public final /* synthetic */ int f340638h;

    /* renamed from: i */
    public final /* synthetic */ k1 f340639i;

    public q0(v0 v0Var, Context context, JSONObject jSONObject, String str, int i16, k1 k1Var) {
        this.f340634d = v0Var;
        this.f340635e = context;
        this.f340636f = jSONObject;
        this.f340637g = str;
        this.f340638h = i16;
        this.f340639i = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var = this.f340634d;
        com.tencent.mm.plugin.gamelive.playgame.a aVar = v0Var.f340654i;
        if (aVar == null) {
            v0Var.f340654i = new com.tencent.mm.plugin.gamelive.playgame.a(this.f340635e, this.f340636f, this.f340637g, this.f340638h, this.f340639i);
        } else if (aVar != null) {
            aVar.f133608c = this.f340636f;
            aVar.f133620o = this.f340639i;
            aVar.a(this.f340637g, this.f340638h);
            aVar.b();
        }
    }
}
