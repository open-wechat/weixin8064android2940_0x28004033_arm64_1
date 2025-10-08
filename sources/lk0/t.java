package lk0;

import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f298571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f298572e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(di5.l lVar, a0 a0Var) {
        super(1);
        this.f298571d = lVar;
        this.f298572e = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        MagicSclBizApiResponse magicSclBizApiResponse = (MagicSclBizApiResponse) value;
        di5.l lVar = this.f298571d;
        if (magicSclBizApiResponse != null) {
            if (lVar != null) {
                lVar.invoke(magicSclBizApiResponse);
            }
        } else if (lVar != null) {
            this.f298572e.getClass();
            lVar.invoke(new MagicSclBizApiResponse(4096, "", null, 4, null));
        }
        return f0.f319900a;
    }
}
