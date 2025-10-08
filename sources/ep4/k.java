package ep4;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f223027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f223027d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new SequenceLifecycleScope("LocalFileMsg", this.f223027d);
    }
}
