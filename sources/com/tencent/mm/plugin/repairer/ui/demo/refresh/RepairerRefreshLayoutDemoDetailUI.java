package com.tencent.mm.plugin.repairer.ui.demo.refresh;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoEightFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFiveFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFourFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoOneFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSevFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSixFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoThreeFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoTwoFragment;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import tw4.a;

@a(1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/RepairerRefreshLayoutDemoDetailUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class RepairerRefreshLayoutDemoDetailUI extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f148744e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cf8;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Fragment demoOneFragment;
        super.onCreate(bundle);
        this.f148744e = getIntent().getIntExtra("KEY_SHOW_TYPE", 0);
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        o.f(i2VarBeginTransaction, "beginTransaction(...)");
        switch (this.f148744e) {
            case 1:
                setMMTitle("RecyclerView Demo");
                demoOneFragment = new DemoOneFragment();
                break;
            case 2:
                setMMTitle("NestScrollView Demo");
                demoOneFragment = new DemoTwoFragment();
                break;
            case 3:
                setMMTitle("CoordinatorLayout Demo");
                demoOneFragment = new DemoThreeFragment();
                break;
            case 4:
                setMMTitle("ListView Demo");
                demoOneFragment = new DemoFourFragment();
                break;
            case 5:
                setMMTitle("Stagger Layout Demo");
                demoOneFragment = new DemoFiveFragment();
                break;
            case 6:
                setMMTitle("PageSnapHelper Demo");
                demoOneFragment = new DemoSixFragment();
                break;
            case 7:
                setMMTitle("NoMoreData Demo");
                demoOneFragment = new DemoSevFragment();
                break;
            case 8:
                setMMTitle("\u5c5e\u6027\u8bbe\u7f6e Demo");
                demoOneFragment = new DemoEightFragment();
                break;
            case 9:
                setMMTitle("\u6a2a\u5411\u6ed1\u52a8 Demo");
                demoOneFragment = new DemoNineFragment();
                break;
            default:
                new DemoOneFragment();
                demoOneFragment = new Fragment();
                break;
        }
        i2VarBeginTransaction.h(R.id.jmc, demoOneFragment, null, 1);
        i2VarBeginTransaction.d();
    }
}
