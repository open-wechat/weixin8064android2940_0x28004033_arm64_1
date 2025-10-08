package hm;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import r53.w2;
import r53.x2;
import tw4.u7;
import wq4.i9;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f263255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263256f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f263257g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w2 f263258h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f263259i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x2 f263260m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.modelbase.o oVar, int i16, int i17, w2 w2Var, Context context, x2 x2Var) {
        super(0);
        this.f263254d = h0Var;
        this.f263255e = oVar;
        this.f263256f = i16;
        this.f263257g = i17;
        this.f263258h = w2Var;
        this.f263259i = context;
        this.f263260m = x2Var;
    }

    @Override // di5.a
    public Object invoke() {
        kd baseResponse;
        oh5 oh5Var;
        r3 r3Var = (r3) this.f263254d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        com.tencent.mm.modelbase.o oVar = this.f263255e;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        i9 i9Var = fVar instanceof i9 ? (i9) fVar : null;
        int i16 = this.f263256f;
        x2 x2Var = this.f263260m;
        Context context = this.f263259i;
        if (i16 == 0 && this.f263257g == 0 && i9Var != null) {
            s80.e eVar = (s80.e) n0.c(s80.e.class);
            w2 w2Var = this.f263258h;
            ((r80.e) eVar).aa(w2Var.f342451m).m(w2Var.f342451m).b();
            u7.h(a3.f181960a, context.getString(R.string.ayf));
            if (x2Var != null) {
                x2Var.a(true, "", null);
            }
        } else {
            String string = (i9Var == null || (baseResponse = i9Var.getBaseResponse()) == null || (oh5Var = baseResponse.f403045e) == null) ? null : oh5Var.f406577d;
            if (string == null) {
                string = context.getString(R.string.aye);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            u7.g(a3.f181960a, string);
            if (x2Var != null) {
                x2Var.a(false, string, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
