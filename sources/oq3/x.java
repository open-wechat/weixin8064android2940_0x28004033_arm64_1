package oq3;

import android.view.View;
import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoPlayView f321451d;

    public x(VideoPlayView videoPlayView) {
        this.f321451d = videoPlayView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sight/decode/ui/VideoPlayView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VideoPlayView videoPlayView = this.f321451d;
        videoPlayView.f152767s.removeCallbacks(videoPlayView.F);
        videoPlayView.f152767s.postDelayed(videoPlayView.F, 3000L);
        if (videoPlayView.f152761m.isPlaying()) {
            videoPlayView.e(-1);
            d dVar = videoPlayView.f152762n;
            if (dVar != null) {
                dVar.setIsPlay(false);
            }
        } else {
            videoPlayView.h(false);
            videoPlayView.f152761m.f(videoPlayView.f152763o);
            d dVar2 = videoPlayView.f152762n;
            if (dVar2 != null) {
                dVar2.setIsPlay(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sight/decode/ui/VideoPlayView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
