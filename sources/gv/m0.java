package gv;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;

/* loaded from: classes8.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j23.g f256308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f256309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f256310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(j23.g gVar, o0 o0Var, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f256308d = gVar;
        this.f256309e = o0Var;
        this.f256310f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j23.g.b(this.f256308d, this.f256309e.g((int) it.getErrCode(), it.getErrMsg()), null, 2, null);
        m2.j("MicroMsg.MagicBrandBaseBiz", ((String) this.f256310f.f292782d) + " successs", null);
        return oh5.f0.f319900a;
    }
}
