package xa2;

import i72.y2;
import kotlin.jvm.internal.o;
import qb2.yc;

/* loaded from: classes3.dex */
public final class h implements da2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n92.c f421857a;

    public h(n92.c cVar) {
        this.f421857a = cVar;
    }

    @Override // da2.b
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f421857a.a();
    }

    @Override // da2.b
    public void d(yc battleData, di5.l lVar) {
        o.g(battleData, "battleData");
        y2 y2Var = (y2) this.f421857a.getController(y2.class);
        if (y2Var != null) {
            y2Var.Q3(1, battleData, lVar);
        }
    }
}
