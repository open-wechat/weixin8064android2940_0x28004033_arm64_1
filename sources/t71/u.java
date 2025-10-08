package t71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.BaseVideoView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f361987d;

    public u(AbstractVideoView abstractVideoView) {
        this.f361987d = abstractVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/videoview/AbstractVideoView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AbstractVideoView abstractVideoView = this.f361987d;
        abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "seek bar play button on click ", new Object[0]);
        if (abstractVideoView.f78771o != null) {
            if (abstractVideoView.isPlaying()) {
                abstractVideoView.pause();
            } else if (x8.K0(abstractVideoView.f78771o.getVideoPath())) {
                ((BaseVideoView) abstractVideoView).start();
            } else {
                abstractVideoView.play();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/video/videoview/AbstractVideoView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
