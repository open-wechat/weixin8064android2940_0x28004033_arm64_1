package ok2;

import android.content.Context;
import kotlin.jvm.internal.o;
import po2.i;
import po2.y;

/* loaded from: classes2.dex */
public final class d extends y {
    @Override // po2.y, po2.z
    public void a(Context context, i tab) {
        o.g(context, "context");
        o.g(tab, "tab");
        super.a(context, tab);
        tab.e(false);
    }

    @Override // po2.y, po2.z
    public void b(Context context, i tab) {
        o.g(context, "context");
        o.g(tab, "tab");
        super.b(context, tab);
        tab.e(true);
    }
}
