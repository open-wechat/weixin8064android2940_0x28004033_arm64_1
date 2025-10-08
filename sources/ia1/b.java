package ia1;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements ja1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f268716a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f268717b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f268718c;

    public b(f fVar, String str, d dVar) {
        this.f268718c = fVar;
        this.f268716a = str;
        this.f268717b = dVar;
    }

    @Override // ja1.a
    public void a(JSONObject jSONObject) {
        this.f268717b.a(jSONObject);
    }

    @Override // ja1.a
    public void b(String str, String str2, String str3, int i16, long j16, Map map) {
        this.f268718c.a(this.f268716a);
        this.f268717b.c(0, str2, str, i16, j16, map);
    }

    @Override // ja1.a
    public void c(String str, String str2) {
    }

    @Override // ja1.a
    public void d(String str, String str2, String str3, int i16) {
        this.f268718c.a(this.f268716a);
        this.f268717b.d(-1, str3, i16);
    }

    @Override // ja1.a
    public void e(String str) {
        this.f268718c.f268744g.remove(str);
    }

    @Override // ja1.a
    public void f(String str, String str2, int i16, long j16, long j17) {
        this.f268717b.b(i16, j16, j17);
    }
}
