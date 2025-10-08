package sg1;

import tq4.bi;

/* loaded from: classes4.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final k1 f355859d = new k1();

    public k1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.mm.modelbase.o commReqResp = (com.tencent.mm.modelbase.o) obj;
        com.tencent.mm.modelbase.i cgi = (com.tencent.mm.modelbase.i) obj2;
        kotlin.jvm.internal.o.g(commReqResp, "commReqResp");
        kotlin.jvm.internal.o.g(cgi, "cgi");
        commReqResp.f66624e = 1;
        commReqResp.setRsaInfo(bi.d());
        return oh5.f0.f319900a;
    }
}
