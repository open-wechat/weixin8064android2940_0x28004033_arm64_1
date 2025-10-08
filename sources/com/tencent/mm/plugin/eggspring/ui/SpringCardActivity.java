package com.tencent.mm.plugin.eggspring.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt1.a;
import lt1.b;
import lt1.c;
import lt1.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/eggspring/ui/SpringCardActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-eggspring_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SpringCardActivity extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public MMAnimateView f92055e;

    /* renamed from: f, reason: collision with root package name */
    public MMAnimateView f92056f;

    /* renamed from: g, reason: collision with root package name */
    public l2 f92057g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f92058h;

    /* renamed from: i, reason: collision with root package name */
    public r3 f92059i;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f92060m = new b(this);

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        r3 r3Var = this.f92059i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cve;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1001) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        getWindow().addFlags(2097280);
        new Handler(getMainLooper());
        setMMTitle("");
        setBackBtn(new c(this), R.raw.icons_outlined_close);
        int color = getContext().getResources().getColor(R.color.a6x);
        setActionbarColor(color);
        if (gk.g(color)) {
            updateBackBtn(gk.e(this, R.raw.icons_outlined_close, -1));
        } else {
            updateBackBtn(gk.e(this, R.raw.icons_outlined_close, -16777216));
        }
        hideActionbarLine();
        getWindow().getDecorView().setSystemUiVisibility(2050);
        supportLightStatusBar();
        View viewFindViewById = findViewById(R.id.m7o);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.ixx);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f92055e = (MMAnimateView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ixy);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f92056f = (MMAnimateView) viewFindViewById3;
        a aVar = new a(this);
        MMAnimateView mMAnimateView = this.f92055e;
        if (mMAnimateView == null) {
            o.o("luckyBagLoadingImg");
            throw null;
        }
        mMAnimateView.setOnClickListener(aVar);
        MMAnimateView mMAnimateView2 = this.f92056f;
        if (mMAnimateView2 == null) {
            o.o("luckyBagLoop");
            throw null;
        }
        mMAnimateView2.setOnClickListener(aVar);
        d dVar = new d();
        this.f92057g = dVar;
        x.INSTANCE.a(dVar);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.SpringCardActivity", "onDestroy: ", null);
        x xVar = x.INSTANCE;
        l2 l2Var = this.f92057g;
        if (l2Var != null) {
            xVar.p(l2Var);
        } else {
            o.o("appForegroundLis");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.SpringCardActivity", "onResume: ", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.SpringCardActivity", "onStop: " + this.f92058h, null);
        if (this.f92058h) {
            finish();
        }
    }
}
