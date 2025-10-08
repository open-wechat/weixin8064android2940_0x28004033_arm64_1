package tt2;

import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;
import com.tencent.mm.ui.s2;

/* loaded from: classes10.dex */
public interface d {
    static /* synthetic */ void a(d dVar, s2 s2Var, long j16, di5.l lVar, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterTargetModeWithAnim");
        }
        if ((i16 & 2) != 0) {
            j16 = 100;
        }
        ((TouchableGalleryScrollBar) dVar).b(s2Var, j16, (i16 & 4) != 0 ? null : lVar, (i16 & 8) != 0 ? null : aVar);
    }

    /* renamed from: getCurrentMode */
    s2 getF130265e();

    float getScrollMinOffset();
}
