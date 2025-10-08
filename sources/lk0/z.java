package lk0;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import oh5.f0;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f298579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.p pVar) {
        super(1);
        this.f298579d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse it = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f298579d.invoke(Long.valueOf(it.getErrCode()), it.getErrMsg());
        return f0.f319900a;
    }
}
