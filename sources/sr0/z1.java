package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(Context context) {
        super(0);
        this.f358281d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(js4.m.a(this.f358281d).getDimensionPixelSize(R.dimen.f37428ah4));
    }
}
