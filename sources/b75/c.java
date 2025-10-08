package b75;

import android.view.View;
import com.tencent.mm.view.ratio.RatioLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a */
    public RatioLayout f13006a;

    public abstract int a();

    public abstract Object b(int i16);

    public abstract View c(int i16, Object obj);

    public final RatioLayout d() {
        RatioLayout ratioLayout = this.f13006a;
        if (ratioLayout != null) {
            return ratioLayout;
        }
        o.o("layout");
        throw null;
    }

    public abstract b e(int i16);

    public void f() {
        if (this.f13006a != null) {
            d().getLayoutManager().b();
        }
    }

    public void g(int i16, View view) {
        o.g(view, "view");
    }
}
