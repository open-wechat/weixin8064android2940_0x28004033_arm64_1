package com.tencent.mm.plugin.finder.view;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.webview.RelativeInterceptScrollLayout;
import com.tencent.mm.ui.widget.MMProcessBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class k implements com.tencent.mm.plugin.finder.webview.o0 {

    /* renamed from: a */
    public final /* synthetic */ m f124462a;

    public k(m mVar) {
        this.f124462a = mVar;
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onError", null);
        m mVar = this.f124462a;
        mVar.f124597f = true;
        h hVar = mVar.f124599h;
        hVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "showRetry", null);
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = hVar.f124276b;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.setVisibility(4);
        View view = hVar.f124279e;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showRetry", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showRetry", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMProcessBar mMProcessBar = hVar.f124278d;
        if (mMProcessBar != null) {
            mMProcessBar.e();
        }
        MMProcessBar mMProcessBar2 = hVar.f124278d;
        if (mMProcessBar2 == null) {
            return;
        }
        mMProcessBar2.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void b(boolean z16, boolean z17, boolean z18) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onCreateBoxWebViewEnd", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onInitWebViewStart", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onInitWebViewEnd", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void e() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onCreateBoxWebViewStart", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void f(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onExecuteActionCode : actionCode:" + i16, null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void g() {
        m mVar = this.f124462a;
        if (mVar.f124595d || mVar.f124597f) {
            return;
        }
        mVar.f124595d = true;
        mVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogWrapper", "onWebViewReady showAfterWebViewReady: %b, pendingShow: %b", Boolean.FALSE, Boolean.valueOf(mVar.f124596e));
        mVar.getClass();
        h hVar = mVar.f124599h;
        hVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AnnounceWebViewDialogHelper", "showWebView", null);
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = hVar.f124276b;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.setVisibility(0);
        View view = hVar.f124279e;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showWebView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/AnnounceWebViewDialogHelper", "showWebView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMProcessBar mMProcessBar = hVar.f124278d;
        if (mMProcessBar != null) {
            mMProcessBar.e();
        }
        MMProcessBar mMProcessBar2 = hVar.f124278d;
        if (mMProcessBar2 == null) {
            return;
        }
        mMProcessBar2.setVisibility(8);
    }
}
