package fv0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f233796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b0 b0Var) {
        super(0);
        this.f233796d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("SendMsgService", this.f233796d, 0, 4, null);
    }
}
