package y62;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class mx implements g62.h {

    /* renamed from: d */
    public final /* synthetic */ sx f431295d;

    public mx(sx sxVar) {
        this.f431295d = sxVar;
    }

    @Override // g62.h
    public void f() {
        sx sxVar = this.f431295d;
        ld2.u.p(sxVar, null, null, new lx(sxVar, null), 3, null);
    }

    @Override // g62.h
    public Object l(Continuation continuation) {
        sx sxVar = this.f431295d;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        ld2.u.p(sxVar, null, null, new kx(rVar, sxVar, null), 3, null);
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        sx sxVar = this.f431295d;
        MMPAGView mMPAGViewQ3 = sxVar.Q3();
        if (mMPAGViewQ3 != null) {
            mMPAGViewQ3.setProgress(1.0d);
        }
        View viewFindViewById = sxVar.findViewById(R.id.by4);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new rx(sxVar));
        }
    }
}
