package ft4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f233584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar) {
        super(0);
        this.f233584d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("UIStateCenter.LifecycleScope", this.f233584d.f233588d, 0, 4, null);
    }
}
