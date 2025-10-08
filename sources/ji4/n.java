package ji4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f280293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y yVar) {
        super(0);
        this.f280293d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI = this.f280293d.i();
        View viewFindViewById = viewI != null ? viewI.findViewById(R.id.rqw) : null;
        if (viewFindViewById != null) {
            ii4.b.b(viewFindViewById, 20.0f);
            ii4.b.c(viewFindViewById, 20.0f);
            int iA = (int) (viewFindViewById.getResources().getDisplayMetrics().density * 2.0f * ii4.b.a());
            viewFindViewById.setPadding(iA, iA, iA, iA);
        }
        return viewFindViewById;
    }
}
