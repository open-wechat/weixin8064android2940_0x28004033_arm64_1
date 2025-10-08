package bf;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class s implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f14981a;

    public s(di5.l lVar) {
        this.f14981a = lVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        if (eVar != null) {
            m2.e("MicroMsg.MediaCastController", "get volume  fail" + eVar.f388634c, null);
        }
    }

    @Override // v21.a
    public void b(w21.e response) {
        w21.a aVar;
        kotlin.jvm.internal.o.g(response, "response");
        Map map = response.f388636b;
        String str = (map == null || (aVar = (w21.a) map.get("CurrentVolume")) == null) ? null : aVar.f388628a;
        if (!(str == null || str.length() == 0)) {
            h2 h2Var = new h2(true);
            h2Var.f14914b = Integer.valueOf(Integer.parseInt(str));
            this.f14981a.invoke(h2Var);
        }
        m2.j("MicroMsg.MediaCastController", "get volume success : " + str, null);
    }
}
