package pp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import rq0.u0;

/* loaded from: classes6.dex */
public final class f implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f329357d;

    public f(o oVar) {
        this.f329357d = oVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        NarrationSegment narrationSegment;
        MJID mjid;
        o oVar = this.f329357d;
        if (oVar.G3().d4() || (narrationSegment = oVar.F) == null || (mjid = narrationSegment.f29972a) == null) {
            return;
        }
        u0.c4(oVar.C3(), mjid, false, false, 4, null);
    }
}
