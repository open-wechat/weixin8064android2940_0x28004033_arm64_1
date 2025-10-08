package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI) {
        super(0);
        this.f231447d = repairerImageLoaderDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("RepairerImageLoaderDemoUI", this.f231447d, 0, 4, null);
    }
}
