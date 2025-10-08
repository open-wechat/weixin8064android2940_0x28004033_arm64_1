package cp0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f205029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(Context context) {
        super(0);
        this.f205029d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(js4.m.a(this.f205029d).getDimensionPixelSize(R.dimen.ag7));
    }
}
