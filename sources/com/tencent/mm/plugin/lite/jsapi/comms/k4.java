package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;

/* loaded from: classes6.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f135100d;

    public k4(l4 l4Var) {
        this.f135100d = l4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f135100d.f134947f.a("saveToPhotosAlbum fail:system permission denied");
    }
}
