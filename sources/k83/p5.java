package k83;

import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastBigView f287569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(ScreenCastBigView screenCastBigView) {
        super(0);
        this.f287569d = screenCastBigView;
    }

    @Override // di5.a
    public Object invoke() {
        ScreenCastBigView screenCastBigView = this.f287569d;
        VideoView videoView = (VideoView) screenCastBigView.findViewById(R.id.a_c);
        videoView.setOnOriChange(new o5(screenCastBigView));
        return videoView;
    }
}
