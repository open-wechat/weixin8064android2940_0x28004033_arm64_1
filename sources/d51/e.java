package d51;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f208183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f208184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g1 g1Var, int i16) {
        super(0);
        this.f208183d = g1Var;
        this.f208184e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        g1 v16 = this.f208183d;
        o.g(v16, "v");
        View viewFindViewById = v16.getRootView().findViewById(R.id.scy);
        b bVar = viewFindViewById instanceof b ? (b) viewFindViewById : null;
        if (bVar != null) {
            bVar.n(this.f208184e);
            bVar.requestLayout();
        }
        return f0.f319900a;
    }
}
