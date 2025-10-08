package com.tencent.mm.plugin.finder.profile;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.profile.uic.ld;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Set;
import kotlin.Metadata;
import ph5.o1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileProductFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileProductFragment extends FinderHomeTabFragment {

    /* renamed from: t, reason: collision with root package name */
    public final String f116372t;

    public FinderProfileProductFragment() {
        super(110);
        this.f116372t = String.valueOf(System.currentTimeMillis());
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(ld.class);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intent intent;
        super.onCreate(bundle);
        lq1.v vVarLd = ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.FinderProfileProductPage);
        FragmentActivity activity = getActivity();
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        kq1.a aVar = (kq1.a) vVarLd;
        aVar.Wd(this, "finderuin", stringExtra);
        aVar.Wd(this, "report_session_id", this.f116372t);
        aVar.xd(this, 4, 12, false);
    }
}
