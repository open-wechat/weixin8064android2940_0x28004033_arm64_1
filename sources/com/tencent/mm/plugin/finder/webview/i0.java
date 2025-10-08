package com.tencent.mm.plugin.finder.webview;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class i0 implements o0 {

    /* renamed from: a */
    public final /* synthetic */ l0 f128674a;

    public i0(l0 l0Var) {
        this.f128674a = l0Var;
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void a() {
        m2.j("Finder.AdCenterDialog", "onError", null);
        l0 l0Var = this.f128674a;
        l0Var.f128690i = true;
        ep2.a0 a0Var = l0Var.f128692k;
        a0Var.getClass();
        m2.j("Finder.DialogScrollViewHelper", "showRetry", null);
        RelativeInterceptScrollLayout relativeInterceptScrollLayout = a0Var.f222939c;
        if (relativeInterceptScrollLayout == null) {
            kotlin.jvm.internal.o.o("mWebViewContainer");
            throw null;
        }
        relativeInterceptScrollLayout.setVisibility(4);
        View view = a0Var.f222942f;
        if (view == null) {
            kotlin.jvm.internal.o.o("mRetryContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showRetry", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showRetry", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMProcessBar mMProcessBar = a0Var.f222941e;
        if (mMProcessBar != null) {
            mMProcessBar.e();
        }
        MMProcessBar mMProcessBar2 = a0Var.f222941e;
        if (mMProcessBar2 != null) {
            mMProcessBar2.setVisibility(8);
        }
        a0Var.f222948l.setForceHandleEvent(true);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void b(boolean z16, boolean z17, boolean z18) {
        m2.j("Finder.AdCenterDialog", "onCreateBoxWebViewEnd", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void c() {
        m2.j("Finder.AdCenterDialog", "onInitWebViewStart", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void d() {
        m2.j("Finder.AdCenterDialog", "onInitWebViewEnd", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void e() {
        m2.j("Finder.AdCenterDialog", "onCreateBoxWebViewStart", null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void f(int i16, Bundle bundle) {
        m2.j("Finder.AdCenterDialog", "onExecuteActionCode : actionCode:" + i16, null);
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void g() {
        l0 l0Var = this.f128674a;
        if (l0Var.f128686e || l0Var.f128690i) {
            return;
        }
        boolean z16 = true;
        l0Var.f128686e = true;
        m2.j("Finder.AdCenterDialog", "onWebViewReady showAfterWebViewReady: %b, pendingShow: %b", Boolean.valueOf(l0Var.f128688g), Boolean.valueOf(l0Var.f128687f));
        if (!l0Var.f128688g) {
            ep2.a0 a0Var = l0Var.f128692k;
            a0Var.getClass();
            m2.j("Finder.DialogScrollViewHelper", "showWebView", null);
            RelativeInterceptScrollLayout relativeInterceptScrollLayout = a0Var.f222939c;
            if (relativeInterceptScrollLayout == null) {
                kotlin.jvm.internal.o.o("mWebViewContainer");
                throw null;
            }
            relativeInterceptScrollLayout.setVisibility(0);
            View view = a0Var.f222942f;
            if (view == null) {
                kotlin.jvm.internal.o.o("mRetryContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showWebView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper", "showWebView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MMProcessBar mMProcessBar = a0Var.f222941e;
            if (mMProcessBar != null) {
                mMProcessBar.e();
            }
            MMProcessBar mMProcessBar2 = a0Var.f222941e;
            if (mMProcessBar2 != null) {
                mMProcessBar2.setVisibility(8);
            }
            a0Var.f222948l.setForceHandleEvent(false);
        } else if (l0Var.f128687f) {
            l0Var.f128687f = false;
            l0Var.c();
        }
        String str = l0Var.f128684c.f222996d;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        Context context = l0Var.f128682a;
        ep2.p pVar = l0Var.f128684c;
        tw4.e1.x(context, pVar.f222996d, pVar.f222997e, a3.f181960a.getResources().getString(R.string.cix), h0.f128672d);
    }
}
