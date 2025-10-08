package qp2;

import android.content.Context;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import g32.z0;
import java.util.ArrayList;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes9.dex */
public class j extends rp2.c implements sp2.j {

    /* renamed from: r */
    public static final h f338748r = new h(null);

    /* renamed from: s */
    public static final SparseArray f338749s = new SparseArray();

    /* renamed from: n */
    public final al2 f338750n;

    /* renamed from: o */
    public f f338751o;

    /* renamed from: p */
    public boolean f338752p;

    /* renamed from: q */
    public final oh5.g f338753q;

    public j(al2 al2Var, c65.b bVar) {
        super(bVar);
        this.f338750n = al2Var;
        this.f338752p = true;
        this.f338753q = oh5.h.a(new i(this));
    }

    public static /* synthetic */ j r(j jVar, Context context, String str, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delayLoading");
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            j16 = 500;
        }
        jVar.q(context, str, j16);
        return jVar;
    }

    public JSONObject C() {
        return null;
    }

    @Override // com.tencent.mm.modelbase.i
    public void e() {
        f fVar = this.f338751o;
        if (fVar != null) {
            fVar.b();
        }
        super.e();
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public final void v(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        oh5.g gVar = this.f338753q;
        sp2.i iVar = (sp2.i) ((oh5.n) gVar).getValue();
        iVar.f357900e = iVar.f357899d.a();
        f fVar = this.f338751o;
        if (fVar != null) {
            fVar.b();
        }
        qa qaVar = (qa) n0.c(qa.class);
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        String str2 = oVar != null ? oVar.f66622c : null;
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayList = new ArrayList();
        List listP = p();
        if (listP != null) {
            arrayList.addAll(listP);
        }
        arrayList.add(new oh5.l("errType", String.valueOf(i16)));
        arrayList.add(new oh5.l("errCode", String.valueOf(i17)));
        ((a1) qaVar).ga(str2, 1, arrayList);
        z(i16, i17, str, resp, n1Var);
        sp2.i iVar2 = (sp2.i) ((oh5.n) gVar).getValue();
        iVar2.f357901f = iVar2.f357899d.a();
        ((sp2.i) ((oh5.n) gVar).getValue()).a(i16, i17, str, this.f66557f);
        if (this.f338752p) {
            xp2.d dVar = xp2.d.f425846a;
            dVar.g(i16, i17, str);
            dVar.i(i16, i17, str);
            dVar.e(i16, i17, str);
        }
        m.b(m.f338759a, i17, str, 0, 4, null);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        f fVar = this.f338751o;
        if (fVar != null) {
            fVar.a();
        }
        StringBuilder sb6 = new StringBuilder("[dispatchCgi] ");
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        kotlin.jvm.internal.o.f(oVar, "getReqResp(...)");
        sb6.append(oVar.f66622c);
        m2.j("Finder.FinderCgi", sb6.toString(), null);
        if (w()) {
            al2 al2Var = this.f338750n;
            f338749s.put(al2Var != null ? al2Var.getInteger(5) : 0, Long.valueOf(kc.c()));
        }
        ((sp2.i) ((oh5.n) this.f338753q).getValue()).c(this.f66557f);
        k.f338754a.a(this.f66557f.f66623d);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }

    public List p() {
        return null;
    }

    public final j q(Context context, String str, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f338751o = c.a(f.f338740d, context, str, j16, null, 8, null);
        return this;
    }

    @Override // iq1.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public String getF116354h() {
        return String.valueOf(this.f66557f.f66623d);
    }

    public boolean w() {
        return this instanceof z0;
    }

    public sp2.f x() {
        return sp2.f.f357890d;
    }

    public JSONObject y() {
        return null;
    }

    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
    }

    public /* synthetic */ j(al2 al2Var, c65.b bVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : al2Var, (i16 & 2) != 0 ? null : bVar);
    }
}
