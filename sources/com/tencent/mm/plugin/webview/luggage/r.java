package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.net.NetError;

/* loaded from: classes6.dex */
public class r extends RelativeLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f172571n = 0;

    /* renamed from: d */
    public WebView f172572d;

    /* renamed from: e */
    public y1 f172573e;

    /* renamed from: f */
    public boolean f172574f;

    /* renamed from: g */
    public final GestureDetector f172575g;

    /* renamed from: h */
    public boolean f172576h;

    /* renamed from: i */
    public final Runnable f172577i;

    /* renamed from: m */
    public int f172578m;

    public r(Context context) {
        super(context);
        this.f172574f = true;
        this.f172577i = new o(this);
        this.f172575g = new GestureDetector(getContext(), new q(this), null);
    }

    public final void a() {
        int webScrollY = this.f172572d.getWebScrollY();
        if (webScrollY < 300) {
            this.f172573e.g();
        } else if (webScrollY > 450) {
            this.f172573e.setAlpha(1.0f);
        } else {
            this.f172573e.setAlpha((webScrollY + NetError.ERR_INVALID_URL) / 150.0f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImmersivePageView", "setActionBarAlpha, scrollY : %d", Integer.valueOf(webScrollY));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f172576h = false;
        if (this.f172574f) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        GestureDetector gestureDetector = this.f172575g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/ImmersivePageView", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/webview/luggage/ImmersivePageView", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        int action = motionEvent.getAction();
        if (action == 2 || action == 1) {
            a();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setActionBar(y1 y1Var) {
        this.f172573e = y1Var;
    }

    public void setDisable(boolean z16) {
        this.f172574f = z16;
    }

    public void setWebView(WebView webView) {
        this.f172572d = webView;
    }
}
