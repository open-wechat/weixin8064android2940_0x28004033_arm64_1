package com.tencent.mm.plugin.game.ui;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMDotView;

@tw4.a(19)
/* loaded from: classes9.dex */
public class GameGalleryUI extends MMActivity implements ViewPager.OnPageChangeListener {

    /* renamed from: e, reason: collision with root package name */
    public ViewPager f132415e;

    /* renamed from: f, reason: collision with root package name */
    public MMDotView f132416f;

    /* renamed from: g, reason: collision with root package name */
    public String f132417g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f132418h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f132419i = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45202bg5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        hideTitleView();
        this.f132415e = (ViewPager) findViewById(R.id.gl_);
        this.f132416f = (MMDotView) findViewById(R.id.gld);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("URLS");
        if (stringArrayExtra == null) {
            finish();
            return;
        }
        int intExtra = getIntent().getIntExtra("CURRENT", 0);
        if (intExtra < 0 || intExtra >= stringArrayExtra.length) {
            intExtra = 0;
        }
        this.f132417g = getIntent().getStringExtra("REPORT_APPID");
        this.f132418h = getIntent().getIntExtra("REPORT_SCENE", -1);
        this.f132419i = getIntent().getIntExtra("SOURCE_SCENE", 0);
        this.f132415e.setAdapter(new p3(this, stringArrayExtra));
        this.f132415e.setOnPageChangeListener(this);
        this.f132415e.setCurrentItem(intExtra, false);
        this.f132416f.setInvertedStyle(true);
        this.f132416f.setDotCount(stringArrayExtra.length);
        this.f132416f.setSelectedDot(intExtra);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        if (intExtra == 0) {
            com.tencent.mm.game.report.l.f(this, this.f132418h, TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY, 1, 12, this.f132417g, this.f132419i, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        this.f132416f.setSelectedDot(i16);
        com.tencent.mm.game.report.l.f(this, this.f132418h, TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY, i16 + 1, 12, this.f132417g, this.f132419i, null);
    }
}
