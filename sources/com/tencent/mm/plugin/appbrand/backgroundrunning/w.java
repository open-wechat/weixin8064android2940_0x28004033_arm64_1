package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;

/* loaded from: classes8.dex */
public enum w {
    /* JADX INFO: Fake field, exist only in values array */
    LOCATION(2, R.string.f46046k4),
    /* JADX INFO: Fake field, exist only in values array */
    APPBRAND_VOIP(4, R.string.f46049k7),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO_OF_VIDEO_BACKGROUND_PLAY(8, R.string.f46043k1),
    /* JADX INFO: Fake field, exist only in values array */
    APPBRAND_VOIP_1v1(16, R.string.f46049k7),
    /* JADX INFO: Fake field, exist only in values array */
    BLUETOOTH(32, R.string.f46044k2),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_BACKGROUND_PLAY(64, -1),
    /* JADX INFO: Fake field, exist only in values array */
    ALL(65535, -1);


    /* renamed from: d, reason: collision with root package name */
    public final int f72580d;

    /* renamed from: e, reason: collision with root package name */
    public final int f72581e;

    w(int i16, int i17) {
        this.f72580d = i16;
        this.f72581e = i17;
    }

    public static String a(List list) {
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() != 1) {
            return String.format("%s %s", String.format(a3.f181960a.getString(R.string.f46047k5), Integer.valueOf(list.size())), a3.f181960a.getString(R.string.f46045k3));
        }
        return String.format("%s %s", String.format(a3.f181960a.getString(R.string.f46048k6), ((AppBrandBackgroundRunningApp) list.get(0)).f72508h), a3.f181960a.getString(R.string.f46045k3));
    }

    public static boolean b(int i16, int i17) {
        return (i16 & i17) > 0;
    }
}
