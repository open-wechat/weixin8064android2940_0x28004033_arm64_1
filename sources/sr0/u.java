package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context) {
        super(0);
        this.f358213d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(js4.m.a(this.f358213d).getDimensionPixelSize(R.dimen.ak7));
    }
}
