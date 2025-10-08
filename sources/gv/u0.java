package gv;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;

/* loaded from: classes8.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f256338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(di5.p pVar) {
        super(1);
        this.f256338d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse magicSclBizApiResponse = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(magicSclBizApiResponse, "magicSclBizApiResponse");
        this.f256338d.invoke(Integer.valueOf((int) magicSclBizApiResponse.getErrCode()), magicSclBizApiResponse.getErrMsg());
        return oh5.f0.f319900a;
    }
}
