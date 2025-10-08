package cl0;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.ba;
import kotlin.jvm.internal.o;
import nt0.i2;

/* loaded from: classes8.dex */
public final class a extends ba {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ba, com.tencent.mm.plugin.appbrand.jsapi.s
    public i2 a(int i16) {
        throw new IllegalStateException("inflateView must be inflated." + this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ba, com.tencent.mm.plugin.appbrand.jsapi.s
    public i2 b(int i16, boolean z16) {
        throw new IllegalStateException("inflateView must be inflated." + this);
    }
}
