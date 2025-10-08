package d42;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes2.dex */
public final class j implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f208094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f208095b;

    public j(l lVar, FinderVideoLayout finderVideoLayout) {
        this.f208094a = lVar;
        this.f208095b = finderVideoLayout;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (!z16) {
            this.f208094a.f103030d.finish();
            return;
        }
        FinderVideoLayout finderVideoLayout = this.f208095b;
        if (finderVideoLayout == null || finderVideoLayout.K()) {
            return;
        }
        m2.j("FinderNativeDramaPromotion", "exit confirm resume", null);
        finderVideoLayout.N();
    }
}
