package sk4;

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
import ji1.h0;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public Context f357059a;

    /* renamed from: b, reason: collision with root package name */
    public View f357060b;

    /* renamed from: c, reason: collision with root package name */
    public int f357061c;

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup.LayoutParams f357062d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f357063e;

    /* renamed from: f, reason: collision with root package name */
    public int f357064f;

    /* renamed from: g, reason: collision with root package name */
    public int f357065g;

    /* renamed from: h, reason: collision with root package name */
    public int f357066h;

    /* renamed from: i, reason: collision with root package name */
    public WindowManager.LayoutParams f357067i;

    /* renamed from: j, reason: collision with root package name */
    public final Set f357068j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k, reason: collision with root package name */
    public boolean f357069k = false;

    public e(Context context) {
        this.f357059a = context;
    }

    public boolean a(boolean z16) {
        if (this.f357060b == null) {
            return false;
        }
        Context context = this.f357059a;
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        if (!z16 && (activity == null || activity.isFinishing() || activity.isDestroyed())) {
            m2.e("MicroMsg.WebViewFullscreenImpl", "exitFullscreen activity(%s) destroyed", activity);
            return false;
        }
        ((ViewGroup) activity.getWindow().getDecorView()).setSystemUiVisibility(this.f357064f);
        activity.getWindow().clearFlags(1024);
        if (this.f357067i != null) {
            activity.getWindow().setAttributes(this.f357067i);
        }
        activity.setRequestedOrientation(this.f357066h);
        if (this.f357063e != null) {
            if (this.f357060b.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.f357060b.getParent()).removeView(this.f357060b);
            }
            this.f357063e.addView(this.f357060b, this.f357061c, this.f357062d);
            this.f357060b.setBackgroundColor(this.f357065g);
        }
        this.f357060b = null;
        h0.b();
        Iterator it = this.f357068j.iterator();
        while (it.hasNext()) {
            ((f) it.next()).b();
        }
        return true;
    }
}
