package com.tencent.mm.plugin.setting.ui.setting;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class vk implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsSelectBgUI f152137d;

    public vk(SettingsSelectBgUI settingsSelectBgUI) {
        this.f152137d = settingsSelectBgUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        SettingsSelectBgUI settingsSelectBgUI = this.f152137d;
        if (settingsSelectBgUI.findViewById(R.id.mq9).getWidth() <= 0) {
            return true;
        }
        int i16 = SettingsSelectBgUI.f151245p;
        settingsSelectBgUI.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) settingsSelectBgUI.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i17 = displayMetrics.widthPixels;
        int i18 = displayMetrics.heightPixels;
        if (i17 >= i18) {
            i17 = i18;
        }
        settingsSelectBgUI.f151247f = new zk(settingsSelectBgUI, settingsSelectBgUI, (i17 - 60) / 3);
        settingsSelectBgUI.f151248g = (GridView) settingsSelectBgUI.findViewById(R.id.mq9);
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.r0.fa().add(settingsSelectBgUI.f151247f);
        settingsSelectBgUI.f151248g.setAdapter((ListAdapter) settingsSelectBgUI.f151247f);
        settingsSelectBgUI.f151248g.setOnItemClickListener(new yk(settingsSelectBgUI));
        return false;
    }
}
