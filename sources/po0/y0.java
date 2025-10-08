package po0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJTextSeekBar;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SoundTrackPanel f329187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(SoundTrackPanel soundTrackPanel) {
        super(0);
        this.f329187d = soundTrackPanel;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = SoundTrackPanel.f65108s;
        SoundTrackPanel soundTrackPanel = this.f329187d;
        soundTrackPanel.getClass();
        ViewFlipper viewFlipper = new ViewFlipper(soundTrackPanel.getContext());
        View viewInflate = LayoutInflater.from(soundTrackPanel.getContext()).inflate(R.layout.e9w, (ViewGroup) null);
        viewInflate.findViewById(R.id.txx).setOnClickListener(new t0(soundTrackPanel));
        viewInflate.findViewById(R.id.txn).setOnClickListener(new u0(soundTrackPanel));
        View viewFindViewById = viewInflate.findViewById(R.id.txw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        soundTrackPanel.f65119q = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.txv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        soundTrackPanel.f65120r = (WeImageView) viewFindViewById2;
        viewInflate.findViewById(R.id.txu).setOnClickListener(new v0(soundTrackPanel));
        viewFlipper.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        View viewInflate2 = LayoutInflater.from(soundTrackPanel.getContext()).inflate(R.layout.e9u, (ViewGroup) null);
        viewInflate2.findViewById(R.id.txo).setOnClickListener(new n0(soundTrackPanel));
        View viewFindViewById3 = viewInflate2.findViewById(R.id.sbh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        sj.a((TextView) viewFindViewById3);
        View viewFindViewById4 = viewInflate2.findViewById(R.id.sbj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        sj.a((TextView) viewFindViewById4);
        View viewFindViewById5 = viewInflate2.findViewById(R.id.sf_);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        MJTextSeekBar mJTextSeekBar = (MJTextSeekBar) viewFindViewById5;
        soundTrackPanel.f65117o = mJTextSeekBar;
        mJTextSeekBar.setOnSeekBarChangeListener(new o0(soundTrackPanel));
        View viewFindViewById6 = viewInflate2.findViewById(R.id.tl7);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        MJTextSeekBar mJTextSeekBar2 = (MJTextSeekBar) viewFindViewById6;
        soundTrackPanel.f65118p = mJTextSeekBar2;
        mJTextSeekBar2.setOnSeekBarChangeListener(new p0(soundTrackPanel));
        if (soundTrackPanel.f65109d) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2.findViewById(R.id.sbk);
            View viewFindViewById7 = constraintLayout.findViewById(R.id.sbi);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel", "createAdjustVolumeView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel", "createAdjustVolumeView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById8 = constraintLayout.findViewById(R.id.sbg);
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.c(constraintLayout);
            cVar.b(viewFindViewById8.getId(), 4);
            cVar.d(viewFindViewById8.getId(), 4, 0, 4);
            cVar.a(constraintLayout);
            constraintLayout.setConstraintSet(null);
        }
        viewFlipper.addView(viewInflate2, new FrameLayout.LayoutParams(-1, -1));
        View viewInflate3 = LayoutInflater.from(soundTrackPanel.getContext()).inflate(R.layout.e9v, (ViewGroup) null);
        viewInflate3.findViewById(R.id.txr).setOnClickListener(new q0(soundTrackPanel));
        viewInflate3.findViewById(R.id.txs).setOnClickListener(new r0(soundTrackPanel));
        viewFlipper.addView(viewInflate3, new FrameLayout.LayoutParams(-1, -1));
        return viewFlipper;
    }
}
