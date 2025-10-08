package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.view.View;
import c81.r1;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class u implements rd1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f78964a;

    public u(v vVar) {
        this.f78964a = vVar;
    }

    @Override // rd1.a
    public void a(View view) {
        r1 r1VarF2 = this.f78964a.f78965d.f2();
        if (r1VarF2 != null) {
            MMWebView mMWebView = r1VarF2.f20771s;
            mMWebView.getView().scrollTo(mMWebView.getScrollX(), 0);
        }
    }
}
