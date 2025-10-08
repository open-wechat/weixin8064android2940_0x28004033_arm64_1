package se2;

import android.content.res.Resources;
import com.tencent.mm.R;
import org.json.JSONException;
import qe2.l2;
import qe2.z2;
import tw4.u7;
import wq4.tr1;
import wq4.zh1;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f355032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f355033e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.tencent.mm.modelbase.f fVar, n nVar) {
        super(0);
        this.f355032d = fVar;
        this.f355033e = nVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException, NumberFormatException {
        String string;
        com.tencent.mm.modelbase.f fVar = this.f355032d;
        int i16 = fVar.f66520a;
        n nVar = this.f355033e;
        if (i16 == 0 && fVar.f66521b == 0) {
            if (((tr1) ((zh1) fVar.f66523d).getCustom(1)) == null) {
                ah0.v.V(new l2((z2) nVar.P0(z2.class)));
            } else {
                ((z2) nVar.P0(z2.class)).U3((tr1) ((zh1) fVar.f66523d).getCustom(1));
            }
            aj0.c.e(nVar.A, aj0.b.f3752e3, null, 2, null);
            string = nVar.f3734d.getContext().getResources().getString(R.string.doy);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (nVar.A.getLiveRole() == 1) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433891s, "");
            }
        } else {
            string = nVar.f3734d.getContext().getResources().getString(R.string.dox);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        u7.makeText(nVar.f3734d.getContext(), string, 0).show();
        return oh5.f0.f319900a;
    }
}
