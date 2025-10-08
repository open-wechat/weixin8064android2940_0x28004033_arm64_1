package com.tencent.mm.plugin.finder.profile;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.profile.uic.sf;
import com.tencent.mm.plugin.finder.profile.uic.vb;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import ph5.o1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileNativeDramaFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileNativeDramaFragment extends FinderHomeTabFragment implements sf {

    /* renamed from: t, reason: collision with root package name */
    public List f116364t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f116365u;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(vb.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        vb vbVar = (vb) d05.z.f207384a.b(this).e(vb.class);
        if (vbVar != null) {
            if (z16) {
                vbVar.C3().f429102b.setBackgroundResource(R.color.a9e);
            } else {
                vbVar.C3().f429102b.setBackgroundResource(R.drawable.abi);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        List list = this.f116364t;
        com.tencent.mm.protobuf.g gVar = this.f116365u;
        if (list == null || gVar == null) {
            return;
        }
        vb vbVar = (vb) d05.z.f207384a.b(this).a(vb.class);
        vbVar.getClass();
        vbVar.B3().f101720f = list;
        vbVar.B3().f101721g = gVar;
        BaseFeedLoader.requestInit$default(vbVar.B3(), false, 1, null);
    }
}
