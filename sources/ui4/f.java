package ui4;

import android.view.View;
import com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar;

/* loaded from: classes3.dex */
public class f implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchVideoPlayerSeekBar f373279d;

    public f(WebSearchVideoPlayerSeekBar webSearchVideoPlayerSeekBar) {
        this.f373279d = webSearchVideoPlayerSeekBar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i18 - i16 != i28 - i26) {
            this.f373279d.o();
        }
    }
}
