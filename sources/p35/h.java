package p35;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.j1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.zoomimage.ZoomImageView;
import com.tencent.mm.zoomimage.subsampling.internal.m0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import oh5.f0;
import oh5.n;
import p35.h;
import va5.k;

/* loaded from: classes6.dex */
public final class h extends i1 {

    /* renamed from: h2 */
    public i f324113h2;

    /* renamed from: i2 */
    public boolean f324114i2;

    /* renamed from: j2 */
    public int f324115j2;

    /* renamed from: k2 */
    public String f324116k2;

    /* renamed from: l2 */
    public boolean f324117l2;

    /* renamed from: m2 */
    public Integer f324118m2;

    /* renamed from: n2 */
    public Context f324119n2;

    /* renamed from: o2 */
    public j f324120o2;

    /* renamed from: p2 */
    public View f324121p2;

    /* renamed from: q2 */
    public ViewTreeObserver f324122q2;

    /* renamed from: r2 */
    public View f324123r2;

    /* renamed from: s2 */
    public View f324124s2;

    /* renamed from: t2 */
    public FrameLayout f324125t2;

    /* renamed from: u2 */
    public WeButton f324126u2;

    /* renamed from: v2 */
    public ZoomImageView f324127v2;

    /* renamed from: w2 */
    public final oh5.g f324128w2;

    /* renamed from: x2 */
    public String f324129x2;

    /* renamed from: y2 */
    public r3 f324130y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, int i16, boolean z16, j1 initConfig, j jVar) {
        float f16;
        int i17;
        f0 f0Var;
        super(context, i16, z16, initConfig);
        o.g(context, "context");
        o.g(initConfig, "initConfig");
        this.f324117l2 = true;
        oh5.g gVarA = oh5.h.a(new d(this));
        this.f324128w2 = gVarA;
        this.f324119n2 = context;
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            o.f(decorView, "getDecorView(...)");
            this.f324121p2 = decorView.findViewById(R.id.content);
        }
        this.f324113h2 = new i(context);
        View viewInflate = ad.b(context).inflate(com.tencent.mm.R.layout.e_i, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        this.f324123r2 = viewInflate;
        View viewFindViewById = viewInflate.findViewById(com.tencent.mm.R.id.sh4);
        o.f(viewFindViewById, "findViewById(...)");
        this.f324125t2 = (FrameLayout) viewFindViewById;
        View view = this.f324123r2;
        if (view == null) {
            o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(com.tencent.mm.R.id.ntc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f324126u2 = (WeButton) viewFindViewById2;
        View view2 = this.f324123r2;
        if (view2 == null) {
            o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(com.tencent.mm.R.id.h_z);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f324127v2 = (ZoomImageView) viewFindViewById3;
        i iVar = this.f324113h2;
        if (iVar == null) {
            o.o("containerDialog");
            throw null;
        }
        iVar.setOnDismissListener(new b(this));
        ZoomImageView zoomImageView = this.f324127v2;
        if (zoomImageView == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView.setScrollBar(null);
        ZoomImageView zoomImageView2 = this.f324127v2;
        if (zoomImageView2 == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView2.setRoundCornerRadius(is4.a.h(context, com.tencent.mm.R.dimen.bl));
        ZoomImageView zoomImageView3 = this.f324127v2;
        if (zoomImageView3 == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView3.setStrokeColor(context.getColor(com.tencent.mm.R.color.FG_3));
        ZoomImageView zoomImageView4 = this.f324127v2;
        if (zoomImageView4 == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView4.setStrokeWidth(is4.a.a(context, 0.5f));
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context2 = this.f324119n2;
        if (context2 == null) {
            o.o("mContext");
            throw null;
        }
        Object systemService = context2.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        if (h()) {
            f16 = displayMetrics.heightPixels;
            i17 = displayMetrics.widthPixels;
        } else {
            f16 = displayMetrics.widthPixels;
            i17 = displayMetrics.heightPixels;
        }
        float f17 = f16 / i17;
        ZoomImageView zoomImageView5 = this.f324127v2;
        if (zoomImageView5 == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView5.getZoomable().f(new a(f17 / 1.5f));
        this.f324114i2 = h();
        if (jVar != null) {
            this.f324120o2 = jVar;
            if (((String) ((n) gVarA).getValue()) != null) {
                x();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                v();
            }
            WeButton weButton = this.f324126u2;
            if (weButton == null) {
                o.o("switchBtn");
                throw null;
            }
            weButton.setVisibility(jVar.e());
            String strB = jVar.b();
            if (strB != null) {
                WeButton weButton2 = this.f324126u2;
                if (weButton2 == null) {
                    o.o("switchBtn");
                    throw null;
                }
                weButton2.setText(strB);
            }
            WeButton weButton3 = this.f324126u2;
            if (weButton3 == null) {
                o.o("switchBtn");
                throw null;
            }
            weButton3.setOnClickListener(new c(this));
        }
        View viewC = c();
        o.f(viewC, "getView(...)");
        View view3 = this.f324124s2;
        if (view3 != null) {
            FrameLayout frameLayout = this.f324125t2;
            if (frameLayout == null) {
                o.o("bottomSheetContainer");
                throw null;
            }
            frameLayout.removeView(view3);
        }
        this.f324124s2 = viewC;
        FrameLayout frameLayout2 = this.f324125t2;
        if (frameLayout2 == null) {
            o.o("bottomSheetContainer");
            throw null;
        }
        frameLayout2.addView(viewC);
        i iVar2 = this.f324113h2;
        if (iVar2 == null) {
            o.o("containerDialog");
            throw null;
        }
        View view4 = this.f324123r2;
        if (view4 != null) {
            iVar2.setContentView(view4);
        } else {
            o.o("rootView");
            throw null;
        }
    }

    public final boolean h() {
        i iVar = this.f324113h2;
        if (iVar != null) {
            return iVar.z();
        }
        o.o("containerDialog");
        throw null;
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public boolean i() {
        i iVar = this.f324113h2;
        if (iVar != null) {
            return iVar.isShowing();
        }
        o.o("containerDialog");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0024, code lost:
    
        if ((r0 != null && r0.getVisibility() == 0) == false) goto L64;
     */
    @Override // com.tencent.mm.ui.widget.dialog.i1, android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGlobalLayout() {
        /*
            r3 = this;
            boolean r0 = r3.i()
            if (r0 != 0) goto L7
            return
        L7:
            android.view.View r0 = r3.f324121p2
            if (r0 == 0) goto L47
            boolean r0 = r0.isShown()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L15
            r0 = r1
            goto L16
        L15:
            r0 = r2
        L16:
            if (r0 == 0) goto L27
            android.view.View r0 = r3.f324121p2
            if (r0 == 0) goto L23
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L23
            goto L24
        L23:
            r1 = r2
        L24:
            if (r1 != 0) goto L27
            goto L47
        L27:
            boolean r0 = r3.f324114i2
            boolean r1 = r3.h()
            if (r0 != r1) goto L43
            int r0 = r3.f324115j2
            p35.i r1 = r3.f324113h2
            if (r1 == 0) goto L3c
            int r1 = r1.x()
            if (r0 == r1) goto L4a
            goto L43
        L3c:
            java.lang.String r0 = "containerDialog"
            kotlin.jvm.internal.o.o(r0)
            r0 = 0
            throw r0
        L43:
            r3.t()
            goto L4a
        L47:
            r3.t()
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p35.h.onGlobalLayout():void");
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public void t() {
        f0 f0Var;
        m2.j("MicroMsg.MMImageBottomSheet", "tryHide", null);
        Context context = this.f324119n2;
        if (context == null) {
            o.o("mContext");
            throw null;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            m2.j("MicroMsg.MMImageBottomSheet", "tryShow, unlock orientation", null);
            Integer num = this.f324118m2;
            activity.setRequestedOrientation(num != null ? num.intValue() : -1);
            this.f324118m2 = null;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                i iVar = this.f324113h2;
                if (iVar == null) {
                    o.o("containerDialog");
                    throw null;
                }
                iVar.dismiss();
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            i iVar2 = this.f324113h2;
            if (iVar2 != null) {
                iVar2.dismiss();
            } else {
                o.o("containerDialog");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.i1
    public void u() {
        androidx.lifecycle.o lifecycle;
        m2.j("MicroMsg.MMImageBottomSheet", "tryShow", null);
        Context context = this.f324119n2;
        if (context == null) {
            o.o("mContext");
            throw null;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            m2.j("MicroMsg.MMImageBottomSheet", "tryShow, lock orientation", null);
            this.f324118m2 = Integer.valueOf(activity.getRequestedOrientation());
            activity.setRequestedOrientation(14);
        }
        super.u();
        this.f324114i2 = h();
        i iVar = this.f324113h2;
        if (iVar == null) {
            o.o("containerDialog");
            throw null;
        }
        this.f324115j2 = iVar.x();
        View view = this.f324121p2;
        if (view != null) {
            boolean z16 = this.f324122q2 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f324122q2 = viewTreeObserver;
            if (z16) {
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                }
                Object obj = this.f324119n2;
                if (obj == null) {
                    o.o("mContext");
                    throw null;
                }
                y yVar = obj instanceof y ? (y) obj : null;
                if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
                    lifecycle.a(new v() { // from class: com.tencent.mm.ui.screenshot.MMImageBottomSheet$tryShow$2$1
                        @Override // androidx.lifecycle.v
                        public void onStateChanged(y source, m event) {
                            o.g(source, "source");
                            o.g(event, "event");
                            if (event != m.ON_DESTROY) {
                                return;
                            }
                            h hVar = this.f196592d;
                            ViewTreeObserver viewTreeObserver2 = hVar.f324122q2;
                            if (viewTreeObserver2 != null) {
                                if (!viewTreeObserver2.isAlive()) {
                                    View view2 = hVar.f324121p2;
                                    viewTreeObserver2 = view2 != null ? view2.getViewTreeObserver() : null;
                                }
                                if (viewTreeObserver2 != null) {
                                    viewTreeObserver2.removeGlobalOnLayoutListener(hVar);
                                }
                                hVar.f324122q2 = null;
                            }
                            source.getLifecycle().c(this);
                        }
                    });
                }
            }
        }
        Context context2 = this.f324119n2;
        if (context2 == null) {
            o.o("mContext");
            throw null;
        }
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if ((activity2 == null || activity2.isFinishing()) ? false : true) {
            i iVar2 = this.f324113h2;
            if (iVar2 != null) {
                iVar2.show();
            } else {
                o.o("containerDialog");
                throw null;
            }
        }
    }

    public final void v() {
        m2.j("MicroMsg.MMImageBottomSheet", "setGenImg", null);
        String str = this.f324129x2;
        if (str != null) {
            w(str);
            WeButton weButton = this.f324126u2;
            if (weButton == null) {
                o.o("switchBtn");
                throw null;
            }
            Context context = this.f324119n2;
            if (context == null) {
                o.o("mContext");
                throw null;
            }
            weButton.setText(context.getString(com.tencent.mm.R.string.o4p));
            this.f324117l2 = false;
            return;
        }
        m2.j("MicroMsg.MMImageBottomSheet", "setGenImg, genImg not exist, try fetch", null);
        Context context2 = this.f324119n2;
        if (context2 == null) {
            o.o("mContext");
            throw null;
        }
        r3 r3VarG = r3.g(context2, null, false, 3, e.f324106d);
        TextView textView = r3VarG.f198595d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f324130y2 = r3VarG;
        l.d(y0.b(), null, null, new g(this, null), 3, null);
    }

    public final void w(String path) {
        o.g(path, "path");
        this.f324116k2 = path;
        m2.j("MicroMsg.MMImageBottomSheet", "setImage, originScreenshotPath: ".concat(path), null);
        Bitmap bitmapG = x.G(path);
        ZoomImageView zoomImageView = this.f324127v2;
        if (zoomImageView == null) {
            o.o("imageView");
            throw null;
        }
        zoomImageView.setImageBitmap(bitmapG);
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z16 = true;
        options.inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(path, options);
        if (bitmapD != null) {
            bitmapD.recycle();
        }
        va5.b bVar = new va5.b(path);
        va5.c cVar = new va5.c(wa5.h.a(options.outWidth, options.outHeight), "image/jpeg", null);
        ZoomImageView zoomImageView2 = this.f324127v2;
        if (zoomImageView2 == null) {
            o.o("imageView");
            throw null;
        }
        m0 m0Var = zoomImageView2.getSubsampling().f433476c;
        m0Var.getClass();
        k kVar = new k(new va5.e(bVar), cVar);
        wa5.b.d();
        if (o.b(m0Var.f201629o, kVar)) {
            z16 = false;
        } else {
            m0Var.f201616b.a(new com.tencent.mm.zoomimage.subsampling.internal.f0(m0Var, kVar));
            m0Var.b("setImage");
            m0Var.c("setImage");
            m0Var.f201629o = kVar;
            if (m0Var.f201620f != null) {
                m0Var.f("setImage");
            }
        }
        m2.j("MicroMsg.MMImageBottomSheet", "setSubsamplingImage: " + z16, null);
        ZoomImageView zoomImageView3 = this.f324127v2;
        if (zoomImageView3 == null) {
            o.o("imageView");
            throw null;
        }
        bb5.g zoomable = zoomImageView3.getZoomable();
        ZoomImageView zoomImageView4 = this.f324127v2;
        if (zoomImageView4 != null) {
            zoomable.d(zoomImageView4.canScrollVertically(-1) ? db5.a.f209838b : db5.a.f209841e);
        } else {
            o.o("imageView");
            throw null;
        }
    }

    public final void x() {
        m2.j("MicroMsg.MMImageBottomSheet", "setOriImg", null);
        WeButton weButton = this.f324126u2;
        if (weButton == null) {
            o.o("switchBtn");
            throw null;
        }
        j jVar = this.f324120o2;
        weButton.setText(jVar != null ? jVar.b() : null);
        String str = (String) ((n) this.f324128w2).getValue();
        if (str != null) {
            w(str);
        }
        this.f324117l2 = true;
    }
}
