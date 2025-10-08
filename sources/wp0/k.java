package wp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.Segment;
import rq0.u0;

/* loaded from: classes6.dex */
public final class k implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f394143d;

    public k(q qVar) {
        this.f394143d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        c cVar;
        Segment destSegment$plugin_mj_template_release;
        MJID mjid;
        q qVar = this.f394143d;
        if (qVar.G3().d4() || !qVar.R3() || (cVar = (c) qVar.f65158w) == null || (destSegment$plugin_mj_template_release = cVar.getDestSegment$plugin_mj_template_release()) == null || (mjid = destSegment$plugin_mj_template_release.f29972a) == null) {
            return;
        }
        u0.c4(qVar.C3(), mjid, false, false, 4, null);
    }
}
