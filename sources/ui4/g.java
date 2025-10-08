package ui4;

import com.tencent.mm.plugin.websearch.widget.WebSearchWebVideoViewControlBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class g implements d4 {

    /* renamed from: d */
    public final /* synthetic */ WebSearchWebVideoViewControlBar f373280d;

    public g(WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar) {
        this.f373280d = webSearchWebVideoViewControlBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = this.f373280d;
        webSearchWebVideoViewControlBar.setVisibility(8);
        webSearchWebVideoViewControlBar.L.d();
        return false;
    }
}
