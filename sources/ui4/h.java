package ui4;

import com.tencent.mm.plugin.websearch.widget.WebSearchWebVideoViewControlBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class h implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchWebVideoViewControlBar f373281d;

    public h(WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar) {
        this.f373281d = webSearchWebVideoViewControlBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = WebSearchWebVideoViewControlBar.P;
        return this.f373281d.D();
    }
}
