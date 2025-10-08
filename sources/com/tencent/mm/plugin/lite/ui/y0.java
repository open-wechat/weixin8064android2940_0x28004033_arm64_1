package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class y0 extends f03.d {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f135840a;

    public y0(WxaLiteAppIsolateTaskUI wxaLiteAppIsolateTaskUI, WeakReference weakReference) {
        this.f135840a = weakReference;
    }

    @Override // f03.d
    public Context a() {
        return (Context) this.f135840a.get();
    }
}
