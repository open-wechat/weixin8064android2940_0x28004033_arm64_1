package b93;

import android.graphics.Point;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes9.dex */
public final class r implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f13424b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13425c;

    public r(v vVar, c cVar, int i16) {
        this.f13423a = vVar;
        this.f13424b = cVar;
        this.f13425c = i16;
    }

    @Override // b93.g
    public void a() {
        String str;
        v vVar = this.f13423a;
        vVar.getClass();
        if (!vVar.u()) {
            c93.d dVar = vVar.f13432e;
            if (dVar != null) {
                c93.d.a(dVar, 0, 1, null);
                return;
            }
            return;
        }
        Point pointFa = ((p1) ((l0) n0.c(l0.class))).fa();
        vVar.f13448u = !vVar.T();
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            c cVar2 = this.f13424b;
            int iOrdinal = cVar2.ordinal();
            if (iOrdinal == 0) {
                str = "MicroMsg.PageMultiTaskHelper";
                c93.d dVar2 = vVar.f13432e;
                ((p1) ((l0) n0.c(l0.class))).getClass();
                z5.b(a3.f181960a, R.string.f49404l73);
                if (cVar.c()) {
                    cVar.f(new u83.o(dVar2, pointFa, cVar, null, true, -1.0f, false, false));
                } else {
                    x3.h(new u83.p(dVar2));
                }
            } else if (iOrdinal != 1) {
                m2.s("MicroMsg.PageMultiTaskHelper", "animType warning animType: %s", cVar2);
                str = "MicroMsg.PageMultiTaskHelper";
            } else {
                c93.d dVar3 = vVar.f13432e;
                ((p1) ((l0) n0.c(l0.class))).getClass();
                z5.b(a3.f181960a, R.string.f49404l73);
                if (cVar.c()) {
                    str = "MicroMsg.PageMultiTaskHelper";
                    cVar.f(new u83.o(dVar3, pointFa, cVar, null, true, -1.0f, false, true));
                } else {
                    str = "MicroMsg.PageMultiTaskHelper";
                    x3.h(new u83.p(dVar3));
                }
            }
            v.N(vVar, this.f13425c);
        } else {
            str = "MicroMsg.PageMultiTaskHelper";
        }
        m2.j(str, "ballPosition: {" + Integer.valueOf(pointFa.x) + ' ' + Integer.valueOf(pointFa.y) + '}', null);
    }
}
