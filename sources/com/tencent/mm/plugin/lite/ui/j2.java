package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class j2 extends f03.d {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f135770a;

    public j2(WxaLiteAppTransparentLiteUI wxaLiteAppTransparentLiteUI, WeakReference weakReference) {
        this.f135770a = weakReference;
    }

    @Override // f03.d
    public Context a() {
        return (Context) this.f135770a.get();
    }
}
