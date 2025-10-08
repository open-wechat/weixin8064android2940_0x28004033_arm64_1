package qb2;

import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;

/* loaded from: classes3.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tn f334723d;

    /* renamed from: e */
    public final /* synthetic */ String f334724e;

    /* renamed from: f */
    public final /* synthetic */ int f334725f;

    /* renamed from: g */
    public final /* synthetic */ String f334726g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(tn tnVar, String str, int i16, String str2) {
        super(1);
        this.f334723d = tnVar;
        this.f334724e = str;
        this.f334725f = i16;
        this.f334726g = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.b it = (ge4.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "[WeCoin] consumeImpl onSuccess", null);
        tn tnVar = this.f334723d;
        if (tnVar != null) {
            tn.b(tnVar, true, 0, sn.f108302d, this.f334724e, Long.valueOf(it.f237819a), this.f334725f, this.f334726g, null, null, 384, null);
        }
        com.tencent.mm.plugin.finder.assist.d9 d9Var = com.tencent.mm.plugin.finder.assist.d9.f96622a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 79L);
        return oh5.f0.f319900a;
    }
}
