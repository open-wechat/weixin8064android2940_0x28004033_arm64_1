package ou;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j23.g f322439d;

    /* renamed from: e */
    public final /* synthetic */ w f322440e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322441f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j23.g gVar, w wVar, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f322439d = gVar;
        this.f322440e = wVar;
        this.f322441f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j23.g.b(this.f322439d, this.f322440e.g((int) it.getErrCode(), it.getErrMsg()), null, 2, null);
        m2.j("MicroMsg.MagicEcsTLBaseBiz", ((String) this.f322441f.f292782d) + " errCode:" + ((int) it.getErrCode()) + ",errMsg:" + it.getErrMsg(), null);
        return oh5.f0.f319900a;
    }
}
