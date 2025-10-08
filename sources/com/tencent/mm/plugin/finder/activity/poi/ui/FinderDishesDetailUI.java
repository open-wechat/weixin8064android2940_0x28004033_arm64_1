package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.m2;
import g32.d6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import rg0.j1;
import wq4.kw5;
import wq4.tg2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderDishesDetailUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: r, reason: collision with root package name */
    public int f96098r;

    /* renamed from: s, reason: collision with root package name */
    public tg2 f96099s;

    /* renamed from: q, reason: collision with root package name */
    public final String f96097q = "Finder.FinderDishesDetailUI";

    /* renamed from: t, reason: collision with root package name */
    public final int f96100t = 3;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f96101u = new ArrayList();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int N6() {
        return 304;
    }

    public final void T6() {
        kw5 kw5Var;
        kw5 kw5Var2 = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var2.parseFrom(byteArrayExtra);
                kw5Var = kw5Var2;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        long longExtra = getIntent().getLongExtra("key_from_object_id", 0L);
        long longExtra2 = getIntent().getLongExtra("key_topic_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_recommend_dishes_detail_by_pass");
        String str = stringExtra == null ? "" : stringExtra;
        int i16 = this.f96098r;
        if (i16 >= this.f96100t) {
            return;
        }
        this.f96098r = i16 + 1;
        if (kw5Var != null) {
            j1.n().f345592b.g(new d6(longExtra2, str, kw5Var, null, longExtra, 8, null));
            j1.n().f345592b.a(8364, this);
        }
    }

    public final void U6() {
        View viewFindViewById = findViewById(R.id.lbi);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "requestFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "requestFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.m2g);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "requestFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "requestFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new f(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dbt;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.lw9);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderDishesDetailUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 2, 4, false);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.Xd(this, q22.e.f332550a.a(this, getIntent()));
        setBackBtn(new d(this));
        View viewFindViewById = findViewById(R.id.qib);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        T6();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof d6) {
            j1.n().f345592b.s(8364, this);
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.protobuf.f fVar = ((d6) n1Var).f235424h.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiRecommendDishesDetailResponse");
                this.f96099s = (tg2) fVar;
                ah0.v.V(new e(this));
                return;
            }
            m2.e(this.f96097q, "errCode=" + i17 + ", errMsg=" + str, null);
        }
    }
}
