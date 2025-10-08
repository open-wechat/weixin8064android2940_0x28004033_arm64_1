package tf2;

import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderQQMusicFollowHeaderView f364194d;

    public b0(FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView) {
        this.f364194d = finderQQMusicFollowHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364194d.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
