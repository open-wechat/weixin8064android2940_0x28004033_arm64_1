package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class dc implements zp3.b {

    /* renamed from: a */
    public final /* synthetic */ MMNeat7extView f151487a;

    /* renamed from: b */
    public final /* synthetic */ MMNeat7extView f151488b;

    /* renamed from: c */
    public final /* synthetic */ MMNeat7extView f151489c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f151490d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f151491e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f151492f;

    /* renamed from: g */
    public final /* synthetic */ SettingsFontUI f151493g;

    public dc(SettingsFontUI settingsFontUI, MMNeat7extView mMNeat7extView, MMNeat7extView mMNeat7extView2, MMNeat7extView mMNeat7extView3, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        this.f151493g = settingsFontUI;
        this.f151487a = mMNeat7extView;
        this.f151488b = mMNeat7extView2;
        this.f151489c = mMNeat7extView3;
        this.f151490d = imageView;
        this.f151491e = imageView2;
        this.f151492f = imageView3;
    }

    public void a(int i16) {
        float fY;
        float fG;
        lp3.o oVar;
        float fW;
        float fG2;
        float f16;
        SettingsFontUI settingsFontUI = this.f151493g;
        settingsFontUI.f150994n = i16;
        AppCompatActivity context = settingsFontUI.getContext();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FontSizeService", "onChangeFontSize get null", null);
            oVar = new lp3.o();
        } else {
            if (i16 != 0) {
                switch (i16) {
                    case 2:
                        fW = is4.a.w(context);
                        fG = js4.e.g() / 360.0f;
                        fY = fW;
                        break;
                    case 3:
                        fW = is4.a.z(context);
                        fG = (js4.e.g() / 360.0f) * 1.12f;
                        fY = fW;
                        break;
                    case 4:
                        fY = is4.a.s(context);
                        fG2 = js4.e.g() / 340.0f;
                        f16 = 1.125f;
                        fG = fG2 * f16;
                        break;
                    case 5:
                        fY = is4.a.t(context);
                        fG2 = js4.e.g() / 340.0f;
                        f16 = 1.4f;
                        fG = fG2 * f16;
                        break;
                    case 6:
                        fY = is4.a.u(context);
                        fG2 = js4.e.g() / 340.0f;
                        f16 = 1.55f;
                        fG = fG2 * f16;
                        break;
                    case 7:
                        fY = is4.a.v(context);
                        fG2 = js4.e.g() / 340.0f;
                        f16 = 1.65f;
                        fG = fG2 * f16;
                        break;
                    default:
                        is4.a.x(context);
                        fG = js4.e.g() / 400.0f;
                        fY = 1.0f;
                        break;
                }
            } else {
                fY = is4.a.y(context);
                fG = js4.e.g() / 440.0f;
            }
            if (!is4.a.l(context)) {
                fG = fY;
            }
            lp3.o oVar2 = new lp3.o();
            oVar2.f299134a = fY;
            oVar2.f299135b = fG;
            oVar = oVar2;
        }
        settingsFontUI.f150992i = oVar.f299134a;
        settingsFontUI.f150993m = oVar.f299135b;
        this.f151487a.l(0, com.tencent.mm.ui.lk.e(settingsFontUI.getContext(), R.dimen.ia) * settingsFontUI.f150993m);
        this.f151488b.l(0, com.tencent.mm.ui.lk.e(settingsFontUI.getContext(), R.dimen.ia) * settingsFontUI.f150993m);
        this.f151489c.l(0, com.tencent.mm.ui.lk.e(settingsFontUI.getContext(), R.dimen.ia) * settingsFontUI.f150993m);
        settingsFontUI.setMMTitleSize(is4.a.f(context, R.dimen.b) * is4.a.m(context));
        if (is4.a.l(settingsFontUI.getContext())) {
            SettingsFontUI.L6(settingsFontUI, this.f151490d, i16);
            SettingsFontUI.L6(settingsFontUI, this.f151491e, i16);
            SettingsFontUI.L6(settingsFontUI, this.f151492f, i16);
        }
    }
}
