package di1;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;

/* loaded from: classes9.dex */
public final class l0 implements qa0.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211659a;

    public l0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211659a = audioPanelTaskBarViewRecommendV2;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        if (z16) {
            return;
        }
        ImageView imageView = this.f211659a.f87593r;
        if (imageView != null) {
            imageView.setImageResource(R.raw.default_avatar);
        } else {
            kotlin.jvm.internal.o.o("recommendUserAvatar");
            throw null;
        }
    }
}
