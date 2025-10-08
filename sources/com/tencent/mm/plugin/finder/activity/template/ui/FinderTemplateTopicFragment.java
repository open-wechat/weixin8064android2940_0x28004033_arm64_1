package com.tencent.mm.plugin.finder.activity.template.ui;

import ah0.v;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;
import r22.u;
import r22.x;
import wq4.gm6;
import wq4.vr2;
import wq4.wt2;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/template/ui/FinderTemplateTopicFragment;", "Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTemplateTopicFragment extends FinderActivityFragment {

    /* renamed from: w */
    public final vr2 f96314w;

    public FinderTemplateTopicFragment(vr2 topicInfo) {
        o.g(topicInfo, "topicInfo");
        this.f96314w = topicInfo;
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, u.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 195;
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment
    public FinderTabUIC d0(FragmentActivity activity) {
        o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(x.class);
        o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        gm6 gm6Var;
        super.onCreate(bundle);
        gu guVar = (gu) d05.z.f207384a.b(this).a(gu.class);
        vr2 vr2Var = this.f96314w;
        guVar.C3("topicId", v.t(vr2Var.getLong(1)));
        wt2 wt2Var = (wt2) vr2Var.getCustom(23);
        String str = (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null) ? null : gm6Var.f400051d;
        if (str == null) {
            str = "";
        }
        guVar.C3("templateid", str);
        guVar.B3("tab_type", this.f121580p);
        guVar.B3("enter_source", guVar.getActivity().getIntent().getIntExtra("key_entrance_source_type", 0));
    }
}
