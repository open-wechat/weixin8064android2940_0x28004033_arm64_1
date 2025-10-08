package com.tencent.qqmusic.mediaplayer.perf;

import android.net.Uri;

/* loaded from: classes11.dex */
public interface PlayerInfoCollector {
    void putBoolean(String str, boolean z16);

    void putInt(String str, int i16);

    void putLong(String str, long j16);

    void putString(String str, String str2);

    void putUri(String str, Uri uri);
}
