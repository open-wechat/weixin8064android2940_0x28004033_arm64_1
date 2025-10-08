package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.CustomViewPager;
import ko1.s4;
import ko1.v4;
import ko1.w4;
import kotlin.Metadata;
import p55.d;
import rg0.a2;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingTabsUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class CleanChattingTabsUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public long f90363e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b6z;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        hideActionbarLine();
        setMMTitle(R.string.b8m);
        setBackBtn(new s4(this));
        CustomViewPager customViewPager = (CustomViewPager) findViewById(R.id.kod);
        customViewPager.setCanSlide(false);
        customViewPager.setAdapter(new v4(this, getSupportFragmentManager()));
        TabLayout tabLayout = (TabLayout) findViewById(R.id.qgv);
        tabLayout.a(new w4(customViewPager, tabLayout));
    }
}
