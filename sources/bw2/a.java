package bw2;

import android.widget.TextView;
import com.tencent.mm.plugin.game.widget.AutoScrollTextView;
import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ AutoScrollTextView f18584d;

    public a(AutoScrollTextView autoScrollTextView) {
        this.f18584d = autoScrollTextView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str;
        AutoScrollTextView autoScrollTextView = this.f18584d;
        ArrayList arrayList = autoScrollTextView.f133475d;
        if (arrayList.size() >= 2) {
            if (autoScrollTextView.f133476e < arrayList.size() - 1) {
                int i16 = autoScrollTextView.f133476e + 1;
                autoScrollTextView.f133476e = i16;
                str = (String) arrayList.get(i16);
            } else {
                autoScrollTextView.f133476e = 0;
                str = (String) arrayList.get(0);
            }
            autoScrollTextView.a(autoScrollTextView.f133478g, str);
            autoScrollTextView.f133477f.startAnimation(autoScrollTextView.f133480i);
            autoScrollTextView.f133477f.setVisibility(8);
            autoScrollTextView.f133478g.startAnimation(autoScrollTextView.f133479h);
            autoScrollTextView.f133478g.setVisibility(0);
            TextView textView = autoScrollTextView.f133477f;
            autoScrollTextView.f133477f = autoScrollTextView.f133478g;
            autoScrollTextView.f133478g = textView;
        }
        return true;
    }
}
