package x02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import vz1.d2;
import vz1.o1;

/* loaded from: classes13.dex */
public final class f implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f419161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f419162b;

    public f(d2 d2Var, r rVar) {
        this.f419161a = d2Var;
        this.f419162b = rVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            StringBuilder sb6 = new StringBuilder("[handleDelete] positiveClick remove favItemInfo = ");
            d2 favItemInfo = this.f419161a;
            sb6.append(favItemInfo.field_id);
            m2.j("MicroMsg.FavFinderFilterUI", sb6.toString(), null);
            r rVar = this.f419162b;
            rVar.D3();
            int i16 = rVar.f419180g;
            e eVar = new e(rVar);
            kotlin.jvm.internal.o.g(favItemInfo, "favItemInfo");
            o1.l(favItemInfo, new c(i16, eVar), 5);
        }
    }
}
