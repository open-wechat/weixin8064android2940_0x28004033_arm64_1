package xm2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424925d;

    public g8(FinderVideoLayout finderVideoLayout) {
        this.f424925d = finderVideoLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderVideoLayout$retryBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderVideoLayout finderVideoLayout = this.f424925d;
        com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "retry video, position:" + finderVideoLayout.getPlayAdapterPosition(), null);
        m7 playInfo = finderVideoLayout.getPlayInfo();
        boolean z16 = false;
        if (playInfo != null && playInfo.f425067g) {
            z16 = true;
        }
        if (z16) {
            o9 videoView = finderVideoLayout.getVideoView();
            if (videoView != null) {
                videoView.stop();
            }
            FinderVideoLayout finderVideoLayout2 = this.f424925d;
            h9.d(finderVideoLayout2, finderVideoLayout2.getPlayAdapterPosition(), null, null, 6, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$retryBtn$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
