package tk4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class f implements a, c, b {

    /* renamed from: d */
    public Context f365238d;

    /* renamed from: e */
    public final String f365239e;

    /* renamed from: f */
    public final Set f365240f;

    /* renamed from: g */
    public sk4.e f365241g;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f365238d = context;
        this.f365239e = "MicroMsg.WebViewUIProxyImpl";
        this.f365240f = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @Override // tk4.a
    public void C0(View view, int i16) {
        sk4.e eVarB = b(this.f365238d);
        Context context = eVarB.f357059a;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                m2.e("MicroMsg.WebViewFullscreenImpl", "enterFullscreen activity(%s) destroyed", activity);
                return;
            }
            View view2 = eVarB.f357060b;
            eVarB.f357060b = view;
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            if (view2 == null) {
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                    eVarB.f357063e = viewGroup2;
                    eVarB.f357061c = viewGroup2.indexOfChild(view);
                    eVarB.f357062d = view.getLayoutParams();
                    eVarB.f357063e.removeView(view);
                    eVarB.f357065g = eVarB.f357060b.getDrawingCacheBackgroundColor();
                    eVarB.f357060b.setBackgroundColor(-16777216);
                } else {
                    eVarB.f357061c = 0;
                    eVarB.f357063e = null;
                    eVarB.f357062d = null;
                }
                viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.bringChildToFront(view);
                view.setX(0.0f);
                view.setY(0.0f);
            }
            if (view2 == null) {
                eVarB.f357064f = viewGroup.getSystemUiVisibility();
                eVarB.f357066h = activity.getRequestedOrientation();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                eVarB.f357067i = layoutParams;
                layoutParams.copyFrom(activity.getWindow().getAttributes());
            }
            viewGroup.setSystemUiVisibility(5894);
            activity.getWindow().addFlags(1024);
            if (i16 == -90) {
                activity.setRequestedOrientation(8);
            } else if (i16 == 0) {
                activity.setRequestedOrientation(1);
            } else if (i16 != 90) {
                activity.setRequestedOrientation(9);
            } else {
                activity.setRequestedOrientation(0);
            }
            ji1.h0.a(true, true, true);
            Iterator it = eVarB.f357068j.iterator();
            while (it.hasNext()) {
                ((sk4.f) it.next()).a();
            }
        }
    }

    @Override // tk4.c
    public synchronized void E1(ze.e callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f365240f.remove(callback);
    }

    @Override // tk4.b
    public void U3(sk4.f fVar) {
        b(this.f365238d).f357068j.remove(fVar);
    }

    @Override // tk4.a
    public boolean V() {
        return b(this.f365238d).a(false);
    }

    @Override // tk4.b
    public void V2(sk4.f fVar) {
        Set set = b(this.f365238d).f357068j;
        if (set.contains(fVar)) {
            return;
        }
        set.add(fVar);
    }

    public final boolean a(boolean z16) {
        sk4.e eVar = this.f365241g;
        if (eVar != null) {
            if (eVar.f357060b != null) {
                try {
                    return b(this.f365238d).a(z16);
                } catch (Exception e16) {
                    m2.e(this.f365239e, "exitFullScreen ex=" + e16.getMessage(), null);
                }
            }
        }
        return false;
    }

    public final sk4.e b(Context context) {
        if (this.f365241g == null) {
            this.f365241g = new sk4.e(context);
        }
        sk4.e eVar = this.f365241g;
        kotlin.jvm.internal.o.d(eVar);
        return eVar;
    }

    public final boolean c() {
        sk4.e eVar = this.f365241g;
        return (eVar == null || eVar.f357060b == null) ? false : true;
    }

    public final void d(Context ct5) {
        kotlin.jvm.internal.o.g(ct5, "ct");
        this.f365238d = ct5;
        sk4.e eVar = this.f365241g;
        if (eVar != null) {
            eVar.f357059a = ct5;
            eVar.f357063e = null;
            eVar.f357060b = null;
        }
    }

    @Override // tk4.c
    public synchronized void r0(ze.e callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!this.f365240f.contains(callback)) {
            this.f365240f.add(callback);
        }
    }
}
