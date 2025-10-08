package hh1;

import com.tencent.wcdb.support.CancellationSignal;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f261607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CancellationSignal cancellationSignal) {
        super(1);
        this.f261607d = cancellationSignal;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f261607d.cancel();
        return f0.f319900a;
    }
}
