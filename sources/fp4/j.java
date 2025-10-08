package fp4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ug0.o f232644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ug0.o oVar) {
        super(0);
        this.f232644d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("SendFileMsg1", this.f232644d, 0, 4, null);
    }
}
