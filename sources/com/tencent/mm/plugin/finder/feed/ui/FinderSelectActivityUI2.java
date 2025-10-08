package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSelectActivityUI2;", "Lcom/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSelectActivityUI2 extends FinderSearchBaseUI {
    public FinderActivitySearchLoader B;

    /* renamed from: z, reason: collision with root package name */
    public final String f103778z = "Finder.FinderActivitySearchUI";
    public final qk2.f A = new qk2.f();
    public String C = "";

    @Override // com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI
    public rk2.o T6() {
        FinderActivitySearchLoader finderActivitySearchLoader = this.B;
        if (finderActivitySearchLoader != null) {
            return finderActivitySearchLoader;
        }
        kotlin.jvm.internal.o.o("feedloader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI
    public rk2.p X6() {
        return this.A;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.adv;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setResult(-1, intent);
        if (i17 != -1 || isFinishing()) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("vst_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.C = stringExtra;
        FinderActivitySearchLoader finderActivitySearchLoader = new FinderActivitySearchLoader();
        finderActivitySearchLoader.f118240f = new zh(this, finderActivitySearchLoader);
        this.B = finderActivitySearchLoader;
        super.onCreate(bundle);
        WxRecyclerAdapter wxRecyclerAdapter = this.f118495t;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20416o = new ai(this);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
