package eq4;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;

/* loaded from: classes12.dex */
public final class t implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHeroSeekBarView f223229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f223230e;

    public t(FinderHeroSeekBarView finderHeroSeekBarView, Context context) {
        this.f223229d = finderHeroSeekBarView;
        this.f223230e = context;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        FinderHeroSeekBarView finderHeroSeekBarView = this.f223229d;
        u heroSeekBarChangeListener = finderHeroSeekBarView.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            mf2.c0 c0Var = (mf2.c0) heroSeekBarChangeListener;
            if (z16) {
                FinderMemberQAVideoUI finderMemberQAVideoUI = c0Var.f304764a;
                FinderHeroSeekBarView finderHeroSeekBarView2 = finderMemberQAVideoUI.f114483t;
                kotlin.jvm.internal.o.d(finderHeroSeekBarView2);
                int i17 = (int) (((i16 * finderHeroSeekBarView2.f180684g) / 2500) / 1000);
                mf2.u uVar = finderMemberQAVideoUI.B;
                uVar.f304826d = i17;
                if (SystemClock.uptimeMillis() - uVar.f304827e > 100) {
                    uVar.run();
                } else {
                    FinderMemberQAVideoUI finderMemberQAVideoUI2 = uVar.f304828f;
                    finderMemberQAVideoUI2.A.removeCallbacks(uVar);
                    finderMemberQAVideoUI2.A.postDelayed(uVar, 100L);
                }
            }
        }
        if (z16) {
            finderHeroSeekBarView.f180685h = i16;
            finderHeroSeekBarView.f180689o = finderHeroSeekBarView.f180684g * i16;
            finderHeroSeekBarView.h(i16);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) throws Resources.NotFoundException {
        this.f223229d.f180690p = true;
        FinderHeroSeekBarView finderHeroSeekBarView = this.f223229d;
        finderHeroSeekBarView.f180686i = true;
        de5.c cVar = finderHeroSeekBarView.f180693s;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f223229d.setHeroProgressDrawable(R.drawable.czf);
        this.f223229d.getCurrentTimeTxt().setVisibility(0);
        this.f223229d.getTotalTimeText().setVisibility(0);
        this.f223229d.getHeroSeekBar().setPressed(true);
        this.f223229d.getHeroSeekBar().setProgressDrawable(is4.a.i(this.f223230e, R.drawable.czf));
        this.f223229d.getHeroSeekBar().setThumb(is4.a.i(this.f223230e, R.drawable.czi));
        u heroSeekBarChangeListener = this.f223229d.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            int i16 = this.f223229d.f180685h;
            ((mf2.c0) heroSeekBarChangeListener).f304765b.pause();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f223229d.f180690p = false;
        u heroSeekBarChangeListener = this.f223229d.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            int i16 = this.f223229d.f180685h;
            mf2.c0 c0Var = (mf2.c0) heroSeekBarChangeListener;
            kotlin.jvm.internal.o.d(c0Var.f304764a.f114483t);
            c0Var.f304765b.a(((i16 * r2.f180684g) / 2500) / 1000.0d, true);
        }
        de5.c cVar = this.f223229d.f180693s;
        if (cVar != null) {
            cVar.cancel(false);
        }
        FinderHeroSeekBarView finderHeroSeekBarView = this.f223229d;
        rd5.u0 u0Var = rd5.t0.f344539d;
        s sVar = new s(this.f223229d, this.f223230e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        finderHeroSeekBarView.f180693s = t0Var.z(sVar, 3000L, false);
    }
}
