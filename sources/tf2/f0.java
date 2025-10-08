package tf2;

import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.bb2;

/* loaded from: classes2.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderQQMusicFollowHeaderView f364207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f364208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bb2 f364209f;

    public f0(FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView, FinderObject finderObject, bb2 bb2Var) {
        this.f364207d = finderQQMusicFollowHeaderView;
        this.f364208e = finderObject;
        this.f364209f = bb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$refreshView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderQQMusicFollowHeaderView.f114527n;
        this.f364207d.c(this.f364208e, this.f364209f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$refreshView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
