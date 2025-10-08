package y62;

import android.os.Bundle;
import com.tencent.mm.view.MMPAGView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ax implements g62.h {

    /* renamed from: d */
    public final /* synthetic */ gx f430265d;

    public ax(gx gxVar) {
        this.f430265d = gxVar;
    }

    @Override // g62.h
    public void f() {
        gx gxVar = this.f430265d;
        ld2.u.p(gxVar, null, null, new zw(gxVar, null), 3, null);
    }

    @Override // g62.h
    public Object l(Continuation continuation) {
        gx gxVar = this.f430265d;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        ld2.u.p(gxVar, null, null, new xw(rVar, gxVar, null), 3, null);
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        MMPAGView mMPAGViewP3 = this.f430265d.P3();
        if (mMPAGViewP3 == null) {
            return;
        }
        mMPAGViewP3.setProgress(1.0d);
    }
}
