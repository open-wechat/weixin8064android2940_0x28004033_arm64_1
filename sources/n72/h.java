package n72;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import org.json.JSONException;
import pp2.qa;
import wq4.gk1;
import yc2.h0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f309218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p pVar) {
        super(0);
        this.f309218d = pVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String string;
        ((h0) ((qa) n0.c(qa.class))).ic(4);
        p pVar = this.f309218d;
        if (pVar.f309232m == null) {
            gk1 gk1Var = ((v0) pVar.business(v0.class)).f444216s2;
            if (gk1Var != null && (string = gk1Var.getString(2)) != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    i62.v vVar = new i62.v(str, 0, false, null, false, null, 60, null);
                    vVar.q(pVar.B3(), pVar.B3().getResources().getString(R.string.f9y), 0L);
                    ma5.g gVarJ = vVar.j();
                    gVarJ.m((MMActivity) pVar.B3());
                    gVarJ.K(new j(pVar, str));
                }
            }
        } else {
            ld2.u.p(pVar, null, null, new k(pVar, null), 3, null);
        }
        return f0.f319900a;
    }
}
