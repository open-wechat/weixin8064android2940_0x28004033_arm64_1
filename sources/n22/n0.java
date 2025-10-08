package n22;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f308317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str) {
        super(1);
        this.f308317d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(value);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("FinderPOIPlugin", "Failed to call flutter " + this.f308317d + ". error:" + thM314exceptionOrNullimpl, null);
        }
        if (Result.m318isSuccessimpl(value)) {
        }
        return oh5.f0.f319900a;
    }
}
