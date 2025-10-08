package bf;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class r implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f14975a;

    public r(o0 o0Var) {
        this.f14975a = o0Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("get position  fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.MediaCastController", sb6.toString(), null);
        o0 o0Var = this.f14975a;
        o0Var.f14949i.d();
        o0.a(o0Var, new m(n.f14935m));
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        Map map = response.f388636b;
        if (map == null || map.isEmpty() || !map.containsKey("RelTime") || !map.containsKey("TrackDuration")) {
            return;
        }
        String str = ((w21.a) ph5.c1.g(map, "RelTime")).f388628a;
        String str2 = ((w21.a) ph5.c1.g(map, "TrackDuration")).f388628a;
        m2.j("MicroMsg.MediaCastController", "getProgressTimeMs: relTime = " + str + ", duration =  " + str2, null);
        int iB = (int) c.b(str);
        int iB2 = (int) c.b(str2);
        o0 o0Var = this.f14975a;
        o0Var.f14953m = iB;
        o0Var.f14942b.l(iB, iB2);
        o0Var.f14942b.c((int) ((iB / iB2) * 100));
        m2.j("MicroMsg.MediaCastController", "get position success, relTime: " + ((int) c.b(str)) + " duration: " + ((int) c.b(str2)), null);
    }
}
