package eq4;

import android.content.Context;
import android.content.res.Resources;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;

/* loaded from: classes12.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHeroSeekBarView f223227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f223228e;

    public s(FinderHeroSeekBarView finderHeroSeekBarView, Context context) {
        this.f223227d = finderHeroSeekBarView;
        this.f223228e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderHeroSeekBarView finderHeroSeekBarView = this.f223227d;
        finderHeroSeekBarView.setHeroProgressDrawable(R.drawable.cze);
        finderHeroSeekBarView.getCurrentTimeTxt().setVisibility(4);
        finderHeroSeekBarView.getTotalTimeText().setVisibility(4);
        SeekBar heroSeekBar = finderHeroSeekBarView.getHeroSeekBar();
        Context context = this.f223228e;
        heroSeekBar.setProgressDrawable(is4.a.i(context, R.drawable.cze));
        finderHeroSeekBarView.getHeroSeekBar().setThumb(is4.a.i(context, R.drawable.czh));
        finderHeroSeekBarView.g(finderHeroSeekBarView.f180687m, false);
        finderHeroSeekBarView.f180686i = true;
    }
}
