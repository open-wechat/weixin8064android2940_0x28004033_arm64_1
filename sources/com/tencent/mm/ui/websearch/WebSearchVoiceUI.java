package com.tencent.mm.ui.websearch;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.websearch.m;
import com.tencent.mm.ui.MMActivity;
import s35.h;
import tw4.a;
import x45.b;
import x45.c;

@a(7)
/* loaded from: classes12.dex */
public class WebSearchVoiceUI extends MMActivity {

    /* renamed from: e */
    public m f197834e;

    /* renamed from: f */
    public View f197835f;

    /* renamed from: g */
    public String f197836g;

    /* renamed from: h */
    public String f197837h;

    /* renamed from: i */
    public int f197838i;

    /* renamed from: m */
    public int f197839m;

    /* renamed from: n */
    public h f197840n = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9o;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean initNavigationSwipeBack() {
        boolean zInitNavigationSwipeBack = super.initNavigationSwipeBack();
        if (!isSupportNavigationSwipeBack()) {
            s35.a.a(getContentView(), getResources().getColor(R.color.aac), true);
        }
        return zInitNavigationSwipeBack;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        super.initSwipeBack();
        if (getSwipeBackLayout() != null && getSwipeBackLayout().getChildCount() > 0) {
            View childAt = getSwipeBackLayout().getChildAt(0);
            getSwipeBackLayout().removeView(childAt);
            h hVar = new h(this);
            this.f197840n = hVar;
            hVar.addView(childAt, new FrameLayout.LayoutParams(-1, -1));
            getSwipeBackLayout().addView(this.f197840n);
            getSwipeBackLayout().setContentView(this.f197840n);
        }
        s35.a.a(getContentView(), getResources().getColor(R.color.aac), true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtnColorFilter(R.color.BW_0);
        setMMTitleColor(-16777216);
        if (getSupportActionBar() != null) {
            getSupportActionBar().j().setBackgroundColor(getResources().getColor(R.color.aac));
            getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.aac)));
        }
        setBackBtn(new b(this));
        if (getIntent() != null) {
            this.f197836g = getIntent().getStringExtra("sessionId");
            this.f197837h = getIntent().getStringExtra("subSessionId");
            this.f197838i = getIntent().getIntExtra("key_scene", -1);
            this.f197839m = getIntent().getIntExtra("key_is_nav_voice", 0);
        }
        this.f197835f = findViewById(R.id.p7f);
        this.mController.K();
        if (this.f197834e == null) {
            m mVar = new m(getContext(), false, null);
            this.f197834e = mVar;
            mVar.setCallback(new c(this));
        }
        this.f197834e.d();
        m mVar2 = this.f197834e;
        if (mVar2.F) {
            mVar2.F = false;
            View viewFindViewById = mVar2.findViewById(R.id.p5q);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i16 = mVar2.E;
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, i16);
            }
            layoutParams.height = i16;
            viewFindViewById.setLayoutParams(layoutParams);
            mVar2.f();
            mVar2.requestLayout();
        }
        this.f197834e.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        ((ViewGroup) findViewById(R.id.m7g)).addView(this.f197834e, layoutParams2);
        g0.INSTANCE.c(15178, 1, Long.valueOf(System.currentTimeMillis()), "", this.f197836g, this.f197837h, Integer.valueOf(this.f197838i), Integer.valueOf(this.f197839m));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m mVar = this.f197834e;
        if (mVar != null) {
            mVar.c();
        }
    }
}
