package vi2;

import android.view.View;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class g4 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382263d;

    public g4(PostMainUIC postMainUIC) {
        this.f382263d = postMainUIC;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostUI", "oldBottom " + i29 + ", bottom " + i19, null);
        if (i29 != i19) {
            this.f382263d.E3(null, true);
        }
    }
}
