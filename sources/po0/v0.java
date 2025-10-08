package po0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import java.util.ArrayList;
import java.util.Map;
import js0.m7;

/* loaded from: classes6.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SoundTrackPanel f329181d;

    public v0(SoundTrackPanel soundTrackPanel) {
        this.f329181d = soundTrackPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel$createMainView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).da();
        mapDa.put("view_id", "mjpublisher_touch_bgm_adjust_lyric");
        ((kq1.a) vVar).Qb("mjpublisher_touch_bgm_adjust_lyric", null, mapDa, 6, false);
        SoundTrackPanel soundTrackPanel = this.f329181d;
        soundTrackPanel.f65113h = !soundTrackPanel.f65113h;
        di5.l onLyricVisibleChangedListener = soundTrackPanel.getOnLyricVisibleChangedListener();
        if (onLyricVisibleChangedListener != null) {
            onLyricVisibleChangedListener.invoke(Boolean.valueOf(soundTrackPanel.f65113h));
        }
        soundTrackPanel.e();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/music/SoundTrackPanel$createMainView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
