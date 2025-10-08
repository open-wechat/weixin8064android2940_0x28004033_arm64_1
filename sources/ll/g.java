package ll;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f298653d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar) {
        super(0);
        this.f298653d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("SendMsgScope", this.f298653d, 0, 4, null);
    }
}
