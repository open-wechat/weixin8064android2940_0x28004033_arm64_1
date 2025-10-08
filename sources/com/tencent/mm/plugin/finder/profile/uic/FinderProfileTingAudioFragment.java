package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Set;
import kotlin.Metadata;
import wq4.ts0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTingAudioFragment extends FinderHomeTabFragment implements sf {

    /* renamed from: t */
    public g32.n6 f116546t;

    /* renamed from: u */
    public final IResponse f116547u;

    public FinderProfileTingAudioFragment(g32.n6 scene, IResponse initIResponse) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(initIResponse, "initIResponse");
        this.f116546t = scene;
        this.f116547u = initIResponse;
        this.f121580p = 305;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        ts0 ts0VarR = this.f116546t.R();
        boolean z16 = false;
        if (ts0VarR != null && ts0VarR.getInteger(1) > 0 && ts0VarR.getList(0).size() > 0) {
            z16 = true;
        }
        return ph5.o1.a(z16 ? FinderProfileTingAudioWithCollectionUIC.class : FinderProfileTingAudioUIC.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        if (x74.l.f421331a.i(getContext())) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Kd(this, 46003);
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderProfileTingAudioFragment);
    }
}
