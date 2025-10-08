package w13;

import android.util.DisplayMetrics;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k0 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShuffleView f388369d;

    public k0(ShuffleView shuffleView) {
        this.f388369d = shuffleView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        DisplayMetrics displayMetrics = ShuffleView.E;
        ShuffleView shuffleView = this.f388369d;
        shuffleView.l();
        for (int i36 = 0; i36 < shuffleView.f136464v; i36++) {
            shuffleView.k((View) ((ArrayList) shuffleView.f136449d).get(i36), i36);
        }
        shuffleView.removeOnLayoutChangeListener(this);
    }
}
