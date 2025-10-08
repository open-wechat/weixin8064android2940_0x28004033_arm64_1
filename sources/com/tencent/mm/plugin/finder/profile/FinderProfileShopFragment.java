package com.tencent.mm.plugin.finder.profile;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.rf;
import com.tencent.mm.plugin.finder.profile.uic.sf;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.p5;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import ph5.o1;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileShopFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileShopFragment extends FinderHomeTabFragment implements sf {
    public FinderProfileShopFragment() {
        super(110);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(rf.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() throws JSONException {
        super.T();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long longExtra = activity.getIntent().getLongExtra("finder_from_feed_id", 0L);
            jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
            Object objValueOf = jzVar != null ? Integer.valueOf(jzVar.f126828i) : 0L;
            p5 p5Var = p5.f230556a;
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).J3();
            lf0.g gVar = new lf0.g();
            gVar.h("finderusername", activity.getIntent().getStringExtra("finder_username"));
            gVar.h("from_commentscene", objValueOf);
            gVar.h("from_feedid", ah0.v.t(longExtra));
            p5Var.d(al2VarJ3, "prodtab", true, gVar);
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        rf rfVar = (rf) d05.z.f207384a.b(this).e(rf.class);
        if (rfVar != null) {
            oh5.g gVar = rfVar.f117290o;
            if (z16) {
                ((y32.c0) ((oh5.n) gVar).getValue()).f429108b.setBackgroundResource(R.color.a9e);
            } else {
                ((y32.c0) ((oh5.n) gVar).getValue()).f429108b.setBackgroundResource(R.color.f35335f);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
    }
}
