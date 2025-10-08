package y62;

import com.tencent.mm.R;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dt1;
import wq4.ns0;
import wq4.qt1;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f431870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f431871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f431872f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f431873g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(us4.n nVar, com.tencent.mm.modelbase.f fVar, e1 e1Var, boolean z16) {
        super(0);
        this.f431870d = nVar;
        this.f431871e = fVar;
        this.f431872f = e1Var;
        this.f431873g = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        ns0 ns0Var;
        com.tencent.mm.modelbase.f fVar = this.f431871e;
        this.f431870d.a(Boolean.valueOf(m82.g.d(fVar)));
        if (m82.g.d(fVar)) {
            Iterator it = ((dt1) fVar.f66523d).getList(1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    ns0Var = null;
                    break;
                }
                ns0Var = (ns0) it.next();
                if (ns0Var.getInteger(0) == 15) {
                    break;
                }
            }
            if (ns0Var != null) {
                int integer = ns0Var.getInteger(1);
                e1 e1Var = this.f431872f;
                if (integer == 0) {
                    com.tencent.mm.protobuf.g byteString = ns0Var.getByteString(3);
                    if (byteString != null) {
                        if (!(byteString.f181696a.length > 0)) {
                            byteString = null;
                        }
                        if (byteString != null) {
                            qt1 qt1Var = new qt1();
                            qt1Var.parseFrom(byteString.g());
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveEditCoverController", "#executeUpload finally done. new remain: " + qt1Var.getInteger(0), null);
                            ((zd2.y0) e1Var.business(zd2.y0.class)).f444345f = qt1Var;
                            e1Var.f430504m = nt0.kc.c();
                            if (this.f431873g) {
                                tw4.u7.h(e1Var.A3(), e1Var.B3().getResources().getString(R.string.f47655e65));
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("element", 6);
                            jSONObject.put("type", 1);
                            jSONObject.put("sub_element", 7);
                            jSONObject.put("sub_type", 4);
                            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
                        }
                    }
                } else {
                    tw4.u7.g(e1Var.B3(), ns0Var.getString(2));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
