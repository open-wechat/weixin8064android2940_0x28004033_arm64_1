package x30;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f419694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ug0.o oVar) {
        super(0);
        this.f419694d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new SequenceLifecycleScope("Send_MsgImgAsyncSendFSC", this.f419694d);
    }
}
