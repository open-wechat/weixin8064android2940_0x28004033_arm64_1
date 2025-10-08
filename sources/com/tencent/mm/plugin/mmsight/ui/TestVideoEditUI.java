package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Rect;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import vj.m6;
import vj.n9;
import vj.p9;
import vj.q9;

/* loaded from: classes13.dex */
public class TestVideoEditUI extends MMActivity implements m6 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f140460f = 0;

    /* renamed from: e, reason: collision with root package name */
    public q9 f140461e;

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, vj.m6
    public void g5() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cyi;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f140461e.e()) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fullScreenNoTitleBar(true);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.cgi);
        ((k70.e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
        yi.l lVar = new yi.l();
        this.f140461e = lVar;
        n9 n9Var = new n9();
        n9Var.f383233b = false;
        n9Var.f383234c = true;
        n9Var.f383237f = new Rect(0, 0, 1080, 1080);
        n9Var.f383232a = p9.VIDEO;
        lVar.d(n9Var);
        vj.s sVarC = this.f140461e.c(getContext());
        sVarC.setActionBarCallback(this);
        frameLayout.addView(sVarC, new FrameLayout.LayoutParams(-1, -1));
        sVarC.setSelectedFeatureListener(new v3(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f140461e.f();
    }

    @Override // vj.m6
    public void onFinish() {
        this.f140461e.g(new w3(this), true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
    }
}
