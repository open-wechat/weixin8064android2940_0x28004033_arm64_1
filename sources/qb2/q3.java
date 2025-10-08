package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes3.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tn f334809d;

    /* renamed from: e */
    public final /* synthetic */ String f334810e;

    /* renamed from: f */
    public final /* synthetic */ int f334811f;

    /* renamed from: g */
    public final /* synthetic */ String f334812g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(tn tnVar, String str, int i16, String str2) {
        super(1);
        this.f334809d = tnVar;
        this.f334810e = str;
        this.f334811f = i16;
        this.f334812g = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[WeCoin] consumeImpl onFailed errorType:");
        ge4.j jVar = it.f237818a;
        sb6.append(jVar);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
        int i16 = p3.f334768a[jVar.ordinal()] == 1 ? CodecError.CONFIG_SURFACE_NULL : 10008;
        tn tnVar = this.f334809d;
        if (tnVar != null) {
            tn.b(tnVar, false, i16, sn.f108304f, this.f334810e, null, this.f334811f, this.f334812g, null, null, 400, null);
        }
        com.tencent.mm.plugin.finder.assist.d9 d9Var = com.tencent.mm.plugin.finder.assist.d9.f96622a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 81L);
        return oh5.f0.f319900a;
    }
}
