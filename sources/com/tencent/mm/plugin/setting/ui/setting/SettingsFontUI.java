package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.widget.FontSelectorView;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.HashSet;

@tw4.a(17)
/* loaded from: classes7.dex */
public class SettingsFontUI extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f150988e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f150989f = 2;

    /* renamed from: g, reason: collision with root package name */
    public int f150990g = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f37058sa);

    /* renamed from: h, reason: collision with root package name */
    public float f150991h = 1.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f150992i = 1.0f;

    /* renamed from: m, reason: collision with root package name */
    public float f150993m = 1.0f;

    /* renamed from: n, reason: collision with root package name */
    public int f150994n;

    public static void L6(SettingsFontUI settingsFontUI, ImageView imageView, int i16) {
        settingsFontUI.getClass();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        float fG = js4.e.g() / hp3.e.c(i16);
        if (layoutParams != null) {
            layoutParams.width = (int) (is4.a.f(settingsFontUI.getContext(), R.dimen.f36727iv) * fG);
            layoutParams.height = (int) (is4.a.f(settingsFontUI.getContext(), R.dimen.f36727iv) * fG);
            imageView.setLayoutParams(layoutParams);
        }
    }

    public static float M6(Context context) {
        float fN = is4.a.n(context);
        is4.a.x(context);
        if (fN == 1.0f || fN == is4.a.y(context) || fN == is4.a.w(context) || fN == is4.a.z(context) || fN == is4.a.s(context) || fN == is4.a.t(context) || fN == is4.a.u(context) || fN == is4.a.v(context)) {
            return fN;
        }
        is4.a.x(context);
        return 1.0f;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEvent(keyEvent);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11609, Integer.valueOf(this.f150988e), Integer.valueOf(this.f150989f), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "choose font size kvReport logID:%s , changeFontSize: %s, curFontSize:%s", 11609, Integer.valueOf(this.f150988e), Integer.valueOf(this.f150989f));
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.izv);
        float fM6 = M6(getContext());
        this.f150991h = fM6;
        this.f150992i = fM6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "fontSizeBefore=" + this.f150991h, null);
        ImageView imageView = (ImageView) findViewById(R.id.f40330bk3);
        ImageView imageView2 = (ImageView) findViewById(R.id.a_5);
        ImageView imageView3 = (ImageView) findViewById(R.id.a_6);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) findViewById(R.id.mpo);
        MMNeat7extView mMNeat7extView2 = (MMNeat7extView) findViewById(R.id.mpm);
        MMNeat7extView mMNeat7extView3 = (MMNeat7extView) findViewById(R.id.mpn);
        if (rg0.j1.a()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, nt0.w1.s());
        }
        int iF = (int) (is4.a.f(getContext(), R.dimen.f37058sa) / js4.e.f284028g);
        this.f150990g = iF;
        mMNeat7extView2.setMaxWidth(iF);
        mMNeat7extView3.setMaxWidth(this.f150990g);
        FontSelectorView fontSelectorView = (FontSelectorView) findViewById(R.id.gbg);
        float fM62 = M6(getContext());
        if (fM62 != hp3.e.a(getContext())) {
            hp3.e.e(getContext(), fM62);
        }
        if (fM62 < is4.a.y(getContext()) || fM62 > is4.a.v(getContext())) {
            fM62 = is4.a.y(getContext());
        }
        fontSelectorView.setSliderIndex(fM62 == is4.a.y(getContext()) ? 0 : fM62 == is4.a.w(getContext()) ? 2 : fM62 == is4.a.z(getContext()) ? 3 : fM62 == is4.a.s(getContext()) ? 4 : fM62 == is4.a.t(getContext()) ? 5 : fM62 == is4.a.u(getContext()) ? 6 : fM62 == is4.a.v(getContext()) ? 7 : 1);
        fontSelectorView.setOnChangeListener(new dc(this, mMNeat7extView, mMNeat7extView2, mMNeat7extView3, imageView, imageView2, imageView3));
        this.f150989f = is4.a.o(getContext());
        setBackBtn(new ec(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new fc(this), null, com.tencent.mm.ui.xa.GREEN);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 1) {
            return super.onKeyDown(i16, keyEvent);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11609, Integer.valueOf(this.f150988e), Integer.valueOf(this.f150989f), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "choose font size kvReport logID:%s , changeFontSize: %s, curFontSize:%s", 11609, Integer.valueOf(this.f150988e), Integer.valueOf(this.f150989f));
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(op3.f.class);
    }
}
