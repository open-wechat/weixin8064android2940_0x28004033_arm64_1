package qk3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.i0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.xweb.z0;
import i80.r;
import i80.s;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.k;
import rd5.t0;
import vm2.m;
import wq4.am;
import xb0.r3;
import xb0.v3;
import yb0.b3;
import yb0.d3;
import yb0.g2;
import yb0.m2;

/* loaded from: classes6.dex */
public final class h extends i0 implements pj1.d {

    /* renamed from: f */
    public am f337770f;

    /* renamed from: g */
    public Context f337771g;

    /* renamed from: h */
    public m2 f337772h;

    /* renamed from: i */
    public final f f337773i;

    /* renamed from: m */
    public View f337774m;

    /* renamed from: n */
    public Button f337775n;

    /* renamed from: o */
    public TextView f337776o;

    /* renamed from: p */
    public WeImageView f337777p;

    /* renamed from: q */
    public TextView f337778q;

    /* renamed from: r */
    public FrameLayout f337779r;

    /* renamed from: s */
    public FrameLayout f337780s;

    /* renamed from: t */
    public BoxWebView f337781t;

    /* renamed from: u */
    public s f337782u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, am homeContext, s sVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, R.style.dr);
        o.g(context, "context");
        o.g(homeContext, "homeContext");
        g gVar = new g(this);
        this.f337773i = new f(this);
        d3 d3Var = (d3) n0.c(d3.class);
        pk3.f fVar = pk3.f.f327994b;
        ((v3) d3Var).getClass();
        ArrayList arrayList = (ArrayList) gj4.d3.f247365b;
        if (!arrayList.contains(fVar)) {
            arrayList.add(fVar);
            arrayList.size();
        }
        this.f337771g = context;
        this.f337770f = homeContext;
        this.f337782u = sVar;
        Context context2 = this.f337771g;
        if (context2 == null) {
            o.o("mContext");
            throw null;
        }
        BoxWebView boxWebView = new BoxWebView(context2);
        this.f337781t = boxWebView;
        boxWebView.U0(null, null);
        if (oj.C()) {
            BoxWebView boxWebView2 = this.f337781t;
            z0 settings = boxWebView2 != null ? boxWebView2.getSettings() : null;
            if (settings != null) {
                settings.B(2);
            }
            BoxWebView boxWebView3 = this.f337781t;
            if (boxWebView3 != null) {
                boxWebView3.setBackgroundColor(0);
            }
            BoxWebView boxWebView4 = this.f337781t;
            Drawable background = boxWebView4 != null ? boxWebView4.getBackground() : null;
            if (background != null) {
                background.setAlpha(0);
            }
        }
        FrameLayout frameLayout = this.f337780s;
        if (frameLayout != null) {
            frameLayout.addView(this.f337781t);
        }
        setCancelable(true);
        b3 b3Var = (b3) n0.c(b3.class);
        BoxWebView boxWebView5 = this.f337781t;
        o.d(boxWebView5);
        m2 m2VarDa = ((r3) b3Var).da(boxWebView5, new g2(null, true, false, false, true, 0, false, 105, null), fVar);
        this.f337772h = m2VarDa;
        ((q0) m2VarDa).E(gVar);
        m2 m2Var = this.f337772h;
        if (m2Var != null) {
            ((q0) m2Var).q0();
        }
        ((t0) t0.f344539d).B(new e(this));
    }

    @Override // androidx.appcompat.app.i0, pj1.d
    public Context I() {
        Context context = this.f337771g;
        if (context != null) {
            return context;
        }
        o.o("mContext");
        throw null;
    }

    @Override // pj1.d
    public BoxWebView J() {
        return this.f337781t;
    }

    @Override // pj1.d
    public void K() {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // pj1.d
    public qj1.g L() {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // pj1.d
    public qj1.f M() {
        throw new k("An operation is not implemented: Not yet implemented");
    }

    @Override // android.app.Dialog, android.content.DialogInterface, pj1.d
    public void dismiss() {
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && appCompatActivity.isDestroyed()) {
            return;
        }
        if (appCompatActivity != null && appCompatActivity.isFinishing()) {
            return;
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        TextPaint paint;
        FrameLayout frameLayout;
        Button button;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        r[] rVarArr = r.f268225d;
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.dq);
        }
        v(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ck3, (ViewGroup) null, false);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f337774m = viewInflate;
        if (viewInflate != null) {
        }
        View view = this.f337774m;
        this.f337780s = view != null ? (FrameLayout) view.findViewById(R.id.pi0) : null;
        View view2 = this.f337774m;
        this.f337779r = view2 != null ? (FrameLayout) view2.findViewById(R.id.gxo) : null;
        View view3 = this.f337774m;
        this.f337775n = view3 != null ? (Button) view3.findViewById(R.id.e2o) : null;
        View view4 = this.f337774m;
        this.f337776o = view4 != null ? (TextView) view4.findViewById(R.id.cz6) : null;
        View view5 = this.f337774m;
        this.f337777p = view5 != null ? (WeImageView) view5.findViewById(R.id.llx) : null;
        View view6 = this.f337774m;
        this.f337778q = view6 != null ? (TextView) view6.findViewById(R.id.czu) : null;
        TextView textView = this.f337776o;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f337776o;
        if (textView2 != null) {
            textView2.setOnClickListener(new a(this));
        }
        WeImageView weImageView = this.f337777p;
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        WeImageView weImageView2 = this.f337777p;
        if (weImageView2 != null) {
            weImageView2.setOnClickListener(new b(this));
        }
        WeImageView weImageView3 = this.f337777p;
        if (weImageView3 != null) {
            weImageView3.post(new c(weImageView3));
        }
        FrameLayout frameLayout2 = this.f337780s;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.f337781t);
        }
        setOnDismissListener(new d(this));
        setCancelable(true);
        s sVar = this.f337782u;
        if (sVar != null) {
            m mVar = ((vm2.e) sVar).f384646a;
            String string = mVar.f384639d.getResources().getString(R.string.evr);
            o.f(string, "getString(...)");
            if (string.length() == 0) {
                TextView textView3 = this.f337778q;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else {
                TextView textView4 = this.f337778q;
                if (textView4 != null && (paint = textView4.getPaint()) != null) {
                    oj.o0(paint, 0.8f);
                }
                TextView textView5 = this.f337778q;
                if (textView5 != null) {
                    textView5.setText(string);
                }
                TextView textView6 = this.f337778q;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            }
            AppCompatActivity appCompatActivity = mVar.f384639d;
            String string2 = appCompatActivity.getResources().getString(R.string.v5);
            o.f(string2, "getString(...)");
            if (!(string2.length() == 0) && (button = this.f337775n) != null) {
                button.setText(string2);
            }
            mVar.f384660o = ad.b(appCompatActivity).inflate(R.layout.b2_, (ViewGroup) null, false);
            m.l(mVar);
            View view7 = mVar.f384660o;
            if (view7 == null || (frameLayout = this.f337779r) == null) {
                return;
            }
            frameLayout.addView(view7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002e A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:26:0x000d, B:28:0x0015, B:30:0x0026, B:31:0x002e), top: B:37:0x000d }] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            r4 = this;
            android.view.Window r0 = r4.getWindow()
            if (r0 == 0) goto Lb
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r1)
        Lb:
            java.lang.String r0 = "MicroMsg.SelectTextDialog"
            android.content.Context r1 = r4.getContext()     // Catch: java.lang.Exception -> L32
            boolean r1 = r1 instanceof android.app.Activity     // Catch: java.lang.Exception -> L32
            if (r1 == 0) goto L2e
            android.content.Context r1 = r4.getContext()     // Catch: java.lang.Exception -> L32
            java.lang.String r2 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r1, r2)     // Catch: java.lang.Exception -> L32
            android.app.Activity r1 = (android.app.Activity) r1     // Catch: java.lang.Exception -> L32
            boolean r1 = r1.isFinishing()     // Catch: java.lang.Exception -> L32
            if (r1 == 0) goto L2e
            java.lang.String r1 = "realShowDialog ui is finishing and ignore"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)     // Catch: java.lang.Exception -> L32
            goto L3c
        L2e:
            super.show()     // Catch: java.lang.Exception -> L32
            goto L3c
        L32:
            r1 = move-exception
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "realShowDialog exception"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r3, r2)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qk3.h.show():void");
    }
}
