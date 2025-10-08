package lk0;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f298575d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.l lVar) {
        super(1);
        this.f298575d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MagicSclBizApiResponse resp = (MagicSclBizApiResponse) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        this.f298575d.invoke(Result.m310boximpl(Result.m311constructorimpl(resp)));
        return f0.f319900a;
    }
}
