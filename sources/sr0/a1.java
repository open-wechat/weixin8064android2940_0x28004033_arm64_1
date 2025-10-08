package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Context context) {
        super(0);
        this.f358008d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(js4.m.a(this.f358008d).getDimensionPixelSize(R.dimen.f37428ah4));
    }
}
