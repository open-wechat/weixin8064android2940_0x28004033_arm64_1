package xm2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoPlayerSeekBar f425274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425275e;

    public x7(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar, FinderVideoLayout finderVideoLayout) {
        this.f425274d = finderLongVideoPlayerSeekBar;
        this.f425275e = finderVideoLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m7 playInfo;
        g42.g videoPlayBehavior;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderVideoLayout$initLongVideoSeekBar$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar = this.f425274d;
        boolean z16 = finderLongVideoPlayerSeekBar.f181004z;
        FinderVideoLayout finderVideoLayout = this.f425275e;
        finderVideoLayout.b0(!z16);
        finderLongVideoPlayerSeekBar.setIsPlay(!z16);
        if (z16 && (playInfo = finderVideoLayout.getPlayInfo()) != null && (videoPlayBehavior = finderVideoLayout.getVideoPlayBehavior()) != null) {
            long expectId = playInfo.f425061a.getExpectId();
            oe2.p4 p4Var = playInfo.f425063c;
            ((g42.h) videoPlayBehavior).c(expectId, p4Var.f319079e, p4Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderVideoLayout$initLongVideoSeekBar$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
