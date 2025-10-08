package n62;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e implements k0 {

    /* renamed from: d */
    public final /* synthetic */ h f309149d;

    public e(h hVar) {
        this.f309149d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.f fVar = (zd2.f) obj;
        m2.j("FinderLiveCheerAnimationPlugin", "onVideoPlayStateChange: " + fVar, null);
        int i16 = fVar == null ? -1 : d.f309148a[fVar.ordinal()];
        h hVar = this.f309149d;
        if (i16 == 1 || i16 == 2) {
            hVar.f309162p.setAlpha(1.0f);
        } else if (i16 == 3 || i16 == 4) {
            hVar.f309162p.setAlpha(0.0f);
        }
    }
}
