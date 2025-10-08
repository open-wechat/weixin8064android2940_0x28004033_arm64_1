package com.tencent.mm.plugin.fav.ui;

import android.os.SystemClock;
import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class d4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ FavPostVoiceUI f94995d;

    public d4(FavPostVoiceUI favPostVoiceUI) {
        this.f94995d = favPostVoiceUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        FavPostVoiceUI favPostVoiceUI = this.f94995d;
        if (favPostVoiceUI.f94834n == -1) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            favPostVoiceUI.f94834n = SystemClock.elapsedRealtime();
        }
        long j16 = favPostVoiceUI.f94834n;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime >= 3590000 && jElapsedRealtime <= 3600000) {
            Toast toast = favPostVoiceUI.f94835o;
            if (toast == null) {
                favPostVoiceUI.f94835o = co.a.makeText(favPostVoiceUI, favPostVoiceUI.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))), 0);
            } else {
                toast.setText(favPostVoiceUI.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))));
            }
            favPostVoiceUI.f94835o.show();
        }
        if (jElapsedRealtime < 3600000) {
            return true;
        }
        favPostVoiceUI.f94833m = true;
        favPostVoiceUI.G6();
        return false;
    }
}
