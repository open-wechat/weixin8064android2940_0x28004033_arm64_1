package k55;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.lk;
import java.util.Map;

/* loaded from: classes12.dex */
public class k0 {
    public final boolean A;
    public final boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public int G;
    public final Map H;
    public final int[] I;

    /* renamed from: J */
    public boolean f286464J;
    public final m0 K;
    public Menu L;
    public boolean M;
    public int N;
    public final ActionMode.Callback O;
    public int P;
    public final Runnable Q;
    public boolean R;
    public final long S;
    public final boolean T;
    public f U;
    public final Runnable V;
    public final int W;
    public float X;
    public float Y;
    public float Z;

    /* renamed from: a */
    public final s f286465a;

    /* renamed from: b */
    public b f286466b;

    /* renamed from: c */
    public b f286467c;

    /* renamed from: d */
    public d f286468d;

    /* renamed from: e */
    public m f286469e;

    /* renamed from: f */
    public final v f286470f;

    /* renamed from: g */
    public final Context f286471g;

    /* renamed from: h */
    public final TextView f286472h;

    /* renamed from: i */
    public Spannable f286473i;

    /* renamed from: j */
    public ViewTreeObserver.OnPreDrawListener f286474j;

    /* renamed from: k */
    public ViewTreeObserver.OnScrollChangedListener f286475k;

    /* renamed from: l */
    public View.OnAttachStateChangeListener f286476l;

    /* renamed from: m */
    public View.OnLayoutChangeListener f286477m;

    /* renamed from: n */
    public TextWatcher f286478n;

    /* renamed from: o */
    public View.OnLongClickListener f286479o;

    /* renamed from: p */
    public View.OnTouchListener f286480p;

    /* renamed from: q */
    public View.OnFocusChangeListener f286481q;

    /* renamed from: r */
    public View.OnClickListener f286482r;

    /* renamed from: s */
    public u f286483s;

    /* renamed from: t */
    public final int f286484t;

    /* renamed from: u */
    public final int f286485u;

    /* renamed from: v */
    public final int f286486v;

    /* renamed from: w */
    public boolean f286487w;

    /* renamed from: x */
    public boolean f286488x;

    /* renamed from: y */
    public final int f286489y;

    /* renamed from: z */
    public final boolean f286490z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k0(k55.s r17) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.k0.<init>(k55.s):void");
    }

    public void a() {
        l();
        boolean z16 = this.f286488x;
        TextView textView = this.f286472h;
        if (!z16) {
            Selection.setSelection(textView.getEditableText(), textView.getSelectionEnd());
        }
        k();
        textView.setCursorVisible(true);
    }

    public final void b() {
        TextWatcher textWatcher = this.f286478n;
        TextView textView = this.f286472h;
        textView.removeTextChangedListener(textWatcher);
        textView.removeOnAttachStateChangeListener(this.f286476l);
        textView.removeOnLayoutChangeListener(this.f286477m);
        textView.getViewTreeObserver().removeOnScrollChangedListener(this.f286475k);
        textView.getViewTreeObserver().removeOnPreDrawListener(this.f286474j);
        l();
        k();
        this.f286466b = null;
        this.f286467c = null;
        this.f286469e = null;
    }

    public void c(b bVar) {
        if (bVar != null) {
            bVar.f286407f.dismiss();
        }
    }

    public final void d() {
        PopupWindow popupWindow;
        d dVar = this.f286468d;
        if (dVar == null || (popupWindow = dVar.f286423e) == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public void e(m mVar) {
        if (mVar != null) {
            mVar.f286497b.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int f() {
        m mVar = this.f286469e;
        ?? IsShowing = mVar == null ? 0 : mVar.f286497b.isShowing();
        int i16 = b.f286404u;
        b bVar = this.f286466b;
        if (bVar == null ? false : bVar.f286407f.isShowing()) {
            IsShowing = (IsShowing == true ? 1 : 0) | 2;
        }
        b bVar2 = this.f286467c;
        if (bVar2 == null ? false : bVar2.f286407f.isShowing()) {
            IsShowing = (IsShowing == true ? 1 : 0) | 4;
        }
        int i17 = d.A;
        d dVar = this.f286468d;
        return dVar != null ? dVar.getMWindow().isShowing() : false ? IsShowing | 8 : IsShowing;
    }

    public final m g() {
        m mVar = this.f286469e;
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this, this.f286471g);
        this.f286469e = mVar2;
        return mVar2;
    }

    public Runnable h() {
        return this.Q;
    }

    public final void i(boolean z16) {
        Context context = this.f286471g;
        if (context.getResources().getConfiguration().orientation != 1) {
            a();
            return;
        }
        if (this.R) {
            return;
        }
        if (!z16) {
            a();
            return;
        }
        if (this.f286468d == null) {
            this.f286468d = new d(this, context);
        }
        b bVar = this.f286466b;
        if (bVar != null) {
            bVar.f286407f.dismiss();
        }
        b bVar2 = this.f286467c;
        if (bVar2 != null) {
            bVar2.f286407f.dismiss();
        }
        TextView textView = this.f286472h;
        int selectionStart = textView.getSelectionStart();
        if (this.f286488x && this.P == selectionStart) {
            q(this.E, this.F, false);
            this.P = selectionStart;
        } else {
            a();
        }
        textView.setCursorVisible(true);
        this.P = selectionStart;
        o(this.f286468d);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            r4 = this;
            boolean r0 = r4.A
            if (r0 != 0) goto L5
            return
        L5:
            int r0 = r4.f()
            boolean r1 = r4.f286487w
            if (r1 != 0) goto L58
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L13
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            if (r3 == 0) goto L58
            k55.d r3 = r4.f286468d
            if (r3 == 0) goto L20
            boolean r3 = r3.f286433r
            if (r3 != r2) goto L20
            r3 = r2
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 != 0) goto L3d
            k55.b r3 = r4.f286466b
            if (r3 == 0) goto L2d
            boolean r3 = r3.f286413o
            if (r3 != r2) goto L2d
            r3 = r2
            goto L2e
        L2d:
            r3 = r1
        L2e:
            if (r3 != 0) goto L3d
            k55.b r3 = r4.f286467c
            if (r3 == 0) goto L3a
            boolean r3 = r3.f286413o
            if (r3 != r2) goto L3a
            r3 = r2
            goto L3b
        L3a:
            r3 = r1
        L3b:
            if (r3 == 0) goto L3e
        L3d:
            r1 = r2
        L3e:
            if (r1 != 0) goto L58
            r4.N = r0
            r4.f286487w = r2
            k55.m r0 = r4.g()
            r4.e(r0)
            k55.b r0 = r4.f286466b
            r4.c(r0)
            k55.b r0 = r4.f286467c
            r4.c(r0)
            r4.d()
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.k0.j():void");
    }

    public void k() {
        this.f286488x = true;
        c(this.f286466b);
        c(this.f286467c);
        e(this.f286469e);
        d();
    }

    public void l() {
        this.f286470f.f286522c = null;
    }

    public void m(int i16, int i17) {
        int i18;
        TextView textView = this.f286472h;
        v vVar = this.f286470f;
        if (i16 != -1) {
            vVar.f286520a = i16;
        }
        if (i17 != -1) {
            vVar.f286521b = i17;
        }
        int i19 = vVar.f286520a;
        int i26 = vVar.f286521b;
        if (i19 > i26) {
            vVar.f286520a = i26;
            vVar.f286521b = i19;
        }
        Spannable spannable = this.f286473i;
        if (spannable != null) {
            try {
                int length = textView.getText().length();
                int i27 = vVar.f286520a;
                if (i27 <= length && (i18 = vVar.f286521b) <= length) {
                    vVar.f286522c = spannable.subSequence(i27, i18).toString();
                    textView.setHighlightColor(this.f286484t);
                    Selection.setSelection(spannable, vVar.f286520a, vVar.f286521b);
                }
            } catch (Throwable th6) {
                kk.d("SelectableEditTextHelper", th6, "select err", new Object[0]);
            }
        }
    }

    public void n(b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            Layout layout = this.f286472h.getLayout();
            boolean z16 = bVar.f286406e;
            v vVar = this.f286470f;
            int i16 = z16 ? vVar.f286520a : vVar.f286521b;
            bVar.b((int) layout.getPrimaryHorizontal(i16), layout.getLineBottom(layout.getLineForOffset(i16)));
        } catch (Throwable th6) {
            kk.b("SelectableEditTextHelper", "show cursor err\uff1a%s", Log.getStackTraceString(th6));
        }
    }

    public final void o(d dVar) {
        TextView textView = this.f286472h;
        try {
            int selectionStart = textView.getSelectionStart();
            Layout layout = textView.getLayout();
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(selectionStart);
            int lineBottom = layout.getLineBottom(layout.getLineForOffset(selectionStart));
            if (dVar != null) {
                TextView textView2 = dVar.f286422d.f286472h;
                int[] iArr = dVar.f286436u;
                textView2.getLocationInWindow(iArr);
                int extraX = primaryHorizontal + 0 + dVar.getExtraX();
                int extraY = lineBottom + dVar.getExtraY();
                int i16 = iArr[1];
                if (extraY >= i16 && extraY <= ((i16 + textView2.getHeight()) - textView2.getPaddingBottom()) + lk.a(dVar.getContext(), 5)) {
                    dVar.a(extraX, extraY);
                }
            }
            Runnable runnable = this.V;
            textView.removeCallbacks(runnable);
            textView.postDelayed(runnable, this.S);
        } catch (Throwable th6) {
            kk.d("SelectableEditTextHelper", th6, "showInsertionHandle err", new Object[0]);
        }
    }

    public void p(m mVar) {
        if (mVar != null) {
            try {
                mVar.a();
            } catch (Throwable th6) {
                kk.b("SelectableEditTextHelper", "show oper err\uff1a%s", Log.getStackTraceString(th6));
            }
        }
    }

    public void q(int i16, int i17, boolean z16) {
        int offsetToRightOf;
        TextView textView = this.f286472h;
        if (textView.getLayout() == null || textView.getWidth() == 0) {
            return;
        }
        if (this.f286466b == null) {
            this.f286466b = new b(this, true);
        }
        if (this.f286467c == null) {
            this.f286467c = new b(this, false);
        }
        int offsetForPosition = textView.getOffsetForPosition(i16, i17);
        if (!z16) {
            offsetForPosition = textView.getSelectionStart();
        }
        try {
            offsetToRightOf = textView.getLayout().getOffsetToRightOf(offsetForPosition);
        } catch (Throwable unused) {
            offsetToRightOf = offsetForPosition + 1;
        }
        if (textView.getText() instanceof Spannable) {
            CharSequence text = textView.getText();
            kotlin.jvm.internal.o.e(text, "null cannot be cast to non-null type android.text.Spannable");
            this.f286473i = (Spannable) text;
        }
        if (this.f286473i == null) {
            return;
        }
        boolean z17 = offsetForPosition < textView.getText().length() && z16;
        if (z17) {
            textView.setCursorVisible(false);
        } else {
            offsetToRightOf = offsetForPosition;
        }
        if (!this.f286488x) {
            v vVar = this.f286470f;
            if (vVar.f286520a == offsetForPosition && vVar.f286521b == offsetToRightOf) {
                return;
            }
        }
        k();
        l();
        this.f286488x = false;
        m(offsetForPosition, offsetToRightOf);
        if (z17) {
            n(this.f286466b);
            n(this.f286467c);
            d();
        }
        p(g());
    }

    public final void r(int i16) {
        if ((i16 & 1) > 0) {
            p(g());
        }
        if ((i16 & 2) > 0) {
            n(this.f286466b);
        }
        if ((i16 & 4) > 0) {
            n(this.f286467c);
        }
        if ((i16 & 8) > 0) {
            o(this.f286468d);
        }
    }
}
