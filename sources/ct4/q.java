package ct4;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f205991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f205991d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("Pipeline_");
        r rVar = this.f205991d;
        sb6.append(rVar.f205994e);
        sb6.append("_Main");
        return new SequenceLifecycleScope(sb6.toString(), rVar);
    }
}
