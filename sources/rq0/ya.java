package rq0;

import android.view.View;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.ComposingSession;
import com.tencent.maas.moviecomposing.TimelineOpDesc;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class ya implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348526d;

    public ya(gb gbVar) {
        this.f348526d = gbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MJTime playheadTime;
        MJTime InvalidTime;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC$initTimelineToolbarListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c5 c5VarQ3 = this.f348526d.Q3();
        pq0.a0 a0Var = c5VarQ3.L3().f348262w;
        if (a0Var != null) {
            ComposingSession composingSession = a0Var.f329771a;
            if (composingSession.b()) {
                js0.m7 m7Var = (js0.m7) c5VarQ3.E3().O3();
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.g5(m7Var, null), 3, null);
                if (composingSession.b()) {
                    TimelineOpDesc timelineOpDescI = composingSession.i();
                    if (timelineOpDescI == null || (playheadTime = timelineOpDescI.getPlayheadTime()) == null) {
                        playheadTime = MJTime.ZeroTime;
                    }
                    if (timelineOpDescI == null) {
                        InvalidTime = MJTime.InvalidTime;
                        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
                    } else {
                        a0Var.Q(timelineOpDescI, nq0.a.f313305d);
                        a0Var.S();
                        kotlin.jvm.internal.o.d(playheadTime);
                        InvalidTime = playheadTime;
                    }
                } else {
                    InvalidTime = MJTime.InvalidTime;
                    kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
                }
                if (InvalidTime.isValid()) {
                    kotlinx.coroutines.l.d(c5VarQ3.getMainScope(), null, null, new b2(c5VarQ3, a0Var, InvalidTime, null), 3, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC$initTimelineToolbarListener$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
