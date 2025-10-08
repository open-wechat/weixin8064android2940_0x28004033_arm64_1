package um;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import d35.d1;

/* loaded from: classes.dex */
public final class i0 extends d1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // d35.d1
    public void J3(boolean z16) {
        super.J3(z16);
        LifecycleScope lifecycleScopeB3 = B3();
        if (lifecycleScopeB3 != null) {
            us4.i.d(lifecycleScopeB3, null, new h0(this, null), 1, null);
        }
    }
}
