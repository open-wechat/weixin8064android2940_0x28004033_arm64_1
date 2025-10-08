package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.u71;
import wq4.v71;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI;", "Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FInderPoiMediaLbsListUI extends FinderPoiNormalLbsListUI {
    public static final /* synthetic */ int T = 0;
    public boolean R;
    public String Q = "";
    public h0 S = h0.f96160e;

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    /* renamed from: W6, reason: from getter */
    public h0 getS() {
        return this.S;
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public h0 Y6() {
        return h0.f96160e;
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public String Z6() throws Resources.NotFoundException {
        if (this.R) {
            String string = getContext().getResources().getString(R.string.nq8);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = getContext().getResources().getString(R.string.nq7);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public h0 a7() {
        return h0.f96160e;
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public l22.e b7() {
        return new l22.e(new v71(), 7, false, null, null, (GalleryItem$MediaItem) getIntent().getParcelableExtra("key_media_item"), false, 92, null);
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public void c7() {
        super.c7();
        String stringExtra = getIntent().getStringExtra("key_media_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.Q = stringExtra;
        boolean booleanExtra = getIntent().getBooleanExtra("key_is_video", false);
        this.R = booleanExtra;
        oh5.l lVarF = booleanExtra ? j42.k.f(this.Q) : j42.k.c(this.Q);
        f0 f0Var = this.f96121J;
        if (lVarF != null) {
            u71 u71Var = new u71();
            u71Var.set(1, Float.valueOf((float) ((Number) lVarF.f319907d).doubleValue()));
            u71Var.set(0, Float.valueOf((float) ((Number) lVarF.f319908e).doubleValue()));
            f0Var.f96152g = u71Var;
        }
        f0Var.f96147b.add(b7());
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public void d7() {
        super.d7();
        View viewFindViewById = findViewById(R.id.qvz);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.f42665tn0);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FInderPoiMediaLbsListUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new a(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI
    public void g7(h0 h0Var) {
        kotlin.jvm.internal.o.g(h0Var, "<set-?>");
        this.S = h0Var;
    }

    public final void h7() {
        r1 r1Var = new r1(getContext());
        String string = getContext().getResources().getString(R.string.nq6);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r1Var.g(string);
        r1Var.a(true);
        r1Var.j(getContext().getResources().getString(R.string.f46319sg));
        r1Var.m(R.string.f45982ib);
        r1Var.k(getContext().getResources().getColor(R.color.Link_100));
        r1Var.l(new b(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        hideVKB();
        h7();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        h7();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.activity.poi.ui.FinderPoiNormalLbsListUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FinderPoiNormalLbsListUI.f7(this, null, false, false, true, this.S, this.R ? 4 : 2, 7, null);
    }
}
