package com.tencent.mm.plugin.setting.ui.fixtools;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMWizardActivity;
import kotlin.Metadata;
import pp3.f;
import pp3.g;
import pp3.h;
import pp3.i;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FixToolsFileListUI extends MMWizardActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f150695f = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bal;
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f_v);
        View viewFindViewById = findViewById(R.id.gt6);
        View viewFindViewById2 = findViewById(R.id.ngc);
        View viewFindViewById3 = findViewById(R.id.gt_);
        viewFindViewById.setOnClickListener(new f(this));
        viewFindViewById3.setOnClickListener(new g(this));
        viewFindViewById2.setOnClickListener(new h(this));
        setBackBtn(new i(this));
    }
}
