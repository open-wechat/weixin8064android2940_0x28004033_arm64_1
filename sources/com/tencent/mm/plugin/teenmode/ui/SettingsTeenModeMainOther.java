package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public class SettingsTeenModeMainOther extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f162991e;

    /* renamed from: f, reason: collision with root package name */
    public MMImageView f162992f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f162993g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f162994h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cmb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        int i16;
        int i17;
        int i18;
        int i19;
        super.onCreate(bundle);
        String string4 = "";
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f162991e = (WeImageView) findViewById(R.id.h7s);
        this.f162992f = (MMImageView) findViewById(R.id.gnd);
        this.f162993g = (TextView) findViewById(R.id.odf);
        this.f162994h = (TextView) findViewById(R.id.cut);
        int intExtra = getIntent().getIntExtra("biz_type", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMainOther", "type:%s", Integer.valueOf(intExtra));
        int i26 = R.color.f35336g;
        int i27 = R.color.f35367a7;
        switch (intExtra) {
            case 1:
                string2 = getString(R.string.jsp);
                string3 = getString(R.string.f47009bp2);
                i16 = R.raw.icons_outlined_news;
                int i28 = i27;
                i19 = i16;
                i26 = i28;
                int i29 = i19;
                i18 = i26;
                i17 = i29;
                break;
            case 2:
                string2 = getString(R.string.jsd);
                string3 = getString(R.string.bou);
                i17 = R.raw.icons_outlined_searchlogo;
                i18 = R.color.f35373ac;
                break;
            case 3:
                this.f162991e.setVisibility(8);
                this.f162992f.setVisibility(0);
                string = getString(R.string.jsh);
                string4 = getString(R.string.bow);
                i17 = -1;
                i18 = -1;
                String str = string;
                string3 = string4;
                string2 = str;
                break;
            case 4:
                string2 = getString(R.string.jsj);
                string3 = getString(R.string.box);
                i19 = R.raw.icons_outlined_nearby;
                int i292 = i19;
                i18 = i26;
                i17 = i292;
                break;
            case 5:
                string2 = getString(R.string.jsn);
                string3 = getString(R.string.f47007bp0);
                i19 = R.raw.icons_outlined_shake;
                int i2922 = i19;
                i18 = i26;
                i17 = i2922;
                break;
            case 6:
                string2 = getString(R.string.jso);
                string3 = getString(R.string.f47008bp1);
                i17 = R.raw.icons_outlined_shop;
                i18 = R.color.f35373ac;
                break;
            case 7:
                string2 = getString(R.string.jsq);
                string3 = getString(R.string.f47010bp3);
                i16 = R.raw.icons_wecoin_entrance;
                i27 = R.color.f35342m;
                int i282 = i27;
                i19 = i16;
                i26 = i282;
                int i29222 = i19;
                i18 = i26;
                i17 = i29222;
                break;
            case 8:
                if (((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).da()) {
                    string2 = getString(R.string.jsl);
                    string3 = getString(R.string.boz);
                } else {
                    string2 = getString(R.string.jsk);
                    string3 = getString(R.string.boy);
                }
                i19 = R.raw.icons_outlined_live_nearby;
                int i292222 = i19;
                i18 = i26;
                i17 = i292222;
                break;
            case 9:
                this.f162991e.setImageDrawable(is4.a.i(getContext(), R.raw.icons_outlined_float_window_on));
                this.f162991e.setIconColor(is4.a.d(getContext(), R.color.f36263yz));
                this.f162993g.setText(R.string.jsg);
                this.f162994h.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.bov));
                this.f162994h.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.bov));
                string = "";
                i17 = -1;
                i18 = -1;
                String str2 = string;
                string3 = string4;
                string2 = str2;
                break;
            case 10:
                string2 = getString(R.string.jse);
                string3 = getString(R.string.jrm);
                i16 = R.raw.icons_outlined_emoji;
                int i2822 = i27;
                i19 = i16;
                i26 = i2822;
                int i2922222 = i19;
                i18 = i26;
                i17 = i2922222;
                break;
            case 11:
                string2 = getString(R.string.jrt);
                string3 = getString(R.string.jru);
                i16 = R.raw.icons_outlined_add_friends;
                int i28222 = i27;
                i19 = i16;
                i26 = i28222;
                int i29222222 = i19;
                i18 = i26;
                i17 = i29222222;
                break;
            case 12:
                string2 = getString(R.string.jsz);
                string3 = getString(R.string.f49094jt0);
                i17 = R.raw.icons_outlined_colorful_moment;
                i18 = -1;
                break;
            case 13:
                string2 = getString(R.string.jsf);
                string3 = getString(R.string.f49092js2);
                i16 = R.raw.icons_outlined_finder_icon;
                int i282222 = i27;
                i19 = i16;
                i26 = i282222;
                int i292222222 = i19;
                i18 = i26;
                i17 = i292222222;
                break;
            case 14:
                string2 = getString(R.string.m5_);
                string3 = getString(R.string.f99);
                i16 = R.raw.music_regular;
                i27 = R.color.af8;
                int i2822222 = i27;
                i19 = i16;
                i26 = i2822222;
                int i2922222222 = i19;
                i18 = i26;
                i17 = i2922222222;
                break;
            default:
                string = "";
                i17 = -1;
                i18 = -1;
                String str22 = string;
                string3 = string4;
                string2 = str22;
                break;
        }
        if (i17 > 0 && this.f162991e.getVisibility() == 0) {
            this.f162991e.setImageDrawable(is4.a.i(getContext(), i17));
            if (i18 != -1) {
                this.f162991e.setIconColor(is4.a.d(getContext(), i18));
            } else {
                this.f162991e.setEnableColorFilter(false);
            }
        }
        if (!x8.K0(string2)) {
            this.f162993g.setText(string2);
            this.f162993g.setContentDescription(string2);
        }
        if (!x8.K0(string3)) {
            this.f162994h.setText(string3);
            this.f162994h.setContentDescription(string3);
        }
        setBackBtn(new o5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
