package a15;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.screenshot.RepairerConfigScreenShotShareService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.v9;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Pattern;
import qo4.w1;
import vr.c2;

@cv4.b
/* loaded from: classes6.dex */
public final class a1 extends bv4.w implements i7, c2, v9 {

    /* renamed from: r, reason: collision with root package name */
    public static final String f577r = "MicroMsg.ScreenShotShareService[" + com.tencent.mm.app.z.f51272c + ']';

    /* renamed from: s, reason: collision with root package name */
    public static final boolean f578s;

    /* renamed from: d, reason: collision with root package name */
    public long f579d;

    /* renamed from: e, reason: collision with root package name */
    public p35.h f580e;

    /* renamed from: f, reason: collision with root package name */
    public View f581f;

    /* renamed from: g, reason: collision with root package name */
    public View f582g;

    /* renamed from: h, reason: collision with root package name */
    public View f583h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f584i;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f585m;

    /* renamed from: n, reason: collision with root package name */
    public String f586n;

    /* renamed from: o, reason: collision with root package name */
    public p35.j f587o;

    /* renamed from: p, reason: collision with root package name */
    public final w1 f588p;

    /* renamed from: q, reason: collision with root package name */
    public final e0 f589q;

    static {
        f578s = qy1.d.g().c(new RepairerConfigScreenShotShareService()) == 1;
    }

    public a1() {
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) bv4.n0.c(w1.class))).getClass();
        this.f588p = new com.tencent.mm.pluginsdk.forward.m();
        this.f589q = new e0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Activity aa() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a15.a1.aa():android.app.Activity");
    }

    public final void da(Context context, WindowManager windowManager) {
        m2.j(f577r, "hideShareTongue", null);
        View view = this.f581f;
        if (view != null) {
            view.removeCallbacks(this.f585m);
        }
        this.f585m = null;
        this.f584i = false;
        fa(this.f582g, windowManager);
        fa(this.f581f, windowManager);
        fa(this.f583h, windowManager);
        this.f582g = null;
        this.f581f = null;
        this.f583h = null;
    }

    public final void fa(View view, WindowManager windowManager) {
        Boolean boolValueOf = view != null ? Boolean.valueOf(view.isAttachedToWindow()) : null;
        t0 t0Var = new t0(windowManager, view);
        Pattern pattern = ah0.v.f3296a;
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            return;
        }
        t0Var.invoke();
    }

    public final void ga(Activity activity, WindowManager windowManager, View.OnClickListener onClickListener) {
        View view = this.f581f;
        String str = f577r;
        if (view != null) {
            m2.j(str, "showShareTongue, shareTongue already showing, reset onClick & countDown", null);
            view.setOnClickListener(onClickListener);
            view.removeCallbacks(this.f585m);
            y0 y0Var = new y0(this, activity, windowManager);
            this.f585m = y0Var;
            view.postDelayed(y0Var, 5000L);
            return;
        }
        m2.j(str, "showShareTongue", null);
        View viewInflate = ad.b(activity).inflate(R.layout.f45441eb3, (ViewGroup) null);
        viewInflate.setOnClickListener(onClickListener);
        this.f581f = viewInflate;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.type = 1002;
        layoutParams.token = activity.getWindow().getDecorView().getWindowToken();
        layoutParams.flags = 808;
        layoutParams.gravity = 8388693;
        layoutParams.x = is4.a.h(activity, R.dimen.f36518cz);
        layoutParams.y = is4.a.h(activity, R.dimen.f36550dv);
        View view2 = new View(activity);
        view2.setBackgroundDrawable(activity.getResources().getDrawable(R.drawable.d38));
        this.f582g = view2;
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = windowManager.getDefaultDisplay().getHeight() / 3;
        layoutParams2.format = -3;
        layoutParams2.type = 1002;
        layoutParams2.token = activity.getWindow().getDecorView().getWindowToken();
        layoutParams2.flags = 824;
        layoutParams2.gravity = 80;
        if (Build.VERSION.SDK_INT >= 30) {
            layoutParams2.setFitInsetsTypes(0);
            layoutParams2.setFitInsetsSides(0);
        } else {
            layoutParams2.flags = 824 | 512;
            layoutParams2.systemUiVisibility = 1792;
        }
        z0 z0Var = new z0(this, activity, windowManager);
        this.f585m = z0Var;
        View view3 = this.f581f;
        if (view3 != null) {
            view3.postDelayed(z0Var, 5000L);
        }
        windowManager.addView(this.f582g, layoutParams2);
        windowManager.addView(this.f581f, layoutParams);
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            p35.h hVar = this.f580e;
            if (hVar != null) {
                hVar.t();
            }
            this.f580e = null;
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        boolean zQ = a3.q();
        String str = f577r;
        if (!zQ) {
            m2.s(str, "onCreate, not in main process, skip", null);
        } else {
            m2.j(str, "onAccountInitialized", null);
            AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f589q);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j(f577r, "onAccountReleased", null);
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.f589q);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        boolean zQ = a3.q();
        String str = f577r;
        if (zQ) {
            m2.s(str, "onCreate, in main process, skip", null);
        } else {
            m2.j(str, "onCreate", null);
            AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f589q);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Activity activityAa = aa();
        String str2 = f577r;
        if (activityAa == null) {
            m2.e(str2, "onScreenShot, getTopActivity failed", null);
            return;
        }
        if (activityAa.isInMultiWindowMode()) {
            m2.s(str2, "onScreenShot, activity is in multi window mode, skip", null);
            return;
        }
        Object systemService = activityAa.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null) {
            m2.e(str2, "onScreenShot, getWindowManager failed", null);
            return;
        }
        if (str != null) {
            z7 z7VarA = z7.a(str);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (z16) {
                    this.f579d = jCurrentTimeMillis;
                } else if (!this.f584i) {
                    View view = this.f581f;
                    if (!(view != null && view.isAttachedToWindow()) && jCurrentTimeMillis - this.f579d <= 5000) {
                        m2.j(str2, "onScreenShot, user cancelled, skip", null);
                        return;
                    }
                }
                p35.h hVar = this.f580e;
                if (hVar != null) {
                    if (hVar.i()) {
                        m2.j(str2, "onScreenShot, screenShotShare showing, skip", null);
                        return;
                    }
                    p35.h hVar2 = this.f580e;
                    if (hVar2 != null) {
                        hVar2.t();
                    }
                    this.f580e = null;
                }
                this.f586n = str;
                activityAa.getWindow().setCallback(new s0(activityAa.getWindow().getCallback(), this, activityAa, windowManager));
                m2.j(str2, "onScreenShot, isLoading: " + this.f584i + ", isPending: " + z16, null);
                if (!this.f584i) {
                    if (z16) {
                        ga(activityAa, windowManager, new r0(this, activityAa, windowManager));
                        return;
                    } else {
                        ga(activityAa, windowManager, new q0(this, activityAa, windowManager));
                        return;
                    }
                }
                if (z16) {
                    m2.s(str2, "onScreenShot, old screenshot is loading, ignore new screenshot", null);
                    return;
                }
                m2.j(str2, "onScreenShot, screenshot end pending, show", null);
                da(activityAa, windowManager);
                this.f584i = false;
                c2.vh(this, null, 1, null);
                return;
            }
        }
        m2.e(str2, "onScreenShot, file not exists", null);
    }
}
