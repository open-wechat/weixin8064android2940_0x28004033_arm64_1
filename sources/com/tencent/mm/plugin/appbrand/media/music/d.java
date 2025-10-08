package com.tencent.mm.plugin.appbrand.media.music;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import r11.u;

/* loaded from: classes8.dex */
public class d {

    /* renamed from: c */
    public static final d f80821c = new d();

    /* renamed from: a */
    public final HashMap f80822a = new HashMap();

    /* renamed from: b */
    public volatile String f80823b = "";

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        AppBrandMusicClientService$IPCQueryPlaying appBrandMusicClientService$IPCQueryPlaying = new AppBrandMusicClientService$IPCQueryPlaying();
        appBrandMusicClientService$IPCQueryPlaying.f80818f = str;
        if (appBrandMusicClientService$IPCQueryPlaying.e()) {
            return appBrandMusicClientService$IPCQueryPlaying.f80819g;
        }
        return false;
    }

    public void b(int i16) {
        m2.j("MicroMsg.AppBrandMusicClientService", "notifyAction, currentPlayAppId:%s, action:%d", this.f80823b, Integer.valueOf(i16));
        for (Map.Entry entry : this.f80822a.entrySet()) {
            if (entry != null) {
                String str = (String) entry.getKey();
                b bVar = (b) entry.getValue();
                if (!TextUtils.isEmpty(this.f80823b) && this.f80823b.equalsIgnoreCase(str)) {
                    m2.j("MicroMsg.AppBrandMusicClientService", "current play music appId is %s", this.f80823b);
                    if (bVar != null) {
                        if (i16 == 10) {
                            ((r11.c) bVar).f341389a.f341413a.t(u.ON_BACKGROUND_AUDIO_PREEMPTED, null);
                        } else if (i16 == 2) {
                            ((r11.c) bVar).f341389a.f341413a.t(u.ON_BACKGROUND_AUDIO_STOPPED, null);
                        } else if (i16 != 7 && i16 == 1) {
                            ((r11.c) bVar).f341389a.f341413a.t(u.ON_BACKGROUND_AUDIO_RESUMED, null);
                        }
                    }
                }
            }
        }
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.equalsIgnoreCase(this.f80823b)) {
            m2.e("MicroMsg.AppBrandMusicClientService", "appId is diff, can't stop music", null);
            return false;
        }
        AppBrandMusicClientService$StopBackgroundMusicTask appBrandMusicClientService$StopBackgroundMusicTask = new AppBrandMusicClientService$StopBackgroundMusicTask();
        appBrandMusicClientService$StopBackgroundMusicTask.f80820f = str;
        appBrandMusicClientService$StopBackgroundMusicTask.d();
        return true;
    }
}
