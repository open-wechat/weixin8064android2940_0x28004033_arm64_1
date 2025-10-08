package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207906d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("SelectContactMainRecycleViewUIC", this.f207906d, 0, 4, null);
    }
}
