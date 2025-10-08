package com.tencent.mm.pluginsdk.model;

import android.os.FileObserver;

/* loaded from: classes4.dex */
public class n3 extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public String f179089a;

    /* renamed from: b, reason: collision with root package name */
    public final m3 f179090b;

    public n3(String str, m3 m3Var) {
        super(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenshotObserver", "observer  " + str, null);
        this.f179090b = m3Var;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        if (str == null || i16 != 8) {
            return;
        }
        String str2 = this.f179089a;
        if (str2 == null || !str.equalsIgnoreCase(str2)) {
            this.f179089a = str;
            this.f179090b.a(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenshotObserver", "Send event to listener. ".concat(str), null);
        }
    }
}
