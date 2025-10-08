package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class p1 extends f03.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f135806a;

    public p1(WxaLiteAppLiteUI wxaLiteAppLiteUI, WeakReference weakReference) {
        this.f135806a = weakReference;
    }

    @Override // f03.d
    public Context a() {
        return (Context) this.f135806a.get();
    }
}
