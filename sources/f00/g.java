package f00;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.jvm.internal.q;
import ug0.o;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f224759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar) {
        super(0);
        this.f224759d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FileMsgDownloadHelperFSC_SCOPE", this.f224759d, 0, 4, null);
    }
}
