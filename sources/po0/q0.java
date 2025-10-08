package po0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SoundTrackPanel f329169d;

    public q0(SoundTrackPanel soundTrackPanel) {
        this.f329169d = soundTrackPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel$createClipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SoundTrackPanel.c(this.f329169d);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel$createClipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
