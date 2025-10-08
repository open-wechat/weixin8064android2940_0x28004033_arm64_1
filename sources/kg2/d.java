package kg2;

import android.content.Intent;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageUI;
import ea.i;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes9.dex */
public final class d implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFindPageUI f289163a;

    public d(FinderLiveFindPageUI finderLiveFindPageUI) {
        this.f289163a = finderLiveFindPageUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        i iVarK;
        FinderLiveFindPageUI finderLiveFindPageUI = this.f289163a;
        View view = finderLiveFindPageUI.f114595s.f193371h;
        TabLayout tabLayout = view != null ? (TabLayout) view.findViewById(R.id.nv8) : null;
        Object obj = (tabLayout == null || (iVarK = tabLayout.k(tabLayout != null ? tabLayout.getSelectedTabPosition() : 0)) == null) ? null : iVarK.f219935a;
        pg2.i iVar = obj instanceof pg2.i ? (pg2.i) obj : null;
        int i16 = iVar != null ? iVar.f327051c : -1;
        l[] lVarArr = new l[2];
        Intent intent = finderLiveFindPageUI.getIntent();
        lVarArr[0] = new l("enter_from_type", intent != null ? Integer.valueOf(intent.getIntExtra("enter_from_type", -1)) : null);
        lVarArr[1] = new l("live_tab_id", Integer.valueOf(i16));
        return c1.j(lVarArr);
    }
}
