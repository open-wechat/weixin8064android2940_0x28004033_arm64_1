package dw4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f216896d = new i0();

    public i0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(!kotlin.jvm.internal.o.b(it.getTag(R.id.hui), Boolean.TRUE));
    }
}
