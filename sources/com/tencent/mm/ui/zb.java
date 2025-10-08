package com.tencent.mm.ui;

import android.app.Activity;
import android.content.SharedPreferences;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes7.dex */
public class zb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f199315d;

    public zb(Activity activity) {
        this.f199315d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = false;
        if (com.tencent.mm.sdk.platformtools.x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SilentDownloadApkAtWiFi"), 0) != 0) {
            return;
        }
        boolean z17 = (((Integer) nt0.n8.b().q().l(7, 0)).intValue() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
        Activity activity = this.f199315d;
        boolean z18 = com.tencent.mm.sdk.platformtools.w4.y(activity) && z17;
        if ((com.tencent.mm.sdk.platformtools.a0.f181946a & 1) != 0) {
            z18 = false;
        }
        if (z18) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("update_config_prefs", 4);
            long j16 = sharedPreferences.getLong("update_downloading_in_silence", 0L);
            boolean z19 = sharedPreferences.getBoolean("update_download_start_one_immediate", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UpdateUtil", "hasUnfinishDownloadingInSilence unfinish %s", Long.valueOf(j16));
            if (z19 || (j16 != 0 && System.currentTimeMillis() - j16 > 3600000)) {
                z16 = true;
            }
            if (z16) {
                activity.runOnUiThread(new yb(this));
            }
        }
    }
}
