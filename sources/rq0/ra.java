package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class ra implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348318d;

    public ra(gb gbVar) {
        this.f348318d = gbVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        b7 b7Var = (b7) obj;
        gb gbVar = this.f348318d;
        gbVar.getClass();
        int i16 = b7Var == null ? -1 : ma.f348153a[b7Var.ordinal()];
        if (i16 != 1) {
            oh5.g gVar = gbVar.K;
            if (i16 == 2 || i16 == 3) {
                PlaybackTimelineToolbar playbackTimelineToolbar = gbVar.E;
                if (playbackTimelineToolbar == null) {
                    kotlin.jvm.internal.o.o("timelineToolbar");
                    throw null;
                }
                playbackTimelineToolbar.setAlpha(1.0f);
                WeImageView weImageView = gbVar.B;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView.setEnabled(true);
                WeImageView weImageView2 = gbVar.B;
                if (weImageView2 == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView2.setAlpha(1.0f);
                WeImageView weImageView3 = gbVar.B;
                if (weImageView3 == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView3.setImageResource(((Number) ((oh5.n) gVar).getValue()).intValue());
            } else {
                PlaybackTimelineToolbar playbackTimelineToolbar2 = gbVar.E;
                if (playbackTimelineToolbar2 == null) {
                    kotlin.jvm.internal.o.o("timelineToolbar");
                    throw null;
                }
                playbackTimelineToolbar2.setAlpha(0.0f);
                WeImageView weImageView4 = gbVar.B;
                if (weImageView4 == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView4.setEnabled(false);
                WeImageView weImageView5 = gbVar.B;
                if (weImageView5 == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView5.setAlpha(0.5f);
                WeImageView weImageView6 = gbVar.B;
                if (weImageView6 == null) {
                    kotlin.jvm.internal.o.o("timelinePlayButton");
                    throw null;
                }
                weImageView6.setImageResource(((Number) ((oh5.n) gVar).getValue()).intValue());
            }
        } else {
            PlaybackTimelineToolbar playbackTimelineToolbar3 = gbVar.E;
            if (playbackTimelineToolbar3 == null) {
                kotlin.jvm.internal.o.o("timelineToolbar");
                throw null;
            }
            playbackTimelineToolbar3.setAlpha(1.0f);
            WeImageView weImageView7 = gbVar.B;
            if (weImageView7 == null) {
                kotlin.jvm.internal.o.o("timelinePlayButton");
                throw null;
            }
            weImageView7.setEnabled(true);
            WeImageView weImageView8 = gbVar.B;
            if (weImageView8 == null) {
                kotlin.jvm.internal.o.o("timelinePlayButton");
                throw null;
            }
            weImageView8.setAlpha(1.0f);
            WeImageView weImageView9 = gbVar.B;
            if (weImageView9 == null) {
                kotlin.jvm.internal.o.o("timelinePlayButton");
                throw null;
            }
            weImageView9.setImageResource(((Number) ((oh5.n) gbVar.L).getValue()).intValue());
        }
        b7.f347805d.getClass();
        if ((b7Var == b7.f347808g || b7Var == b7.f347810i) && gbVar.M.isNumeric()) {
            y8 y8VarG3 = gbVar.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.h4(gbVar.M, true, 0L);
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            gbVar.M = InvalidTime;
        }
        if (b7Var == b7.f347809h) {
            MJTime InvalidTime2 = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime2, "InvalidTime");
            gbVar.M = InvalidTime2;
        }
    }
}
