package com.tencent.mm.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.autogen.events.UINotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.AlbumChooserView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dl.iz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes12.dex */
public abstract class y9 {

    /* renamed from: u0 */
    public static boolean f199219u0;

    /* renamed from: v0 */
    public static PowerManager.WakeLock f199220v0;

    /* renamed from: w0 */
    public static final byte[] f199221w0 = {0};
    public com.tencent.mm.ui.tools.k7 A;
    public com.tencent.mm.ui.tools.e D;
    public ArrayList E;
    public androidx.appcompat.app.b F;
    public TextView G;
    public View H;
    public View I;

    /* renamed from: J */
    public WeImageView f199222J;
    public TextView K;
    public ProgressBar L;
    public TextView M;
    public WeImageView T;
    public TextView U;
    public Button V;
    public ViewGroup.LayoutParams W;
    public int X;
    public int Y;
    public View Z;

    /* renamed from: a */
    public View f199223a;

    /* renamed from: a0 */
    public AlbumChooserView f199224a0;
    private View actionbarView;

    /* renamed from: b */
    public View f199225b;

    /* renamed from: b0 */
    public View f199226b0;

    /* renamed from: c */
    public LayoutInflater f199227c;

    /* renamed from: c0 */
    public View f199228c0;

    /* renamed from: d */
    public View f199229d;

    /* renamed from: e */
    public View f199231e;

    /* renamed from: f */
    public TextView f199233f;

    /* renamed from: g */
    public FrameLayout f199235g;

    /* renamed from: h */
    public AudioManager f199237h;

    /* renamed from: h0 */
    public final IListener f199238h0;

    /* renamed from: i0 */
    public int f199240i0;

    /* renamed from: j0 */
    public int f199242j0;

    /* renamed from: k0 */
    public int f199244k0;

    /* renamed from: l0 */
    public wa f199246l0;

    /* renamed from: m0 */
    public MenuItem f199248m0;

    /* renamed from: n0 */
    public final Runnable f199250n0;

    /* renamed from: o0 */
    public final Runnable f199252o0;

    /* renamed from: p0 */
    public int f199254p0;

    /* renamed from: q0 */
    public long f199256q0;

    /* renamed from: r0 */
    public int f199258r0;

    /* renamed from: s */
    public AppCompatActivity f199259s;

    /* renamed from: s0 */
    public int f199260s0;

    /* renamed from: t */
    public Context f199261t;

    /* renamed from: t0 */
    public int f199262t0;

    /* renamed from: u */
    public p55.j f199263u;

    /* renamed from: z */
    public boolean f199268z;

    /* renamed from: i */
    public boolean f199239i = true;

    /* renamed from: j */
    public String f199241j = " ";

    /* renamed from: k */
    public int f199243k = 0;

    /* renamed from: l */
    public int f199245l = 0;

    /* renamed from: m */
    public y45.n f199247m = null;

    /* renamed from: n */
    public y45.n f199249n = null;

    /* renamed from: o */
    public y45.n f199251o = null;

    /* renamed from: p */
    public y45.n f199253p = null;

    /* renamed from: q */
    public boolean f199255q = false;

    /* renamed from: r */
    public boolean f199257r = false;

    /* renamed from: v */
    public boolean f199264v = true;

    /* renamed from: w */
    public boolean f199265w = false;

    /* renamed from: x */
    public final com.tencent.mm.sdk.platformtools.q3 f199266x = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: y */
    public boolean f199267y = false;
    public final wa B = new wa();
    public final LinkedList C = new LinkedList();
    public int N = 0;
    public boolean O = false;
    public int P = 0;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;

    /* renamed from: d0 */
    public boolean f199230d0 = true;

    /* renamed from: e0 */
    public int f199232e0 = 0;

    /* renamed from: f0 */
    public int f199234f0 = 0;

    /* renamed from: g0 */
    public boolean f199236g0 = false;

    public y9() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f199238h0 = new IListener<UINotifyEvent>(b0Var) { // from class: com.tencent.mm.ui.MMActivityController$1
            {
                this.__eventId = 2021095821;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                iz izVar = ((UINotifyEvent) iEvent).f52245g;
                if (izVar.f213199d != 2) {
                    return false;
                }
                String str = izVar.f213201f;
                int i16 = izVar.f213202g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz E_BR_SHOWTYPE_TXTSTRIPE callback position[%d] noticeId[%s]", Integer.valueOf(i16), str);
                if (i16 > 0) {
                    y9 y9Var = this.f185313d;
                    if (i16 != y9Var.f199232e0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz E_BR_SHOWTYPE_TXTSTRIPE callback position not match[%d, %d] ignore display", Integer.valueOf(i16), Integer.valueOf(y9Var.f199232e0));
                        return false;
                    }
                }
                this.f185313d.S(izVar.f213200e, izVar.f213196a, izVar.f213197b, izVar.f213198c, str, i16, false);
                return false;
            }
        };
        this.f199240i0 = R.layout.bk;
        this.f199242j0 = -1;
        this.f199244k0 = 0;
        this.f199250n0 = new ea(this);
        this.f199252o0 = new fa(this);
        this.f199254p0 = 0;
        this.f199256q0 = SystemClock.elapsedRealtime();
        this.f199258r0 = 0;
        this.f199260s0 = this.X;
        this.f199262t0 = -1;
    }

    public static boolean M(Activity activity) {
        Window window;
        View decorView;
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || (windowToken = decorView.getWindowToken()) == null) {
            return false;
        }
        try {
            boolean zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "hideVKB status:%s", Boolean.valueOf(zHideSoftInputFromWindow));
            return zHideSoftInputFromWindow;
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMActivityController", "hide VKB(View) exception %s", e16);
            return false;
        }
    }

    public static void M0(Activity activity) {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    public static Locale R(Context context) {
        String strN = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        if (strN.equals("language_default")) {
            com.tencent.mm.sdk.platformtools.k2.t(context, Locale.ENGLISH);
            return Locale.getDefault();
        }
        Locale localeR = com.tencent.mm.sdk.platformtools.k2.r(strN);
        com.tencent.mm.sdk.platformtools.k2.t(context, localeR);
        return localeR;
    }

    public static boolean b0(String str) {
        String strM = vn.w0.m();
        String str2 = Build.DEVICE;
        if (str == null ? false : com.tencent.mm.sdk.platformtools.x8.D0(strM.toLowerCase(), str.toLowerCase())) {
            return true;
        }
        return (str2 == null || str == null) ? false : com.tencent.mm.sdk.platformtools.x8.D0(str2.toLowerCase(), str.toLowerCase());
    }

    public static void c(y9 y9Var, int i16, int i17, int i18) {
        FrameLayout frameLayout;
        int height = y9Var.actionbarView.getHeight();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "Edge2Edge enable after post, heightOfActionBar=%d", Integer.valueOf(height));
        if (height <= 0 || (frameLayout = y9Var.f199235g) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "Edge2Edge cannot set ActionBar frosted, heightOfActionBar is 0", null);
            y9Var.n();
            return;
        }
        FrostedContentView frostedContentView = (FrostedContentView) frameLayout;
        frostedContentView.setBlurRadius(i16);
        frostedContentView.setTopBlurAreaHeight(height);
        frostedContentView.setFrostedColor(gk.a(y9Var.f199261t.getResources().getColor(i17), i18));
        frostedContentView.setFrostedEnabled(true);
        frostedContentView.postInvalidate();
    }

    public static boolean q() {
        return b0("y83a") || b0("y83") || b0("v1732a") || b0("v1732t");
    }

    public int A() {
        return -1;
    }

    public void A0(int i16) {
        if (this.F == null) {
            return;
        }
        this.M.setText(this.f199261t.getString(i16));
        if (is4.a.D(x())) {
            this.M.setTextSize(1, 14.0f);
            this.G.setTextSize(1, 18.0f);
        }
        this.M.setVisibility(0);
        R0(this.f199261t.getString(i16));
    }

    public abstract ot4.b B();

    public void B0(String str) {
        if (this.F == null) {
            return;
        }
        if (str == null) {
            this.M.setVisibility(8);
            return;
        }
        this.M.setText(str);
        if (is4.a.D(x())) {
            this.M.setTextSize(1, 14.0f);
            this.G.setTextSize(1, 18.0f);
        }
        this.M.setVisibility(0);
        R0(str);
    }

    public abstract int C();

    public void C0(CharSequence charSequence) {
        if (this.F == null) {
            return;
        }
        this.f199241j = charSequence.toString();
        this.G.setText(charSequence);
        if (f.a()) {
            f.b(this.G, R.dimen.b);
        } else if (is4.a.D(x())) {
            this.G.setTextSize(0, is4.a.f(x(), R.dimen.b) * is4.a.m(x()));
        }
        R0(charSequence.toString());
    }

    public abstract View D();

    public void D0(String str) {
        if (this.F == null) {
            return;
        }
        this.f199241j = str;
        if (f.a()) {
            f.b(this.G, R.dimen.b);
        } else if (is4.a.D(x())) {
            this.G.setTextSize(0, is4.a.f(x(), R.dimen.b) * is4.a.m(x()));
        }
        Y0();
        R0(str);
    }

    public CharSequence E() {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return null;
        }
        String str = this.f199241j;
        return str != null ? str : bVar.n();
    }

    public void E0(int i16) {
        this.G.setVisibility(i16);
    }

    public wa F(int i16) {
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            wa waVar = (wa) it.next();
            if (waVar.f197808a == i16) {
                return waVar;
            }
        }
        return null;
    }

    public void F0(int i16) {
        if (Build.VERSION.SDK_INT < 26 || q()) {
            return;
        }
        this.f199259s.getWindow().setNavigationBarColor(i16);
        boolean zG = gk.g(i16);
        View decorView = this.f199259s.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(zG ? systemUiVisibility & (-17) : systemUiVisibility | 16);
        this.f199258r0 = i16;
        if (y() != -1 || this.f199263u == null || W()) {
            return;
        }
        this.f199263u.setEnd2StartBgColorByNavigationBar(i16);
    }

    public androidx.appcompat.app.b G() {
        return this.f199259s.getSupportActionBar();
    }

    public void G0(boolean z16) {
        View view;
        this.f199239i = z16;
        if (this.f199223a == null && (view = this.f199229d) != null) {
            this.f199223a = view.findViewById(R.id.jmd);
        }
        View view2 = this.f199223a;
        if (view2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMActivityController", "jacks error npe translayer !", null);
            return;
        }
        view2.setFocusable(!z16);
        this.f199223a.setFocusableInTouchMode(!z16);
        if (z16) {
            synchronized (f199221w0) {
                PowerManager.WakeLock wakeLock = f199220v0;
                if (wakeLock == null || !wakeLock.isHeld()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "repeatedly release screen off wakelock from object: %s, drop this call.", toString());
                } else {
                    PowerManager.WakeLock wakeLock2 = f199220v0;
                    ie0.a.c(wakeLock2, "com/tencent/mm/ui/MMActivityController", "releaseWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock2.release();
                    ie0.a.f(wakeLock2, "com/tencent/mm/ui/MMActivityController", "releaseWakeLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "after release screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(f199220v0.isHeld()));
                    f199220v0 = null;
                }
            }
            return;
        }
        AppCompatActivity appCompatActivityX = x();
        synchronized (f199221w0) {
            if (f199220v0 == null) {
                f199220v0 = ((PowerManager) appCompatActivityX.getSystemService("power")).newWakeLock(32, "screen Lock");
            }
            if (f199220v0.isHeld()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "repeatedly acquire screen off wakelock from object: %s, drop this call.", toString());
            } else {
                PowerManager.WakeLock wakeLock3 = f199220v0;
                ie0.a.c(wakeLock3, "com/tencent/mm/ui/MMActivityController", "acquireWakeLock", "(Landroid/content/Context;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLock3.acquire();
                ie0.a.f(wakeLock3, "com/tencent/mm/ui/MMActivityController", "acquireWakeLock", "(Landroid/content/Context;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "after acquire screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(f199220v0.isHeld()));
            }
        }
    }

    public void H() {
        View view = this.Z;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "hideActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "hideActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.H;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/MMActivityController", "hideActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController", "hideActionBarOperationArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void H0(int i16) {
        W0(this.f199259s, i16);
        O0(gk.g(i16));
    }

    public void I() {
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Dialog dialog = (Dialog) this.E.get(i16);
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
            this.E.clear();
            this.E = null;
        }
    }

    public void I0(int i16, int i17) {
        if (this.F == null) {
            return;
        }
        if (i16 == 0) {
            this.f199243k = 0;
            this.f199247m = null;
        } else if (this.f199243k != i16) {
            this.f199243k = i16;
            this.f199247m = z(this.f199261t.getResources().getDimensionPixelSize(R.dimen.k), this.f199243k);
        }
        if (i17 == 0) {
            this.f199245l = 0;
            this.f199249n = null;
        } else if (this.f199245l != i17) {
            this.f199245l = i17;
            this.f199249n = z(this.f199261t.getResources().getDimensionPixelSize(R.dimen.k), this.f199245l);
        }
        Y0();
    }

    public void J() {
    }

    public void J0(int i16) {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return;
        }
        if (i16 == 0) {
            bVar.L();
            W0(this.f199259s, this.N);
        } else {
            bVar.o();
            W0(this.f199259s, x().getResources().getColor(R.color.f3));
        }
    }

    public void K() {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return;
        }
        bVar.o();
    }

    public void K0(boolean z16) {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return;
        }
        bVar.B(z16);
        View view = this.I;
        if (view != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "showHomeBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "showHomeBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public boolean L() {
        AppCompatActivity appCompatActivity = this.f199259s;
        if (appCompatActivity != null) {
            View currentFocus = appCompatActivity.getCurrentFocus();
            return currentFocus == null ? N(this.f199229d) : N(currentFocus);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "hideVKB error, mAppCompatActivity is null", null);
        return N(this.f199229d);
    }

    public final void L0(boolean z16, int i16, boolean z17) {
        boolean z18;
        LinkedList linkedList = this.C;
        if (z16) {
            Iterator it = linkedList.iterator();
            z18 = false;
            while (it.hasNext()) {
                wa waVar = (wa) it.next();
                if (waVar.f197814g != z17) {
                    waVar.f197814g = z17;
                    z18 = true;
                }
            }
        } else {
            Iterator it5 = linkedList.iterator();
            z18 = false;
            while (it5.hasNext()) {
                wa waVar2 = (wa) it5.next();
                if (waVar2.f197808a == i16 && waVar2.f197814g != z17) {
                    waVar2.f197814g = z17;
                    z18 = true;
                }
            }
        }
        com.tencent.mm.ui.tools.k7 k7Var = this.A;
        boolean z19 = k7Var != null ? k7Var.f197210c : false;
        if (z18 && !z19) {
            N0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "show option menu, target id %d, changed %B, searching %B", Integer.valueOf(i16), Boolean.valueOf(z18), Boolean.valueOf(z19));
    }

    public boolean N(View view) {
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        if (view == null || (inputMethodManager = (InputMethodManager) this.f199261t.getSystemService("input_method")) == null || (windowToken = view.getWindowToken()) == null) {
            return false;
        }
        try {
            boolean zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "hideVKB status:%s", Boolean.valueOf(zHideSoftInputFromWindow));
            return zHideSoftInputFromWindow;
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMActivityController", "hide VKB(View) exception %s", e16);
            return false;
        }
    }

    public void N0() {
        this.f199259s.supportInvalidateOptionsMenu();
    }

    public final void O(Activity activity) {
        if (this.F == null || e0()) {
            return;
        }
        if (!this.O) {
            this.N = u();
        }
        this.Q = gk.g(this.N);
        q0(this.N);
        this.F.I(new ColorDrawable(x().getResources().getColor(android.R.color.transparent)));
        this.F.F(false);
        this.F.B(false);
        this.F.E(false);
        this.F.D(true);
        this.F.H(R.drawable.b84);
        if (this.f199242j0 == -1) {
            this.F.y(ad.b(x()).inflate(this.f199240i0, (ViewGroup) new LinearLayout(x()), false));
        } else {
            this.F.y(ad.b(x()).inflate(this.f199242j0, (ViewGroup) new LinearLayout(x()), false));
        }
        this.G = (TextView) r(android.R.id.text1);
        this.M = (TextView) r(android.R.id.text2);
        f.b(this.G, R.dimen.b);
        this.H = r(R.id.oct);
        this.L = (ProgressBar) r(R.id.lbl);
        this.I = r(R.id.actionbar_up_indicator);
        this.f199222J = (WeImageView) r(R.id.actionbar_up_indicator_btn);
        this.f199234f0 = is4.a.f(x(), R.dimen.ajt);
        View view = this.I;
        if (view != null) {
            view.post(new ta(this));
            this.I.setOnTouchListener(new ua(this));
        }
        WeImageView weImageView = this.f199222J;
        if (weImageView != null) {
            weImageView.setContentDescription(x().getString(R.string.ig));
        }
        TextView textView = (TextView) r(R.id.i0i);
        this.K = textView;
        f.b(textView, R.dimen.b);
        TextView textView2 = this.G;
        if (textView2 != null) {
            textView2.setText(R.string.wp);
        }
        this.Z = r(R.id.h1);
        this.f199224a0 = (AlbumChooserView) r(R.id.gg);
        if (activity.getClass().getName() == "WebViewUI") {
            WeImageView weImageView2 = this.f199222J;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
            View view2 = this.I;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (activity instanceof MMActivity) {
            WeImageView weImageView3 = this.f199222J;
            if (weImageView3 != null) {
                weImageView3.setVisibility(0);
            }
            View view3 = this.I;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView3 = this.G;
            if (textView3 != null) {
                textView3.setVisibility(0);
                oj.o0(this.G.getPaint(), 0.8f);
            }
        } else {
            WeImageView weImageView4 = this.f199222J;
            if (weImageView4 != null) {
                weImageView4.setVisibility(8);
            }
            View view4 = this.I;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/MMActivityController", "initActionBar", "(Landroid/app/Activity;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        P0();
    }

    public void O0(boolean z16) {
        View decorView = this.f199259s.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z16 ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
    }

    public final void P() {
        if (this.actionbarView == null) {
            View viewFindViewById = this.f199259s.getWindow().getDecorView().findViewById(R.id.ei);
            this.actionbarView = viewFindViewById;
            if (viewFindViewById != null) {
                this.W = viewFindViewById.getLayoutParams();
            }
        }
    }

    public void P0() {
        if (!this.Q) {
            WeImageView weImageView = this.f199222J;
            if (weImageView != null) {
                weImageView.setIconColor(this.f199261t.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            TextView textView = this.G;
            if (textView != null) {
                textView.setTextColor(this.f199261t.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            if (this.M != null) {
                int color = this.f199254p0;
                if (color == 0) {
                    color = this.f199261t.getResources().getColor(R.color.UN_BW_0_Alpha_0_9);
                }
                this.M.setTextColor(color);
            }
            WeImageView weImageView2 = this.T;
            if (weImageView2 != null && weImageView2.getVisibility() == 0) {
                this.T.setIconColor(this.f199261t.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                return;
            }
            TextView textView2 = this.U;
            if (textView2 == null || textView2.getVisibility() != 0) {
                return;
            }
            this.U.setTextColor(is4.a.e(this.f199261t, R.color.a0e));
            return;
        }
        WeImageView weImageView3 = this.f199222J;
        if (weImageView3 != null) {
            x0(weImageView3, -1, PorterDuff.Mode.SRC_ATOP);
        }
        TextView textView3 = this.G;
        if (textView3 != null) {
            textView3.setTextColor(this.f199261t.getResources().getColor(R.color.by));
        }
        if (this.M != null) {
            int color2 = this.f199254p0;
            if (color2 == 0) {
                color2 = this.f199261t.getResources().getColor(R.color.by);
            }
            this.M.setTextColor(color2);
        }
        WeImageView weImageView4 = this.T;
        if (weImageView4 == null || weImageView4.getVisibility() != 0) {
            TextView textView4 = this.U;
            if (textView4 == null || textView4.getVisibility() != 0) {
                return;
            }
            this.U.setTextColor(is4.a.e(this.f199261t, R.color.bz));
            return;
        }
        if (this.T.getDrawable() == null) {
            x0(this.T, -1, PorterDuff.Mode.SRC_ATOP);
            return;
        }
        Drawable drawable = this.T.getDrawable();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        if (this.f199230d0) {
            drawable.setColorFilter(-1, mode);
        } else {
            drawable.clearColorFilter();
        }
    }

    public final void Q() {
        if (this.D == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "initCustomMenuHelper, init, mAppCompatActivity:%s", this.f199259s);
            new y45.v3();
            new y45.v3();
            y45.v3.f429938a.f429955a = U();
            y45.v3.f429938a.f429956b = V();
            int iMax = Math.max(this.X, lk.e(this.f199261t, R.dimen.ay));
            y45.w3 w3Var = y45.v3.f429938a;
            w3Var.f429957c = iMax;
            this.D = new com.tencent.mm.ui.tools.e(this.f199259s, w3Var);
        }
        if (this.D != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "initCustomMenuHelper has init.", null);
        }
    }

    public void Q0(Drawable drawable) {
        WeImageView weImageView;
        if (this.F == null || (weImageView = this.f199222J) == null || drawable == null) {
            return;
        }
        weImageView.setImageDrawable(drawable);
        drawable.invalidateSelf();
    }

    public void R0(String str) {
        dw4.b.f216875a.getClass();
    }

    public final void S(int i16, boolean z16, String str, String str2, String str3, int i17, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "initNotifyView viewid[%d], visible[%b], uithread[%b], noticeid[%s], position[%d], notifyView[%s]", Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z17), str3, Integer.valueOf(i17), this.f199231e);
        if (d0()) {
            if (z16 || this.f199231e != null) {
                androidx.appcompat.app.b bVar = this.F;
                if (bVar != null && !bVar.q()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "initNotifyView mActionBar not showing", null);
                    return;
                }
                if (this.f199235g == null) {
                    this.f199235g = (FrameLayout) this.f199229d.findViewById(R.id.jlt);
                }
                View view = this.f199231e;
                if (view != null) {
                    this.f199235g.removeView(view);
                }
                View viewInflate = this.f199227c.inflate(i16 > 0 ? i16 : R.layout.c1s, (ViewGroup) null);
                this.f199231e = viewInflate;
                this.f199233f = (TextView) viewInflate.findViewById(R.id.kgh);
                this.f199231e.findViewById(R.id.kg_).setOnClickListener(new oa(this, str3, i17));
                this.f199231e.setOnClickListener(new pa(this, str));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                if (this.f199236g0) {
                    layoutParams.setMargins(0, com.tencent.mm.sdk.platformtools.j.d(this.f199259s, 48.0f), 0, 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz initNotifyView [%d, %d]", Integer.valueOf(layoutParams.height), Integer.valueOf(layoutParams.topMargin));
                }
                FrameLayout frameLayout = this.f199235g;
                frameLayout.addView(this.f199231e, frameLayout.getChildCount(), layoutParams);
                View view2 = this.f199231e;
                if (view2 != null) {
                    if (!z17) {
                        view2.post(new qa(this, z16, str2, str));
                        return;
                    }
                    int i18 = z16 ? 0 : 8;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i18));
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "initNotifyView", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController", "initNotifyView", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    String string = this.f199261t.getString(R.string.fz3);
                    String string2 = com.tencent.mm.sdk.platformtools.x8.K0(str2) ? this.f199261t.getString(R.string.bq2) : str2;
                    if (str != null) {
                        SpannableString spannableString = new SpannableString(string2 + string);
                        spannableString.setSpan(new ForegroundColorSpan(-10119449), string2.length(), string2.length() + string.length(), 33);
                        this.f199233f.setText(spannableString);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz url is null 1", null);
                        this.f199233f.setText(string2);
                    }
                    this.f199231e.invalidate();
                    this.f199235g.invalidate();
                }
            }
        }
    }

    public final void S0() {
        if (this.S && this.N == 0) {
            this.Q = this.R;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "[updateIsDarkActionBar] : isDarkActionBar = isDarkMode", null);
        } else {
            boolean zG = gk.g(this.N);
            this.Q = zG;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "[updateIsDarkActionBar] : isDarkActionBar = %s of ActionBarColor 0x%08X", Boolean.valueOf(zG), Integer.valueOf(this.N));
        }
    }

    public boolean T() {
        return this instanceof qb;
    }

    public void T0(int i16, int i17) {
        wa waVarF = F(i16);
        if (waVarF == null || waVarF.f197809b == i17) {
            return;
        }
        waVarF.f197809b = i17;
        N0();
    }

    public boolean U() {
        return true;
    }

    public void U0(int i16, boolean z16) {
        wa waVarF = F(i16);
        if (waVarF == null || waVarF.f197820m == z16) {
            return;
        }
        waVarF.f197820m = z16;
        N0();
    }

    public boolean V() {
        return false;
    }

    public void V0(int i16, String str) {
        wa waVarF = F(i16);
        if (waVarF != null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if ((str == null ? "" : str).equals(waVarF.f197815h)) {
                return;
            }
            waVarF.f197815h = str;
            N0();
        }
    }

    public abstract boolean W();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W0(android.app.Activity r3, int r4) {
        /*
            r2 = this;
            eo.m.e()
            boolean r0 = r3 instanceof com.tencent.mm.ui.MMActivity
            if (r0 == 0) goto L24
            r0 = r3
            com.tencent.mm.ui.MMActivity r0 = (com.tencent.mm.ui.MMActivity) r0
            boolean r1 = r0.fixStatusbar
            if (r1 == 0) goto L24
            boolean r0 = r0.isSupportNavigationSwipeBack()
            if (r0 == 0) goto L24
            android.view.View r0 = r2.w()
            android.view.Window r3 = r3.getWindow()
            boolean r3 = s35.n.h(r3)
            s35.a.a(r0, r4, r3)
            goto L2b
        L24:
            android.view.Window r3 = r3.getWindow()
            r3.setStatusBarColor(r4)
        L2b:
            r2.f199262t0 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.y9.W0(android.app.Activity, int):void");
    }

    public final boolean X(Activity activity) {
        if (activity == null) {
            return false;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.kc, typedValue, true);
        CharSequence charSequence = typedValue.string;
        return charSequence != null && charSequence.equals(activity.getString(R.string.fhd));
    }

    public void X0(Activity activity, int i16) {
        this.Q = gk.g(i16);
        W0(activity, i16);
        O0(this.Q);
    }

    public final boolean Y(Activity activity) {
        if (activity == null) {
            return false;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.kc, typedValue, true);
        CharSequence charSequence = typedValue.string;
        return charSequence != null && charSequence.equals(activity.getString(R.string.hdl));
    }

    public final void Y0() {
        int i16;
        int i17;
        int i18;
        int dimensionPixelSize = this.f199261t.getResources().getDimensionPixelSize(R.dimen.b);
        String str = this.f199243k != 0 ? "# %s" : "%s";
        if (this.f199245l != 0) {
            str = str + " #";
            i16 = 1;
        } else {
            i16 = 0;
        }
        if (this.f199255q) {
            str = str + " #";
            i16 += 2;
            i17 = 1;
        } else {
            i17 = 0;
        }
        if (this.f199257r) {
            str = str + " #";
            i17 += 2;
            i16 += 2;
            i18 = 1;
        } else {
            i18 = 0;
        }
        CharSequence charSequenceA = z05.d.a(this.f199261t, String.format(str, this.f199241j));
        if (charSequenceA instanceof SpannableString) {
            SpannableString spannableString = (SpannableString) charSequenceA;
            if (this.f199243k != 0) {
                spannableString.setSpan(this.f199247m, 0, 1, 33);
            }
            if (this.f199245l != 0) {
                int length = spannableString.length() - i16;
                spannableString.setSpan(this.f199249n, length, length + 1, 33);
            }
            if (this.f199255q) {
                if (this.f199251o == null) {
                    Drawable drawableE = gk.e(x(), R.raw.icons_outlined_bellring_off, x().getResources().getColor(R.color.eb));
                    if (this.Q) {
                        gk.f(drawableE, -1);
                    }
                    drawableE.setBounds(0, 0, lk.e(x(), R.dimen.cn), lk.e(x(), R.dimen.cn));
                    y45.n nVar = new y45.n(drawableE, 1);
                    int intrinsicHeight = (drawableE.getIntrinsicHeight() - dimensionPixelSize) / 2;
                    this.f199251o = nVar;
                }
                int length2 = spannableString.length() - i17;
                spannableString.setSpan(this.f199251o, length2, length2 + 1, 33);
            }
            if (this.f199257r) {
                if (this.f199253p == null) {
                    this.f199253p = z(dimensionPixelSize, R.raw.chat_phone_notify_title_icon);
                }
                int length3 = spannableString.length() - i18;
                spannableString.setSpan(this.f199253p, length3, length3 + 1, 33);
            }
        }
        TextView textView = this.G;
        if (textView != null) {
            textView.setText(charSequenceA);
        }
    }

    public boolean Z() {
        return false;
    }

    public final boolean a0(Activity activity) {
        if (activity == null) {
            return false;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.kc, typedValue, true);
        CharSequence charSequence = typedValue.string;
        return charSequence != null && charSequence.equals(activity.getString(R.string.k1z));
    }

    public boolean c0() {
        return !(this instanceof j45.f0);
    }

    /* JADX WARN: Removed duplicated region for block: B:365:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x049d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.view.Menu r35) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.y9.d(android.view.Menu):void");
    }

    public boolean d0() {
        return true;
    }

    public void e(boolean z16) {
        ot4.b bVarB = B();
        ((rd5.t0) rd5.t0.f344539d).h(new z9(this, z16, bVarB), "ActivateBroadcast-Thread");
    }

    public boolean e0() {
        return false;
    }

    public void f(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        i(i16, i18, this.f199261t.getString(i17), false, onMenuItemClickListener, null, xa.NORMAL);
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f0(android.content.Context r12, androidx.appcompat.app.AppCompatActivity r13) {
        /*
            Method dump skipped, instructions count: 1031
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.y9.f0(android.content.Context, androidx.appcompat.app.AppCompatActivity):void");
    }

    public void g(int i16, String str, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        i(i16, i17, str, false, onMenuItemClickListener, null, xa.NORMAL);
    }

    public abstract void g0();

    public void h(int i16, String str, Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        xa xaVar = xa.NORMAL;
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197812e = drawable;
        waVar.f197815h = str;
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = null;
        waVar.f197819l = xaVar;
        p0(i16);
        this.C.add(waVar);
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new la(this), 200L);
    }

    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.ViewGroup, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v82 */
    public boolean h0(Menu menu) throws NoSuchFieldException, SecurityException {
        com.tencent.mm.ui.tools.k7 k7Var;
        boolean z16;
        boolean z17;
        boolean z18;
        LinkedList linkedList = this.C;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "on create option menu, menuCache size:%d", Integer.valueOf(linkedList.size()));
        if (this.F == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "error, mActionBar is null or cache size:%d", Integer.valueOf(linkedList.size()));
            d(menu);
            return false;
        }
        ?? r36 = 0;
        this.f199246l0 = null;
        this.f199248m0 = null;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            wa waVar = (wa) it.next();
            int i16 = waVar.f197808a;
            if (i16 != 16908332) {
                if (i16 != R.id.jha) {
                    MenuItem menuItemAdd = menu.add(0, i16, 0, waVar.f197815h);
                    String name = getClass().getName();
                    if (menuItemAdd == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MenuItemUtil", "fixTitleCondensed fail, item is null", r36);
                    } else if (menuItemAdd.getTitleCondensed() == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MenuItemUtil", "%s title condensed is null, fix it", name);
                        menuItemAdd.setTitleCondensed("");
                    } else if (!(menuItemAdd.getTitleCondensed() instanceof String)) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MenuItemUtil", "%s title condensed is not String type, cur type[%s], cur value[%s], fix it", name, menuItemAdd.getTitleCondensed().getClass().getName(), menuItemAdd.getTitleCondensed());
                        menuItemAdd.setTitleCondensed(menuItemAdd.getTitleCondensed().toString());
                    }
                    aa aaVar = new aa(this, menuItemAdd, waVar);
                    ba baVar = new ba(this, waVar);
                    ca caVar = new ca(this, waVar);
                    if (waVar.f197809b == 0 && waVar.f197812e == null) {
                        if (waVar.f197817j == null) {
                            waVar.f197817j = View.inflate(this.f199261t, R.layout.b9, r36);
                        }
                        TextView textView = (TextView) waVar.f197817j.findViewById(R.id.fu);
                        this.U = textView;
                        textView.setVisibility(0);
                        ((ImageView) waVar.f197817j.findViewById(R.id.s89)).setVisibility(waVar.f197820m ? 0 : 8);
                        Button button = (Button) waVar.f197817j.findViewById(R.id.fp);
                        this.V = button;
                        button.setVisibility(8);
                        f.b(this.V, R.dimen.b3);
                        f.b(this.U, R.dimen.b);
                        View viewFindViewById = waVar.f197817j.findViewById(R.id.r3);
                        this.f199226b0 = viewFindViewById;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        xa xaVar = waVar.f197819l;
                        if (xaVar == xa.RED || xaVar == xa.TRANSPARENT_RED_TEXT) {
                            this.U.setTextColor(is4.a.e(x(), R.color.a32));
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.U.setVisibility(8);
                        } else if (xaVar == xa.TRANSPARENT_GREEN_TEXT) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abt));
                            this.V.setTextColor(x().getResources().getColor(R.color.abu));
                            this.U.setVisibility(8);
                        } else if (xaVar == xa.GREEN) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.V.setTextColor(x().getResources().getColor(R.color.abs));
                            this.U.setVisibility(8);
                        } else if (xaVar == xa.BLACK) {
                            this.U.setTextColor(is4.a.e(x(), R.color.a0e));
                        } else if (xaVar == xa.TRANSPARENT_GOLD_TEXT) {
                            this.U.setTextColor(x().getResources().getColor(R.color.x_));
                        } else if (xaVar == xa.GOLDEN) {
                            this.U.setTextColor(x().getResources().getColor(R.color.a31));
                        } else if (xaVar == xa.YELLOW) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.Yellow_100));
                            this.U.setTextColor(is4.a.e(x(), R.color.io));
                            this.U.setVisibility(8);
                        } else if (xa.DARK_GREEN_MODE == xaVar) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "dark green mode.", null);
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.V.setTextColor(x().getResources().getColor(R.color.abs));
                            this.U.setVisibility(8);
                        } else if (xaVar == xa.ORANGE) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.V.setTextColor(x().getResources().getColor(R.color.abs));
                            this.U.setVisibility(8);
                        } else if (xa.SMART_GALLERY_SEARCH_ENTRY == xaVar) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "smart gallery entry %s.", Boolean.valueOf(this.f199267y));
                            this.U.setVisibility(8);
                            if (this.f199267y) {
                                View view = this.f199226b0;
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(0);
                                Collections.reverse(arrayList2);
                                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                this.f199226b0.setOnClickListener(aaVar);
                            } else {
                                if (8 == this.f199226b0.getVisibility()) {
                                    View view2 = this.f199226b0;
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.add(4);
                                    Collections.reverse(arrayList3);
                                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                    ie0.a.f(view2, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                } else if (this.f199226b0.getVisibility() == 0) {
                                    this.f199226b0.animate().alpha(0.0f).setDuration(200L).withEndAction(new da(this));
                                }
                                this.f199226b0.setOnClickListener(null);
                            }
                        } else if (xa.FEED_FOLLOW == xaVar) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.V.setTextColor(x().getResources().getColor(R.color.abs));
                            this.U.setVisibility(8);
                        } else if (xa.FEED_UNFOLLOW == xaVar) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.d));
                            this.V.setTextColor(is4.a.d(x(), R.color.BW_0_Alpha_0_9));
                            this.U.setVisibility(8);
                        } else if (xa.FINDER_LIVE == xaVar) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.abr));
                            this.V.setTextColor(x().getResources().getColor(R.color.abs));
                            this.U.setVisibility(8);
                        } else if (xa.ALTER_BTN_BACKGROUND == waVar.f197819l) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.a9e));
                            this.V.setTextColor(is4.a.d(x(), R.color.gu));
                            this.U.setVisibility(8);
                        } else if (xa.TIGER2022 == waVar.f197819l) {
                            this.V.setVisibility(0);
                            this.V.setBackgroundColor(x().getResources().getColor(R.color.a6h));
                            this.V.setTextColor(is4.a.e(x(), R.color.io));
                            this.U.setVisibility(8);
                        } else if (xa.SELECT == waVar.f197819l) {
                            this.U.setVisibility(8);
                            this.f199228c0 = waVar.f197817j.findViewById(R.id.ft);
                            View view3 = this.f199228c0;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(view3, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            this.f199228c0.setOnClickListener(aaVar);
                        } else if (xa.BLUE_TEXT_MEDIUM == waVar.f197819l) {
                            this.U.setTextColor(is4.a.e(x(), R.color.Link_100));
                            oj.p0(this.U.getPaint());
                        } else if (this.P != 0) {
                            this.U.setTextColor(this.P);
                        } else if (this.Q) {
                            this.U.setTextColor(is4.a.e(x(), R.color.bz));
                        } else {
                            this.U.setTextColor(is4.a.e(x(), R.color.a0e));
                        }
                        this.U.setText(waVar.f197815h);
                        int i17 = waVar.f197816i;
                        if (i17 != 0) {
                            this.U.setTextColor(i17);
                        }
                        if (waVar.f197828u) {
                            this.U.setTextColor(waVar.f197824q);
                            this.V.setBackgroundColor(waVar.f197826s);
                            this.V.setTextColor(waVar.f197824q);
                            Button button2 = this.V;
                            float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);
                            if (button2 == null) {
                                z18 = true;
                            } else {
                                z18 = true;
                                button2.setOutlineProvider(new t55.a(true, true, fB));
                            }
                            if (button2 != null) {
                                button2.setClipToOutline(z18);
                            }
                        } else if (waVar.f197826s != 0) {
                            if (oj.C()) {
                                this.U.setTextColor(waVar.f197825r);
                                this.V.setBackgroundColor(waVar.f197827t);
                                this.V.setTextColor(waVar.f197825r);
                                Button button3 = this.V;
                                float fB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);
                                if (button3 == null) {
                                    z17 = true;
                                } else {
                                    z17 = true;
                                    button3.setOutlineProvider(new t55.a(true, true, fB2));
                                }
                                if (button3 != null) {
                                    button3.setClipToOutline(z17);
                                }
                            } else {
                                this.U.setTextColor(waVar.f197824q);
                                this.V.setBackgroundColor(waVar.f197826s);
                                this.V.setTextColor(waVar.f197824q);
                                Button button4 = this.V;
                                float fB3 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);
                                if (button4 == null) {
                                    z16 = true;
                                } else {
                                    z16 = true;
                                    button4.setOutlineProvider(new t55.a(true, true, fB3));
                                }
                                if (button4 != null) {
                                    button4.setClipToOutline(z16);
                                }
                            }
                        }
                        this.U.setOnClickListener(aaVar);
                        this.U.setOnLongClickListener(baVar);
                        this.U.setEnabled(waVar.f197813f);
                        this.U.setOnTouchListener(caVar);
                        this.V.setText(waVar.f197815h);
                        this.V.setOnClickListener(aaVar);
                        this.V.setOnLongClickListener(baVar);
                        this.V.setOnTouchListener(caVar);
                        this.V.setEnabled(waVar.f197813f);
                        menuItemAdd.setActionView(waVar.f197817j);
                    } else {
                        if (waVar.f197818k == null) {
                            waVar.f197818k = View.inflate(this.f199261t, R.layout.b9, null);
                        }
                        ImageView imageView = (ImageView) waVar.f197818k.findViewById(R.id.d0v);
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        if (linkedList.size() <= 1) {
                            this.T = (WeImageView) waVar.f197818k.findViewById(R.id.fq);
                            ((ImageView) waVar.f197818k.findViewById(R.id.d2h)).setVisibility(waVar.f197820m ? 0 : 8);
                            View viewFindViewById2 = waVar.f197818k.findViewById(R.id.fr);
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList5.add(8);
                            Collections.reverse(arrayList5);
                            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById3 = waVar.f197818k.findViewById(R.id.fs);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(8);
                            Collections.reverse(arrayList6);
                            ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                            ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById4 = waVar.f197818k.findViewById(R.id.d2i);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(8);
                            Collections.reverse(arrayList7);
                            ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                            ie0.a.f(viewFindViewById4, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById5 = waVar.f197818k.findViewById(R.id.d2j);
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(8);
                            Collections.reverse(arrayList8);
                            ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
                            ie0.a.f(viewFindViewById5, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        } else if (((wa) linkedList.get(linkedList.size() - 1)).equals(waVar)) {
                            this.T = (WeImageView) waVar.f197818k.findViewById(R.id.fs);
                            ((ImageView) waVar.f197818k.findViewById(R.id.d2j)).setVisibility(waVar.f197820m ? 0 : 8);
                            View viewFindViewById6 = waVar.f197818k.findViewById(R.id.fr);
                            ArrayList arrayList9 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList9.add(8);
                            Collections.reverse(arrayList9);
                            ie0.a.d(viewFindViewById6, arrayList9.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById6.setVisibility(((Integer) arrayList9.get(0)).intValue());
                            ie0.a.f(viewFindViewById6, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById7 = waVar.f197818k.findViewById(R.id.fq);
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.add(8);
                            Collections.reverse(arrayList10);
                            ie0.a.d(viewFindViewById7, arrayList10.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById7.setVisibility(((Integer) arrayList10.get(0)).intValue());
                            ie0.a.f(viewFindViewById7, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById8 = waVar.f197818k.findViewById(R.id.d2i);
                            ArrayList arrayList11 = new ArrayList();
                            arrayList11.add(8);
                            Collections.reverse(arrayList11);
                            ie0.a.d(viewFindViewById8, arrayList11.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById8.setVisibility(((Integer) arrayList11.get(0)).intValue());
                            ie0.a.f(viewFindViewById8, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById9 = waVar.f197818k.findViewById(R.id.d2h);
                            ArrayList arrayList12 = new ArrayList();
                            arrayList12.add(8);
                            Collections.reverse(arrayList12);
                            ie0.a.d(viewFindViewById9, arrayList12.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById9.setVisibility(((Integer) arrayList12.get(0)).intValue());
                            ie0.a.f(viewFindViewById9, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        } else {
                            this.T = (WeImageView) waVar.f197818k.findViewById(R.id.fr);
                            ((ImageView) waVar.f197818k.findViewById(R.id.d2i)).setVisibility(waVar.f197820m ? 0 : 8);
                            View viewFindViewById10 = waVar.f197818k.findViewById(R.id.fs);
                            ArrayList arrayList13 = new ArrayList();
                            ThreadLocal threadLocal4 = je0.c.f279565a;
                            arrayList13.add(8);
                            Collections.reverse(arrayList13);
                            ie0.a.d(viewFindViewById10, arrayList13.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById10.setVisibility(((Integer) arrayList13.get(0)).intValue());
                            ie0.a.f(viewFindViewById10, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById11 = waVar.f197818k.findViewById(R.id.fq);
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(8);
                            Collections.reverse(arrayList14);
                            ie0.a.d(viewFindViewById11, arrayList14.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById11.setVisibility(((Integer) arrayList14.get(0)).intValue());
                            ie0.a.f(viewFindViewById11, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById12 = waVar.f197818k.findViewById(R.id.d2j);
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(8);
                            Collections.reverse(arrayList15);
                            ie0.a.d(viewFindViewById12, arrayList15.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById12.setVisibility(((Integer) arrayList15.get(0)).intValue());
                            ie0.a.f(viewFindViewById12, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            View viewFindViewById13 = waVar.f197818k.findViewById(R.id.d2h);
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(8);
                            Collections.reverse(arrayList16);
                            ie0.a.d(viewFindViewById13, arrayList16.toArray(), "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById13.setVisibility(((Integer) arrayList16.get(0)).intValue());
                            ie0.a.f(viewFindViewById13, "com/tencent/mm/ui/MMActivityController", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        this.T.setVisibility(0);
                        Drawable drawable = waVar.f197812e;
                        if (drawable != null) {
                            this.T.setImageDrawable(drawable);
                        } else {
                            this.T.setImageResource(waVar.f197809b);
                        }
                        int i18 = this.P;
                        if (i18 != 0) {
                            x0(this.T, i18, PorterDuff.Mode.SRC_ATOP);
                        } else {
                            int i19 = waVar.f197810c;
                            if (i19 != 0) {
                                if (waVar.f197811d) {
                                    x0(this.T, i19, PorterDuff.Mode.SRC_ATOP);
                                }
                            } else if (this.Q) {
                                x0(this.T, -1, PorterDuff.Mode.SRC_ATOP);
                            } else {
                                this.T.setIconColor(this.f199261t.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                            }
                        }
                        this.T.setOnClickListener(aaVar);
                        this.T.setEnabled(waVar.f197813f);
                        this.T.setContentDescription(waVar.f197815h);
                        this.T.setTag(R.id.nwr, Integer.valueOf(waVar.f197809b));
                        if (waVar.f197822o != null) {
                            this.T.setOnLongClickListener(baVar);
                        }
                        menuItemAdd.setActionView(waVar.f197818k);
                    }
                    menuItemAdd.setEnabled(waVar.f197813f);
                    menuItemAdd.setVisible(waVar.f197814g);
                    menuItemAdd.setShowAsAction(2);
                    if (waVar.f197809b == R.drawable.ap2) {
                        this.f199246l0 = waVar;
                        this.f199248m0 = menuItemAdd;
                    }
                    r36 = 0;
                } else if (this.f199268z && (k7Var = this.A) != null) {
                    k7Var.j(this.f199259s, menu);
                }
            }
        }
        d(menu);
        return true;
    }

    public final void i(int i16, int i17, String str, boolean z16, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener, xa xaVar) {
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197809b = i17;
        waVar.f197815h = str;
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = onLongClickListener;
        waVar.f197819l = xaVar;
        waVar.f197820m = z16;
        if (i17 == R.drawable.ap2 || i17 == R.raw.icons_outlined_more || i17 == R.raw.actionbar_icon_dark_more || (i17 == R.raw.icons_outlined_help && com.tencent.mm.sdk.platformtools.x8.K0(str))) {
            waVar.f197815h = this.f199261t.getString(R.string.w_);
        }
        p0(waVar.f197808a);
        this.C.add(waVar);
        N0();
    }

    public boolean i0(int i16, KeyEvent keyEvent) {
        boolean z16;
        com.tencent.mm.ui.tools.k7 k7Var;
        if (keyEvent.getAction() == 0) {
            if (i16 == 24) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "dancy onKeyDown ++", null);
            } else if (i16 == 25) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "dancy onKeyDown --", null);
            }
        }
        boolean z17 = com.tencent.mm.ui.tools.pb.f197343a;
        if (com.tencent.mm.ui.tools.pb.f197343a) {
            Iterator it = ((ArrayList) com.tencent.mm.ui.tools.pb.f197344b).iterator();
            while (it.hasNext()) {
                if (((com.tencent.mm.ui.tools.ob) it.next()).onKeyDown(keyEvent.getKeyCode(), keyEvent)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            return true;
        }
        int i17 = sn.f.f357570a;
        if (!this.f199268z || (k7Var = this.A) == null || !k7Var.l(i16, keyEvent)) {
            return false;
        }
        if (this.Q) {
            q0(x().getResources().getColor(R.color.j7));
        } else {
            q0(x().getResources().getColor(R.color.a07));
        }
        return true;
    }

    public void j(boolean z16, com.tencent.mm.ui.tools.k7 k7Var) {
        wa waVar = new wa();
        waVar.f197808a = R.id.jha;
        waVar.f197815h = this.f199261t.getString(R.string.y8);
        waVar.f197809b = R.raw.actionbar_icon_dark_search;
        waVar.f197821n = null;
        waVar.f197822o = null;
        o0(waVar.f197808a);
        this.C.add(0, waVar);
        this.f199268z = z16;
        this.A = k7Var;
        k7Var.f197223p = this;
        N0();
    }

    public abstract void j0();

    public boolean k() {
        wa waVar = this.B;
        if (waVar == null || !waVar.f197813f) {
            return false;
        }
        l(new tw4.h4(this.f199261t, 0, 0), waVar);
        return true;
    }

    public boolean k0(MenuItem menuItem) {
        if (!this.f199239i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "onOptionsItemSelected screen not enable.", null);
            return true;
        }
        int itemId = menuItem.getItemId();
        wa waVar = this.B;
        if (itemId == waVar.f197808a && waVar.f197813f) {
            l(menuItem, waVar);
            return true;
        }
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            wa waVar2 = (wa) it.next();
            if (menuItem.getItemId() == waVar2.f197808a) {
                menuItem.getItemId();
                l(menuItem, waVar2);
                return true;
            }
        }
        return false;
    }

    public final void l(MenuItem menuItem, wa waVar) {
        if (!this.f199239i) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "callMenuCallback screen not enable.", null);
            return;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = waVar.f197821n;
        if (onMenuItemClickListener != null) {
            onMenuItemClickListener.onMenuItemClick(menuItem);
        }
    }

    public boolean l0(Menu menu) {
        com.tencent.mm.ui.tools.k7 k7Var;
        if (!this.f199268z || (k7Var = this.A) == null) {
            return true;
        }
        k7Var.m(this.f199259s, menu);
        return true;
    }

    public abstract void m(View view);

    public void m0() {
        e(true);
        this.f199238h0.alive();
        BroadcastEvent broadcastEvent = new BroadcastEvent();
        dl.e1 e1Var = broadcastEvent.f51360g;
        e1Var.f212672a = 2;
        e1Var.f212674c = this.f199232e0;
        broadcastEvent.e();
        if (broadcastEvent.f51361h.f212772d == 2) {
            System.currentTimeMillis();
            dl.f1 f1Var = broadcastEvent.f51361h;
            String str = f1Var.f212774f;
            int i16 = f1Var.f212775g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz E_BR_SHOWTYPE_TXTSTRIPE onResume position[%d], noticeId[%s]", Integer.valueOf(i16), str);
            if (i16 <= 0 || i16 == this.f199232e0) {
                dl.f1 f1Var2 = broadcastEvent.f51361h;
                S(f1Var2.f212773e, f1Var2.f212769a, f1Var2.f212770b, f1Var2.f212771c, str, i16, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz E_BR_SHOWTYPE_TXTSTRIPE onResume position not match[%d, %d] ignore display", Integer.valueOf(i16), Integer.valueOf(this.f199232e0));
            }
            System.currentTimeMillis();
        }
        if (fp.e.f232517a) {
            if (com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_fontScaleTip", 0).getBoolean("font_scale_tip", true)) {
                return;
            }
            if (1.0f != is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_fontScaleTip", 0).edit().putBoolean("font_scale_tip", true).apply();
                return;
            }
            if (1.0f != com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getConfiguration().fontScale) {
                ql3.f.INSTANCE.c(15181, 1);
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                r1Var.t(x().getResources().getString(R.string.fed));
                r1Var.g(x().getResources().getString(R.string.fea));
                r1Var.n(x().getResources().getString(R.string.fec));
                r1Var.j(x().getResources().getString(R.string.feb));
                r1Var.b(new va(this));
                r1Var.o();
                com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_fontScaleTip", 0).edit().putBoolean("font_scale_tip", true).apply();
            }
        }
    }

    public void n() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "Edge2Edge disable ActionBar frosted", null);
        this.S = false;
        FrameLayout frameLayout = this.f199235g;
        if (frameLayout instanceof FrostedContentView) {
            final FrostedContentView frostedContentView = (FrostedContentView) frameLayout;
            frostedContentView.post(new Runnable() { // from class: com.tencent.mm.ui.y9$$b
                @Override // java.lang.Runnable
                public final void run() {
                    FrostedContentView frostedContentView2 = frostedContentView;
                    frostedContentView2.setFrostedEnabled(false);
                    frostedContentView2.postInvalidate();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "Edge2Edge after post, frosted disable", null);
                }
            });
        }
    }

    public View n0() {
        return null;
    }

    public void o(final int i16, final int i17, final int i18) {
        FrameLayout frameLayout = this.f199235g;
        if (frameLayout == null || !(frameLayout instanceof FrostedContentView)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "Edge2Edge Frosted content view not initialized", null);
            this.S = false;
            return;
        }
        int i19 = Build.VERSION.SDK_INT;
        if (i19 < 31) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "Edge2Edge Frosted content view not supported on this Android version %d", Integer.valueOf(i19));
            this.S = false;
            return;
        }
        P();
        if (this.actionbarView == null || this.W == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "Edge2Edge cannot set ActionBar frosted, actionbarView or actionbarParams is null", null);
            n();
        } else {
            this.S = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "Edge2Edge enable ActionBar frosted, blurRadius=%d, blurColorResId=%d, blurAlpha=%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            this.actionbarView.post(new Runnable() { // from class: com.tencent.mm.ui.y9$$a
                @Override // java.lang.Runnable
                public final void run() {
                    y9.c(this.f199269d, i16, i17, i18);
                }
            });
        }
    }

    public boolean o0(int i16) {
        int i17 = 0;
        while (true) {
            LinkedList linkedList = this.C;
            if (i17 >= linkedList.size()) {
                return false;
            }
            if (((wa) linkedList.get(i17)).f197808a == i16) {
                linkedList.remove(i17);
                N0();
                return true;
            }
            i17++;
        }
    }

    public final void p(boolean z16, int i16, boolean z17) {
        LinkedList linkedList = this.C;
        if (z16) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                wa waVar = (wa) it.next();
                if (waVar.f197813f != z17) {
                    waVar.f197813f = z17;
                }
            }
        } else {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                wa waVar2 = (wa) it5.next();
                if (waVar2.f197808a == i16 && waVar2.f197813f != z17) {
                    waVar2.f197813f = z17;
                }
            }
        }
        com.tencent.mm.ui.tools.k7 k7Var = this.A;
        if (k7Var == null ? false : k7Var.f197210c) {
            return;
        }
        N0();
    }

    public final boolean p0(int i16) {
        int i17 = 0;
        while (true) {
            LinkedList linkedList = this.C;
            if (i17 >= linkedList.size()) {
                return false;
            }
            if (((wa) linkedList.get(i17)).f197808a == i16) {
                linkedList.remove(i17);
                return true;
            }
            i17++;
        }
    }

    public void q0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "setActionbarColor: 0x%08X", Integer.valueOf(i16));
        if (this.F == null) {
            return;
        }
        this.N = i16;
        this.O = true;
        S0();
        this.F.w(new ColorDrawable(this.N));
        W0(this.f199259s, this.N);
        O0(this.Q);
        P0();
        if (this.N == this.f199261t.getResources().getColor(R.color.aaw)) {
            int i17 = this.N;
            this.f199258r0 = i17;
            F0(i17);
        } else if (this.f199258r0 == 0) {
            F0(this.f199261t.getResources().getColor(R.color.a));
        }
    }

    public View r(int i16) {
        View viewFindViewById = this.f199229d.findViewById(i16);
        return viewFindViewById != null ? viewFindViewById : this.f199259s.findViewById(i16);
    }

    public void r0(int i16) {
        this.P = i16;
        this.f199230d0 = true;
        WeImageView weImageView = this.f199222J;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        }
        TextView textView = this.G;
        if (textView != null && textView.getVisibility() == 0) {
            this.G.setTextColor(i16);
        }
        TextView textView2 = this.M;
        if (textView2 != null && textView2.getVisibility() == 0) {
            this.M.setTextColor(i16);
        }
        WeImageView weImageView2 = this.T;
        if (weImageView2 != null && weImageView2.getVisibility() == 0) {
            this.T.setIconColor(i16);
            return;
        }
        TextView textView3 = this.U;
        if (textView3 == null || textView3.getVisibility() != 0) {
            return;
        }
        this.U.setTextColor(i16);
    }

    public abstract boolean s();

    public void s0(int i16, boolean z16) {
        ViewGroup.LayoutParams layoutParams;
        if (e0()) {
            return;
        }
        if (!z16) {
            int i17 = this.X;
            if (i16 > i17) {
                i16 = i17;
            }
            int i18 = this.Y;
            if (i16 < i18) {
                i16 = i18;
            }
        }
        this.f199260s0 = i16;
        P();
        View view = this.actionbarView;
        if (view == null || (layoutParams = this.W) == null) {
            return;
        }
        layoutParams.height = view.getPaddingTop() + i16 + this.actionbarView.getPaddingBottom();
        this.actionbarView.setLayoutParams(this.W);
        View viewFindViewById = this.actionbarView.findViewById(R.id.ef);
        if (viewFindViewById == null || !(viewFindViewById instanceof Toolbar)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = i16;
        }
        viewFindViewById.setLayoutParams(layoutParams2);
    }

    public void t(boolean z16) {
        Runnable runnable = this.f199252o0;
        Runnable runnable2 = this.f199250n0;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f199266x;
        if (!z16) {
            this.f199259s.getWindow().clearFlags(1024);
            q3Var.removeCallbacks(runnable2);
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 256L);
            return;
        }
        androidx.appcompat.app.b bVar = this.F;
        if (bVar != null) {
            bVar.o();
        }
        q3Var.removeCallbacks(runnable);
        q3Var.removeCallbacks(runnable2);
        q3Var.postDelayed(runnable2, 256L);
    }

    public void t0(MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i16) {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return;
        }
        if (onMenuItemClickListener == null) {
            bVar.B(false);
        } else {
            bVar.B(false);
            View view = this.I;
            if (view != null) {
                view.setOnClickListener(new ka(this, onMenuItemClickListener));
            }
        }
        if (i16 == 0 && this.f199222J.getDrawable() == null) {
            i16 = R.raw.actionbar_icon_dark_back;
        }
        if (this.f199222J != null && i16 != 0) {
            this.I.setTag(R.id.nwr, Integer.valueOf(i16));
            this.f199222J.setImageResource(i16);
        }
        wa waVar = this.B;
        waVar.f197808a = android.R.id.home;
        waVar.f197821n = onMenuItemClickListener;
    }

    public int u() {
        if (!this.O) {
            int color = this.f199261t.getResources().getColor(R.color.a07);
            this.N = color;
            this.Q = gk.g(color);
        }
        return this.N;
    }

    public void u0(boolean z16) {
        WeImageView weImageView = this.f199222J;
        if (weImageView == null) {
            return;
        }
        if (!z16) {
            weImageView.setVisibility(8);
            return;
        }
        weImageView.setVisibility(0);
        TextView textView = this.K;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public abstract String v();

    public void v0(int i16) {
        View view = this.f199229d;
        if (view == null) {
            return;
        }
        if (this.f199235g == null) {
            this.f199235g = (FrameLayout) view.findViewById(R.id.jlt);
        }
        this.f199235g.setBackgroundResource(i16);
        this.f199225b.setBackgroundResource(i16);
    }

    public View w() {
        return this.f199229d;
    }

    public void w0(int i16) {
        if (this.f199235g == null) {
            this.f199235g = (FrameLayout) this.f199229d.findViewById(R.id.jlt);
        }
        View view = this.f199231e;
        if (view != null) {
            this.f199235g.removeView(view);
        }
        this.f199235g.removeView(this.f199225b);
        View viewInflate = ((LayoutInflater) this.f199261t.getSystemService("layout_inflater")).inflate(i16, (ViewGroup) null);
        this.f199225b = viewInflate;
        this.f199235g.addView(viewInflate, 0, new FrameLayout.LayoutParams(-1, -1));
        if (this.f199231e != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, com.tencent.mm.sdk.platformtools.j.d(this.f199261t, 47.0f));
            FrameLayout frameLayout = this.f199235g;
            frameLayout.addView(this.f199231e, frameLayout.getChildCount(), layoutParams);
        }
        this.f199235g.invalidate();
    }

    public AppCompatActivity x() {
        return this.f199259s;
    }

    public final void x0(WeImageView weImageView, int i16, PorterDuff.Mode mode) {
        if (this.f199230d0) {
            weImageView.setIconColor(i16);
        } else {
            weImageView.setClearColorFilter(true);
            weImageView.clearColorFilter();
        }
    }

    public abstract int y();

    public void y0(String str, Runnable runnable) {
        TextView textView;
        if (this.F == null || (textView = this.K) == null) {
            return;
        }
        textView.setVisibility(0);
        this.K.setText(str);
        this.K.setOnClickListener(new ia(this, runnable));
    }

    public final y45.n z(int i16, int i17) throws Resources.NotFoundException {
        Drawable drawable = this.f199261t.getResources().getDrawable(i17);
        if (this.Q) {
            drawable = gk.e(x(), i17, -1);
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        y45.n nVar = new y45.n(drawable, 1);
        int intrinsicHeight = (drawable.getIntrinsicHeight() - i16) / 2;
        return nVar;
    }

    public void z0(String str, Animation animation) {
        androidx.appcompat.app.b bVar = this.F;
        if (bVar == null) {
            return;
        }
        bVar.x(R.layout.bo);
        TextView textView = (TextView) this.F.j().findViewById(R.id.em);
        if (textView == null) {
            return;
        }
        textView.clearAnimation();
        if (animation != null) {
            textView.startAnimation(animation);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        textView.setText(str);
    }
}
