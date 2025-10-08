package ou;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j23.g f322446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f322447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(j23.g gVar, w wVar, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f322446d = gVar;
        this.f322447e = wVar;
        this.f322448f = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        j23.g.b(this.f322446d, this.f322447e.g((int) it.getErrCode(), it.getErrMsg()), null, 2, null);
        m2.j("MicroMsg.MagicEcsTLBaseBiz", ((String) this.f322448f.f292782d) + " successs", null);
        return oh5.f0.f319900a;
    }
}
