package com.tencent.xweb.sys;

import android.webkit.WebResourceError;
import com.tencent.xweb.w0;

/* loaded from: classes6.dex */
public class d extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebResourceError f204541a;

    public d(WebResourceError webResourceError) {
        this.f204541a = webResourceError;
    }

    @Override // com.tencent.xweb.w0
    public CharSequence a() {
        return this.f204541a.getDescription();
    }

    @Override // com.tencent.xweb.w0
    public int b() {
        return this.f204541a.getErrorCode();
    }
}
