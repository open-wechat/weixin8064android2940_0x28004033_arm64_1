package xq0;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.maas.camstudio.MJCamMusicVolumeDesc;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;

/* loaded from: classes6.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f426324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f426325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(s3 s3Var, q2 q2Var) {
        super(1);
        this.f426324d = s3Var;
        this.f426325e = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        MJCamMusicVolumeDesc mJCamMusicVolumeDescA0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        s3 s3Var = this.f426324d;
        if (s3Var.f426699c && s3Var.f426699c) {
            s3Var.f426697a.setShow(false);
        }
        q2 q2Var = this.f426325e;
        ViewParent parent = q2Var.d().getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        SoundTrackPanel soundTrackPanel = q2Var.f426654v;
        if (soundTrackPanel == null) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            soundTrackPanel = new SoundTrackPanel(context, null, 0, true, 6, null);
            soundTrackPanel.setId(View.generateViewId());
            soundTrackPanel.setOnLyricVisibleChangedListener(new l2(q2Var.f426643h));
            soundTrackPanel.setOnBgmVolumeChangedListener(new m2(q2Var.f426642g));
            viewGroup.addView(soundTrackPanel, new ConstraintLayout.LayoutParams(-1, -1));
            q2Var.f426654v = soundTrackPanel;
        }
        zj0.p0 p0Var = q2Var.f426642g.H;
        soundTrackPanel.f(1.0f, ((p0Var == null || (mJCamMusicVolumeDescA0 = p0Var.A0()) == null) ? 1.0f : mJCamMusicVolumeDescA0.getVolume()) / 2.0f, q2Var.f426643h.f264446h, q2Var.f426642g.f283110r1 == 2 || zBooleanValue);
        q2Var.d().bringToFront();
        return oh5.f0.f319900a;
    }
}
