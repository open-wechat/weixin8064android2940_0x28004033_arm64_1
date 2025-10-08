package com.tencent.mm.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes6.dex */
public abstract class SearchBarUI extends BaseActivity implements wg {
    public xg A;

    @Override // com.tencent.mm.ui.wg
    public void onClickBackBtn(View view) {
        finish();
    }

    @Override // com.tencent.mm.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        F6(0, 0, "", new rg(this), null, t1.SEARCH);
        H6(new sg(this), 0, r1.BACK);
    }
}
