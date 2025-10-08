package g00;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import hu0.i1;
import hu0.j1;
import hu0.m0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f234506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h00.f f234507b;

    public h(l lVar, h00.f fVar) {
        this.f234506a = lVar;
        this.f234507b = fVar;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        o.g(event, "event");
        i1 i1Var = event.f264993a;
        m2.j("MicroMsg.FileRecordMsgDownloadHelper", "CdnJavaHelperListener %s", i1Var);
        if (i1Var == i1.f264975q) {
            l lVar = this.f234506a;
            lVar.f234515e = false;
            i00.b bVar = this.f234507b.f257212d;
            if (bVar != null) {
                bVar.b();
            }
            String str = lVar.f234517g;
            if (str != null) {
                d00.e eVar = (d00.e) n0.c(d00.e.class);
                f00.j jVar = new f00.j(5, 0L, 0L);
                eVar.getClass();
                f00.k.f224767g.a().f224768f.put(str, jVar);
            }
        }
    }
}
