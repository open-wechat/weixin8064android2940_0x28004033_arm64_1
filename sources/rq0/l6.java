package rq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w6 f348119d;

    public l6(w6 w6Var) {
        this.f348119d = w6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC$initListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w6 w6Var = this.f348119d;
        SoundTrackPanel soundTrackPanel = w6Var.D;
        boolean z16 = false;
        if (soundTrackPanel != null && soundTrackPanel.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16) {
            w6Var.V3(kq0.b.f293544e);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicTipUIC$initListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
