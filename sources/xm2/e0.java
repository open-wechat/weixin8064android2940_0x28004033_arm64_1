package xm2;

import android.graphics.drawable.Drawable;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.seek.FinderSeekBar;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SeekBar f424873e;

    public e0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout, SeekBar seekBar) {
        this.f424872d = finderFeedNewSeekBarLayout;
        this.f424873e = seekBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = this.f424872d;
        Drawable drawable = finderFeedNewSeekBarLayout.getContext().getDrawable(R.drawable.d4k);
        if (drawable != null) {
            FinderSeekBar seeker = finderFeedNewSeekBarLayout.getSeeker();
            hn2.b bVar = new hn2.b(finderFeedNewSeekBarLayout.L / this.f424873e.getMax(), drawable);
            seeker.getClass();
            ArrayList arrayList = seeker.tickMarkList;
            if (arrayList.size() >= 2) {
                arrayList.remove(0);
            }
            float fE = ji5.p.e(bVar.f263426a, 0.0f, 1.0f);
            Drawable drawable2 = bVar.f263427b;
            seeker.b(drawable2, fE, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            arrayList.add(bVar);
        }
        for (hn2.b bVar2 : finderFeedNewSeekBarLayout.getSeeker().getTickMarkList()) {
            finderFeedNewSeekBarLayout.getSeeker().b(bVar2.f263427b, bVar2.f263426a, (int) finderFeedNewSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36464bn), (int) finderFeedNewSeekBarLayout.getContext().getResources().getDimension(R.dimen.f36464bn));
        }
        finderFeedNewSeekBarLayout.getSeeker().setTickMarkVisibility(0);
    }
}
