package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.nk;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusShowExpireStatusUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TextStatusShowExpireStatusUI extends MMSecDataActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.czd;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        RelativeLayout.LayoutParams layoutParams = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusShowExpireStatusUI", "onCreate: ", null);
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        getWindow().setNavigationBarColor(getResources().getColor(R.color.f35355w));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.f40189b03);
        if (viewGroup != null) {
            int iH = is4.a.h(this, R.dimen.f36531dc) + nk.h(this);
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = iH;
                layoutParams = layoutParams3;
            }
            viewGroup.setLayoutParams(layoutParams);
            viewGroup.setOnClickListener(new cf(this));
        }
    }
}
