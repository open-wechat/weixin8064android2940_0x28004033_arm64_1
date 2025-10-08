package sr0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context) {
        super(0);
        this.f358196d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Drawable drawableI = is4.a.i(this.f358196d, R.drawable.cpo);
        kotlin.jvm.internal.o.f(drawableI, "getDrawable(...)");
        return y3.d.a(drawableI, 0, 0, null, 7, null);
    }
}
