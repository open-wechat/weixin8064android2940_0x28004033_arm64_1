package d42;

import com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionUI;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;

/* loaded from: classes2.dex */
public final class p implements q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderNativeDramaPromotionUI f208104a;

    public p(FinderNativeDramaPromotionUI finderNativeDramaPromotionUI) {
        this.f208104a = finderNativeDramaPromotionUI;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        if (i16 > 0) {
            l lVar = this.f208104a.f99516w;
            if (lVar != null) {
                lVar.x();
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }
}
