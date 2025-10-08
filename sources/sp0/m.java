package sp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.Segment;
import rq0.u0;

/* loaded from: classes6.dex */
public final class m implements k0 {

    /* renamed from: d */
    public final /* synthetic */ r f357849d;

    public m(r rVar) {
        this.f357849d = rVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Segment segment;
        r rVar = this.f357849d;
        if (rVar.G3().d4() || (segment = rVar.B) == null || !segment.x()) {
            return;
        }
        u0 u0VarC3 = rVar.C3();
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        u0VarC3.b4(mjid, false, false);
    }
}
