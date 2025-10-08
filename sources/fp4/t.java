package fp4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f232673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ug0.o oVar) {
        super(0);
        this.f232673d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("SendFileMsg2", this.f232673d, 0, 4, null);
    }
}
