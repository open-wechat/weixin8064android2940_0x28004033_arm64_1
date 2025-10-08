package cp0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f204711d;

    public a(d dVar) {
        this.f204711d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/BgmVolumeAdjPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f204711d;
        MJTextSeekBar mJTextSeekBar = dVar.L;
        if (mJTextSeekBar == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        if (mJTextSeekBar.getValue() > 0) {
            dVar.setVolume(0.0f);
        } else {
            dVar.setVolume(100.0f);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/BgmVolumeAdjPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
