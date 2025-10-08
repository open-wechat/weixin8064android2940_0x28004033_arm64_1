package ki4;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class p implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f290439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f290440b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f290441c;

    public p(q qVar, int i16, di5.a aVar) {
        this.f290439a = qVar;
        this.f290440b = i16;
        this.f290441c = aVar;
    }

    public void a(List hotSearchItems, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(hotSearchItems, "hotSearchItems");
        q qVar = this.f290439a;
        qVar.f290443b.runOnUiThread(new o(hotSearchItems, this.f290440b, qVar, jSONObject, this.f290441c));
    }
}
