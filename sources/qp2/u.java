package qp2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import java.util.ArrayList;
import java.util.List;
import nt0.kc;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes9.dex */
public abstract class u extends n1 implements l0, sp2.j {

    /* renamed from: d, reason: collision with root package name */
    public final al2 f338769d;

    /* renamed from: e, reason: collision with root package name */
    public f f338770e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f338771f;

    public u(al2 al2Var) {
        this.f338769d = al2Var;
        oh5.g gVarA = oh5.h.a(new t(this));
        this.f338771f = gVarA;
        if (al2Var != null) {
            m2.j("Finder.NetSceneFinderBase", "Create commentScene:" + al2Var.getInteger(5) + " fromCommentScene:" + al2Var.getInteger(7), null);
            ((sp2.i) ((oh5.n) gVarA).getValue()).f357904i = al2Var.getInteger(7);
        }
    }

    public JSONObject C() {
        return null;
    }

    public List K() {
        return null;
    }

    public boolean L() {
        return true;
    }

    public final u M(Context context, String str, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f338770e = c.a(f.f338740d, context, str, j16, null, 8, null);
        return this;
    }

    public abstract void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr);

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        f fVar = this.f338770e;
        if (fVar != null) {
            fVar.b();
        }
        super.cancel();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int dispatch(com.tencent.mm.network.s sVar, v0 v0Var, l0 l0Var) {
        f fVar = this.f338770e;
        if (fVar != null) {
            fVar.a();
        }
        StringBuilder sb6 = new StringBuilder("[dispatchCgi] ");
        sb6.append(v0Var != null ? v0Var.getUri() : null);
        m2.j("Finder.NetSceneFinderBase", sb6.toString(), null);
        ((sp2.i) ((oh5.n) this.f338771f).getValue()).c(v0Var instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) v0Var : null);
        h hVar = j.f338748r;
        al2 al2Var = this.f338769d;
        j.f338749s.put(al2Var != null ? al2Var.getInteger(5) : 0, Long.valueOf(kc.c()));
        k.f338754a.a(getType());
        return super.dispatch(sVar, v0Var, l0Var);
    }

    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        oh5.g gVar = this.f338771f;
        sp2.i iVar = (sp2.i) ((oh5.n) gVar).getValue();
        iVar.f357900e = iVar.f357899d.a();
        f fVar = this.f338770e;
        if (fVar != null) {
            fVar.b();
        }
        if (L()) {
            xp2.d dVar = xp2.d.f425846a;
            dVar.g(i17, i18, str);
            dVar.i(i17, i18, str);
            dVar.e(i17, i18, str);
        }
        m.b(m.f338759a, i18, str, 0, 4, null);
        N(i16, i17, i18, str, v0Var, bArr);
        sp2.i iVar2 = (sp2.i) ((oh5.n) gVar).getValue();
        iVar2.f357901f = iVar2.f357899d.a();
        ((sp2.i) ((oh5.n) gVar).getValue()).a(i17, i18, str, v0Var instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) v0Var : null);
        qa qaVar = (qa) n0.c(qa.class);
        v0 reqResp = getReqResp();
        String uri = reqResp != null ? reqResp.getUri() : null;
        if (uri == null) {
            uri = "";
        }
        ArrayList arrayList = new ArrayList();
        List listK = K();
        if (listK != null) {
            arrayList.addAll(listK);
        }
        arrayList.add(new oh5.l("errType", String.valueOf(i17)));
        arrayList.add(new oh5.l("errCode", String.valueOf(i18)));
        ((a1) qaVar).ga(uri, 1, arrayList);
    }

    public sp2.f x() {
        return sp2.f.f357890d;
    }

    public JSONObject y() {
        return null;
    }

    public /* synthetic */ u(al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : al2Var);
    }
}
