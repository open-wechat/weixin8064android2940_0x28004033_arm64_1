package hm;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import r53.v2;
import r53.w2;
import tw4.u7;
import wq4.kd;
import wq4.n7;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f263226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f263228g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w2 f263229h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v2 f263230i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f263231m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.modelbase.o oVar, int i16, int i17, w2 w2Var, v2 v2Var, Context context) {
        super(0);
        this.f263225d = h0Var;
        this.f263226e = oVar;
        this.f263227f = i16;
        this.f263228g = i17;
        this.f263229h = w2Var;
        this.f263230i = v2Var;
        this.f263231m = context;
    }

    @Override // di5.a
    public Object invoke() {
        kd baseResponse;
        oh5 oh5Var;
        r3 r3Var = (r3) this.f263225d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        com.tencent.mm.modelbase.o oVar = this.f263226e;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        n7 n7Var = fVar instanceof n7 ? (n7) fVar : null;
        int i16 = this.f263227f;
        v2 v2Var = this.f263230i;
        if (i16 == 0 && this.f263228g == 0 && n7Var != null) {
            s80.e eVar = (s80.e) n0.c(s80.e.class);
            w2 w2Var = this.f263229h;
            ((r80.e) eVar).aa(w2Var.f342451m).m(w2Var.f342451m).b();
            if (v2Var != null) {
                v2Var.a(true, "", n7Var.f405443d);
            }
        } else {
            String string = (n7Var == null || (baseResponse = n7Var.getBaseResponse()) == null || (oh5Var = baseResponse.f403045e) == null) ? null : oh5Var.f406577d;
            if (string == null) {
                string = this.f263231m.getString(R.string.f46801ay1);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            u7.g(a3.f181960a, string);
            if (v2Var != null) {
                v2Var.a(false, string, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
