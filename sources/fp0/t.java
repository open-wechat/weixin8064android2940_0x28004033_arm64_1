package fp0;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f232552d;

    public t(u uVar) {
        this.f232552d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f232552d;
        gp0.k kVar = uVar.f232553J;
        gp0.k kVar2 = gp0.k.f255111f;
        if (kotlin.jvm.internal.o.b(kVar, gp0.k.f255111f)) {
            AdjustSeekBar adjustSeekBar = uVar.N;
            if (adjustSeekBar != null) {
                adjustSeekBar.setVisibility(8);
            }
            TextView textView = uVar.P;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            AdjustSeekBar adjustSeekBar2 = uVar.N;
            if (adjustSeekBar2 != null) {
                adjustSeekBar2.setVisibility(0);
            }
            TextView textView2 = uVar.P;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ViewGroup viewGroup = uVar.M;
            if (viewGroup != null) {
                viewGroup.setEnabled(true);
            }
            ViewGroup viewGroup2 = uVar.M;
            if (viewGroup2 != null) {
                viewGroup2.setAlpha(1.0f);
            }
            AdjustSeekBar adjustSeekBar3 = uVar.N;
            if (adjustSeekBar3 != null) {
                adjustSeekBar3.setProgress(uVar.K);
            }
            AdjustSeekBar adjustSeekBar4 = uVar.N;
            if (adjustSeekBar4 != null) {
                adjustSeekBar4.setEnabled(true);
            }
        }
        AdjustSeekBar adjustSeekBar5 = uVar.N;
        if (adjustSeekBar5 != null) {
            u.O(uVar, adjustSeekBar5.getProgress());
        }
    }
}
