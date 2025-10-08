package lk4;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView;
import tw4.g4;

/* loaded from: classes6.dex */
public class l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public p f298591d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f298592e;

    /* renamed from: f, reason: collision with root package name */
    public e f298593f;

    /* renamed from: g, reason: collision with root package name */
    public g4 f298594g;

    /* renamed from: h, reason: collision with root package name */
    public GameMenuView f298595h;

    /* renamed from: i, reason: collision with root package name */
    public q f298596i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f298597m;

    /* renamed from: n, reason: collision with root package name */
    public final View f298598n;

    /* renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f298599o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f298600p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f298601q = false;

    public l(Context context) {
        this.f298597m = false;
        this.f298592e = context;
        if (context instanceof Activity) {
            ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView();
            if (viewGroup.getChildCount() > 0) {
                this.f298598n = viewGroup.getChildAt(0);
            } else {
                this.f298598n = viewGroup;
            }
        }
        this.f298594g = new g4(context);
        this.f298591d = new p(context);
        this.f298595h = new GameMenuView(context);
        q qVar = new q(context);
        this.f298596i = qVar;
        this.f298595h.setAdapter(qVar);
        this.f298597m = a();
        this.f298591d.setContentView(this.f298595h);
    }

    public final boolean a() {
        DisplayMetrics displayMetrics = this.f298592e.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels > displayMetrics.heightPixels;
    }

    public void b() {
        ViewTreeObserver viewTreeObserver = this.f298599o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f298599o = this.f298598n.getViewTreeObserver();
            }
            this.f298599o.removeGlobalOnLayoutListener(this);
            this.f298599o = null;
        }
        p pVar = this.f298591d;
        if (pVar != null) {
            pVar.dismiss();
        }
    }

    public void c() {
        this.f298597m = a();
        e eVar = this.f298593f;
        if (eVar != null) {
            eVar.onCreateMMMenu(this.f298594g);
        }
        if (this.f298591d != null) {
            q qVar = this.f298596i;
            if (qVar != null) {
                qVar.f298607d = this.f298594g;
                qVar.notifyDataSetChanged();
            }
            this.f298591d.getWindow().addFlags(Integer.MIN_VALUE);
            if (this.f298600p) {
                this.f298591d.getWindow().addFlags(1024);
            }
            if (this.f298601q) {
                this.f298591d.getWindow().setFlags(8, 8);
                this.f298591d.getWindow().addFlags(131200);
                this.f298591d.getWindow().getDecorView().setSystemUiVisibility(6);
            } else {
                this.f298591d.getWindow().clearFlags(8);
                this.f298591d.getWindow().clearFlags(131072);
                this.f298591d.getWindow().clearFlags(128);
                this.f298591d.getWindow().getDecorView().setSystemUiVisibility(0);
            }
            View view = this.f298598n;
            if (view != null) {
                boolean z16 = this.f298599o == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f298599o = viewTreeObserver;
                if (z16) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                }
            }
            this.f298591d.setOnDismissListener(new j(this));
            GameMenuView gameMenuView = this.f298595h;
            if (gameMenuView != null) {
                gameMenuView.setDismissListener(new k(this));
            }
            this.f298591d.show();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        p pVar = this.f298591d;
        if (pVar != null && pVar.isShowing()) {
            View view = this.f298598n;
            if (view == null || !view.isShown()) {
                b();
                return;
            }
            p pVar2 = this.f298591d;
            if (!(pVar2 != null && pVar2.isShowing()) || this.f298597m == a()) {
                return;
            }
            b();
        }
    }
}
