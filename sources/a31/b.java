package a31;

import com.tencent.mm.plugin.fts.t;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;
import java.util.List;

/* loaded from: classes9.dex */
public class b implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f871d;

    public b(g gVar) {
        this.f871d = gVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "WeApp storage change: event=%s | eventData=%s", str, u0Var);
        int i16 = u0Var.f264843b;
        g gVar = this.f871d;
        if (i16 == 2 || i16 == 3) {
            if (!"batch".equals(str)) {
                ((t) gVar.f880e).b(65616, new d(gVar, u0Var.f264845d.toString()));
                return;
            }
            Object obj = u0Var.f264845d;
            if (obj == null || !(obj instanceof List)) {
                return;
            }
            for (String str2 : (List) obj) {
                ((t) gVar.f880e).b(65616, new d(gVar, str2));
            }
            return;
        }
        if (i16 != 5) {
            return;
        }
        if (!"batch".equals(str)) {
            ((t) gVar.f880e).b(65616, new c(gVar, u0Var.f264845d.toString()));
            return;
        }
        Object obj2 = u0Var.f264845d;
        if (obj2 == null || !(obj2 instanceof List)) {
            return;
        }
        for (String str3 : (List) obj2) {
            ((t) gVar.f880e).b(65616, new c(gVar, str3));
        }
    }
}
