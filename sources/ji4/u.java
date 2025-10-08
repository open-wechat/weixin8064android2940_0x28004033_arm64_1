package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f280314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar) {
        super(0);
        this.f280314d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI = this.f280314d.i();
        View viewFindViewById = viewI != null ? viewI.findViewById(R.id.rr1) : null;
        if (viewFindViewById != null) {
            ii4.b.b(viewFindViewById, 10.0f);
            ii4.b.c(viewFindViewById, 20.0f);
        }
        return viewFindViewById;
    }
}
