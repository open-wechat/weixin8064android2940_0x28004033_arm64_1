package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Context context) {
        super(0);
        this.f358229d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(js4.m.a(this.f358229d).getDimensionPixelSize(R.dimen.ah9));
    }
}
