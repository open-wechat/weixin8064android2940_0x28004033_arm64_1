package gv;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;

/* loaded from: classes8.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j23.g f256296d;

    /* renamed from: e */
    public final /* synthetic */ o0 f256297e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f256298f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(j23.g gVar, o0 o0Var, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f256296d = gVar;
        this.f256297e = o0Var;
        this.f256298f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j23.g.b(this.f256296d, this.f256297e.g((int) it.getErrCode(), it.getErrMsg()), null, 2, null);
        m2.j("MicroMsg.MagicBrandBaseBiz", ((String) this.f256298f.f292782d) + " errCode:" + ((int) it.getErrCode()) + ",errMsg:" + it.getErrMsg(), null);
        return oh5.f0.f319900a;
    }
}
