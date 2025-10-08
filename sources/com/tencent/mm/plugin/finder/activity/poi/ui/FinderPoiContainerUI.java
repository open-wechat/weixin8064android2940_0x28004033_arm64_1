package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.HashSet;
import kotlin.Metadata;
import pp2.l8;
import pp2.u6;
import tw4.c9;
import wq4.kw5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiContainerUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@c9
@tw4.a(32)
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderPoiContainerUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e6g;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        double doubleExtra = getIntent().getDoubleExtra("kwebmap_slat", 0.0d);
        double doubleExtra2 = getIntent().getDoubleExtra("kwebmap_lng", 0.0d);
        String stringExtra = getIntent().getStringExtra("kPoiid");
        String stringExtra2 = getIntent().getStringExtra("Kwebmap_locaion");
        String stringExtra3 = getIntent().getStringExtra("kPoiName");
        kw5 kw5Var = new kw5();
        kw5Var.set(1, Float.valueOf((float) doubleExtra));
        kw5Var.set(0, Float.valueOf((float) doubleExtra2));
        kw5Var.set(5, stringExtra);
        kw5Var.set(4, stringExtra2);
        kw5Var.set(3, stringExtra3);
        getIntent().putExtra("key_location", kw5Var.toByteArray());
        getIntent().putExtra("key_from_type", l8.f329502f);
        getIntent().putExtra("key_entrance_type", 3);
        Intent intent = getIntent();
        kotlin.jvm.internal.o.g(intent, "intent");
        c1 c1VarA = d05.z.f207384a.a(this).a(ki.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ki kiVar = (ki) c1VarA;
        intent.putExtra("key_half_screen_mode", q22.a.f332540f);
        VASCommonFragment vASCommonFragmentA = j45.o0.a(FinderFlutterPOIActivity.class, intent, false, false, false, null, 60, null);
        bo2.q qVarE3 = ki.E3(kiVar, vASCommonFragmentA, null, null, 6, null);
        kiVar.B3(new n22.g(kiVar, this));
        int iG = nk.g(this);
        if (iG > 0 && qVarE3 != null) {
            qVarE3.setExpandHeight(qVarE3.getF124080e() + iG);
            FrameLayout centerContainer = qVarE3.getCenterContainer();
            centerContainer.setPadding(centerContainer.getPaddingLeft(), centerContainer.getPaddingTop(), centerContainer.getPaddingRight(), iG + qVarE3.getCenterContainer().getPaddingBottom());
        }
        VASActivity vASActivity = vASCommonFragmentA.f197740p;
        kotlin.jvm.internal.o.e(vASActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity");
        kotlin.jvm.internal.o.d(qVarE3);
        FinderFlutterPOIActivity.a7((FinderFlutterPOIActivity) vASActivity, this, vASCommonFragmentA, qVarE3, null, null, 4, yt4.g0.D.f439617e, 24, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        setTheme(R.style.f49921m2);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(u6.class)));
    }
}
