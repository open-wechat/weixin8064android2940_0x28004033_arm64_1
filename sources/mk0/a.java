package mk0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl.MagicSclRequest;
import di5.l;
import kotlin.Result;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ b f305672d;

    /* renamed from: e */
    public final /* synthetic */ long f305673e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, long j16) {
        super(1);
        this.f305672d = bVar;
        this.f305673e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(value);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.MagicSclRequestImpl", thM314exceptionOrNullimpl, "preInit fail", new Object[0]);
        } else {
            if (Result.m317isFailureimpl(value)) {
                value = null;
            }
            Double d16 = (Double) value;
            MagicSclRequest.Callback callback = this.f305672d.f305675b;
            if (callback != null) {
                callback.onPreInitFrameSetComplete(this.f305673e, d16 != null ? d16.doubleValue() : 0.0d);
            }
        }
        return f0.f319900a;
    }
}
