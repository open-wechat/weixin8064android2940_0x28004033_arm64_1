package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.rq;
import com.tencent.mm.plugin.finder.viewmodel.component.sq;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import wq4.yw3;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLivePurchaseMicListUI;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLivePurchaseMicListUI extends FinderHomeTabFragment {

    /* renamed from: t */
    public final FinderJumpInfo f103621t;

    public FinderLivePurchaseMicListUI(FinderJumpInfo finderJumpInfo) {
        this.f103621t = finderJumpInfo;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.o1.a(sq.class);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String string;
        String string2;
        String string3;
        super.onActivityCreated(bundle);
        FinderJumpInfo jumpInfo = this.f103621t;
        if (jumpInfo != null) {
            sq sqVar = (sq) d05.z.f207384a.b(this).a(sq.class);
            sqVar.getClass();
            kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
            SystemClock.elapsedRealtime();
            new ArrayList();
            new HashMap();
            new HashMap();
            new HashMap();
            new HashMap();
            new ArrayList();
            new ArrayList();
            new ArrayList();
            yw3 lite_app_info = jumpInfo.getLite_app_info();
            String string4 = lite_app_info != null ? lite_app_info.getString(0) : null;
            Bundle bundle2 = new Bundle();
            String str = "";
            if (lite_app_info == null || (string = lite_app_info.getString(1)) == null) {
                string = "";
            }
            if (lite_app_info == null || (string2 = lite_app_info.getString(2)) == null) {
                string2 = "";
            }
            if (lite_app_info != null && (string3 = lite_app_info.getString(10)) != null) {
                str = string3;
            }
            bundle2.putString("appId", string4);
            bundle2.putString(ConstantsKinda.INTENT_LITEAPP_PATH, string);
            bundle2.putString("query", string2);
            bundle2.putString("minVersion", str);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).le(sqVar.f127792f, bundle2, true, false, new rq(sqVar));
        }
    }
}
