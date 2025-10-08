package com.tencent.mm.sdk.platformtools;

import android.database.ContentObserver;
import android.net.Uri;

/* loaded from: classes6.dex */
public final class k7 extends ContentObserver {
    @Override // android.database.ContentObserver
    public void onChange(boolean z16, Uri uri) {
        super.onChange(z16, uri);
        m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, uri: " + uri, null);
        if (uri == null) {
            m2.s("MicroMsg.ScreenShotUtil", "contentObserver onChange, uri is null, skip", null);
            return;
        }
        wk5.t tVar = o7.f182408a;
        String string = uri.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        tVar.getClass();
        if (!tVar.f393312d.matcher(string).find()) {
            m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, return: uri not matched", null);
            return;
        }
        m2.j("MicroMsg.ScreenShotUtil", "contentObserver onChange, removePreviousTask: " + ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.ScreenShotUtil"), null);
        ((rd5.t0) rd5.t0.f344539d).k(new j7(uri), 300L, "MicroMsg.ScreenShotUtil");
    }
}
