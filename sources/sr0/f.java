package sr0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(0);
        this.f358049d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(js4.m.a(this.f358049d).getDimensionPixelSize(R.dimen.ah7));
    }
}
