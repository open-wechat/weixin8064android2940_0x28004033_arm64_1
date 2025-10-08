package wk2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import org.json.JSONException;
import wq4.la0;

/* loaded from: classes3.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b4 f393081d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f393082e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f393083f;

    /* renamed from: g */
    public final /* synthetic */ qd2.m0 f393084g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(b4 b4Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar, qd2.m0 m0Var) {
        super(1);
        this.f393081d = b4Var;
        this.f393082e = eVar;
        this.f393083f = iVar;
        this.f393084g = m0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, IOException {
        la0 page = (la0) obj;
        kotlin.jvm.internal.o.g(page, "page");
        uk2.b2 b2Var = uk2.b2.f373613a;
        b4 b4Var = this.f393081d;
        Context context = b4Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        byte[] bArrR0 = x8.r0();
        kotlin.jvm.internal.o.f(bArrR0, "getUuidRandom(...)");
        j11.w0 w0VarD = b2Var.d(context, page, 1177, bArrR0, "", this.f393082e);
        com.tencent.mm.plugin.appbrand.config.k kVarE = w0VarD.G.e();
        kVarE.f73103f = h21.z1.f258425e;
        w0VarD.G = kVarE.a();
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context2 = b4Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f393083f;
        d4Var.o(context2, this.f393082e, w0VarD, iVar != null ? iVar.X0() : null);
        androidx.recyclerview.widget.c2 c2Var = b4Var.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        if (l1Var != null) {
            l1Var.R(yc2.u3.f434613m, this.f393084g, 2, w0VarD, b4Var);
        }
        return oh5.f0.f319900a;
    }
}
