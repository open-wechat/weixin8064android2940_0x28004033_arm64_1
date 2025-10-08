package ui4;

import android.view.View;
import com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar;

/* loaded from: classes3.dex */
public class e implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchVideoPlayerSeekBar f373278d;

    public e(WebSearchVideoPlayerSeekBar webSearchVideoPlayerSeekBar) {
        this.f373278d = webSearchVideoPlayerSeekBar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i18 - i16 != i28 - i26) {
            this.f373278d.o();
        }
    }
}
