package com.tencent.mm.plugin.finder.profile;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.profile.uic.g2;
import com.tencent.mm.plugin.finder.profile.uic.sf;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import ph5.o1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileCourseFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileCourseFragment extends FinderHomeTabFragment implements sf {

    /* renamed from: t, reason: collision with root package name */
    public List f116361t;

    /* renamed from: u, reason: collision with root package name */
    public String f116362u;

    public FinderProfileCourseFragment() {
        this.f121580p = 105;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(g2.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        g2 g2Var = (g2) d05.z.f207384a.b(this).e(g2.class);
        if (g2Var != null) {
            oh5.g gVar = g2Var.f116784m;
            if (z16) {
                ((y32.b0) ((oh5.n) gVar).getValue()).f429102b.setBackgroundResource(R.color.a9e);
            } else {
                ((y32.b0) ((oh5.n) gVar).getValue()).f429102b.setBackgroundResource(R.color.f35335f);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        List list = this.f116361t;
        String str = this.f116362u;
        if (list == null || str == null) {
            return;
        }
        g2 g2Var = (g2) d05.z.f207384a.b(this).a(g2.class);
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        g2Var.getClass();
        g2Var.B3().f101701f = list;
        g2Var.B3().f101702g = gVar;
        BaseFeedLoader.requestInit$default(g2Var.B3(), false, 1, null);
    }
}
