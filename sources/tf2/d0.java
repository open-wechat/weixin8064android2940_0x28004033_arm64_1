package tf2;

import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderQQMusicFollowHeaderView f364199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f364200e;

    public d0(FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView, FinderObject finderObject) {
        this.f364199d = finderQQMusicFollowHeaderView;
        this.f364200e = finderObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j0 j0Var = this.f364199d.f114533i;
        if (j0Var == null) {
            kotlin.jvm.internal.o.o("topicFollowHelper");
            throw null;
        }
        j0Var.a(this.f364200e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
