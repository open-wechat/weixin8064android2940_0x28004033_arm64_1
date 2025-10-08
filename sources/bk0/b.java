package bk0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import l23.r;
import l23.s;
import l23.v;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c f16568d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f16569e;

    /* renamed from: f */
    public final /* synthetic */ j23.i f16570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, JSONObject jSONObject, j23.i iVar) {
        super(1);
        this.f16568d = cVar;
        this.f16569e = jSONObject;
        this.f16570f = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        r rVar;
        f0 f0Var2 = f0.f319900a;
        c cVar = this.f16568d;
        if (obj != null) {
            s sVar = (s) cVar.f295323a;
            JSONObject jSONObject = this.f16569e;
            if (sVar != null && (rVar = sVar.f295352d) != null) {
                rVar.a(cVar.u(jSONObject), obj);
            }
            j23.i iVar = this.f16570f;
            iVar.e(obj, iVar.b(jSONObject), new a(cVar, obj, jSONObject, iVar));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.BaseCoverViewInsert", "hy: failed to create view!", null);
            cVar.t(v.f295365d);
        }
        return f0Var2;
    }
}
