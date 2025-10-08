package com.tencent.mm.plugin.music.player.base;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.ILog;

/* loaded from: classes3.dex */
public class a implements ILog {
    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void d(String str, String str2) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void e(String str, Throwable th6) {
        m2.n(str, th6, " throwable", new Object[0]);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void i(String str, String str2, Throwable th6) {
        m2.n(str, th6, str2, new Object[0]);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void w(String str, String str2) {
        m2.s(str, str2, null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void e(String str, String str2, Throwable th6) {
        m2.n(str, th6, str2, new Object[0]);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void i(String str, String str2) {
        m2.j(str, str2, null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void e(String str, String str2, Object... objArr) {
        m2.e(str, String.format(str2, objArr), null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.ILog
    public void e(String str, String str2) {
        m2.e(str, str2, null);
    }
}
