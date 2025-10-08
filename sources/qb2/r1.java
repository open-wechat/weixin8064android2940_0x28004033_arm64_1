package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tn f334847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334848f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f334849g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f334850h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rb2.v1 f334851i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(e4 e4Var, tn tnVar, String str, int i16, g gVar, rb2.v1 v1Var) {
        super(1);
        this.f334846d = e4Var;
        this.f334847e = tnVar;
        this.f334848f = str;
        this.f334849g = i16;
        this.f334850h = gVar;
        this.f334851i = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j(this.f334846d.f334293d, "[WeCoin] doPostGift consumeGift onSuccess", null);
        tn tnVar = this.f334847e;
        if (tnVar != null) {
            sn snVar = sn.f108302d;
            String str = this.f334848f;
            Long lValueOf = Long.valueOf(it.f237819a);
            int i16 = this.f334849g;
            g gVar = this.f334850h;
            tn.b(tnVar, true, 0, snVar, str, lValueOf, i16, gVar != null ? gVar.f334374b : null, null, this.f334851i, 128, null);
        }
        com.tencent.mm.plugin.finder.assist.d9 d9Var = com.tencent.mm.plugin.finder.assist.d9.f96622a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 79L);
        return oh5.f0.f319900a;
    }
}
