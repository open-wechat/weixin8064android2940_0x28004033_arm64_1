package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tn f334968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334969f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f334970g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f334971h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rb2.v1 f334972i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(e4 e4Var, tn tnVar, String str, int i16, g gVar, rb2.v1 v1Var) {
        super(0);
        this.f334967d = e4Var;
        this.f334968e = tnVar;
        this.f334969f = str;
        this.f334970g = i16;
        this.f334971h = gVar;
        this.f334972i = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f334967d.f334293d, "[WeCoin] doPostGift consumeGift onCancel errorType", null);
        tn tnVar = this.f334968e;
        if (tnVar != null) {
            sn snVar = sn.f108304f;
            String str = this.f334969f;
            int i16 = this.f334970g;
            g gVar = this.f334971h;
            tn.b(tnVar, false, -3, snVar, str, null, i16, gVar != null ? gVar.f334374b : null, null, this.f334972i, 144, null);
        }
        return oh5.f0.f319900a;
    }
}
