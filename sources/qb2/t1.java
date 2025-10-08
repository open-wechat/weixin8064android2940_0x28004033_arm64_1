package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes3.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tn f334928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f334930g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f334931h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rb2.v1 f334932i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(e4 e4Var, tn tnVar, String str, int i16, g gVar, rb2.v1 v1Var) {
        super(1);
        this.f334927d = e4Var;
        this.f334928e = tnVar;
        this.f334929f = str;
        this.f334930g = i16;
        this.f334931h = gVar;
        this.f334932i = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j(this.f334927d.f334293d, "[WeCoin] doPostGift consumeGift onFailed errorType:" + it.f237818a, null);
        int i16 = s1.f334882a[it.f237818a.ordinal()] == 1 ? CodecError.CONFIG_SURFACE_NULL : 10008;
        tn tnVar = this.f334928e;
        if (tnVar != null) {
            sn snVar = sn.f108304f;
            String str = this.f334929f;
            int i17 = this.f334930g;
            g gVar = this.f334931h;
            tn.b(tnVar, false, i16, snVar, str, null, i17, gVar != null ? gVar.f334374b : null, null, this.f334932i, 144, null);
        }
        com.tencent.mm.plugin.finder.assist.d9 d9Var = com.tencent.mm.plugin.finder.assist.d9.f96622a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 81L);
        return oh5.f0.f319900a;
    }
}
