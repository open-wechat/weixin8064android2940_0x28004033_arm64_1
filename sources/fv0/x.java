package fv0;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f233797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b0 b0Var) {
        super(0);
        this.f233797d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new SequenceLifecycleScope("SendMsgService", this.f233797d);
    }
}
