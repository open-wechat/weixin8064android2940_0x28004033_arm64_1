package dp2;

import ah0.v;
import com.tencent.mm.R;
import j45.t;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class e implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f215280a;

    public e(h hVar) {
        this.f215280a = hVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        h hVar = this.f215280a;
        hVar.f215289m.b();
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            u7.h(hVar.getContext(), hVar.getResources().getString(R.string.ejc));
            v.T(t.b(hVar.getActivity()) ? 2000 : 0, new d(hVar));
        } else {
            String str = fVar.f66522c;
            if (((str == null || str.length() == 0) ? 1 : 0) != 0) {
                u7.g(hVar.getContext(), hVar.getResources().getString(R.string.ejb));
            } else {
                u7.g(hVar.getContext(), fVar.f66522c);
            }
        }
        return f0.f319900a;
    }
}
