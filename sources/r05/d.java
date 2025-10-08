package r05;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.appcompat.app.i0;
import androidx.lifecycle.b0;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public abstract class d extends i0 implements y {

    /* renamed from: p */
    public static d f341330p;

    /* renamed from: q */
    public static boolean f341331q;

    /* renamed from: f */
    public final Context f341332f;

    /* renamed from: g */
    public View f341333g;

    /* renamed from: h */
    public View f341334h;

    /* renamed from: i */
    public View f341335i;

    /* renamed from: m */
    public View f341336m;

    /* renamed from: n */
    public final oh5.g f341337n;

    /* renamed from: o */
    public DialogInterface.OnDismissListener f341338o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context selfContext) {
        super(selfContext, R.style.hn);
        o.g(selfContext, "selfContext");
        this.f341332f = selfContext;
        oh5.g gVarA = oh5.h.a(new c(this));
        this.f341337n = gVarA;
        ((b0) ((n) gVarA).getValue()).g(androidx.lifecycle.n.INITIALIZED);
    }

    public static final boolean A() {
        if (f341331q != oj.C()) {
            try {
                d dVar = f341330p;
                if (dVar != null) {
                    dVar.dismiss();
                }
            } catch (Exception unused) {
            }
            f341330p = null;
            return false;
        }
        d dVar2 = f341330p;
        if (dVar2 == null) {
            return false;
        }
        if (dVar2.isShowing()) {
            return true;
        }
        f341330p = null;
        return false;
    }

    public void B() {
        ((b0) ((n) this.f341337n).getValue()).g(androidx.lifecycle.n.DESTROYED);
        DialogInterface.OnDismissListener onDismissListener = this.f341338o;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        f341330p = null;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return (b0) ((n) this.f341337n).getValue();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((b0) ((n) this.f341337n).getValue()).g(androidx.lifecycle.n.CREATED);
        z();
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f341338o = onDismissListener;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        f341331q = oj.C();
        ((b0) ((n) this.f341337n).getValue()).g(androidx.lifecycle.n.RESUMED);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    public final void w() {
        if (this.f341335i != null) {
            int iC = 0;
            if (Build.VERSION.SDK_INT < 30) {
                Context context = this.f341332f;
                if (nk.f(context)) {
                    if (!(getContext().getResources().getConfiguration().orientation == 2)) {
                        iC = nk.c(context);
                    }
                }
            }
            View view = this.f341335i;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = iC;
            }
            View view2 = this.f341335i;
            if (view2 == null) {
                return;
            }
            view2.setLayoutParams(marginLayoutParams);
        }
    }

    public int x() {
        return is4.a.b(getContext(), 130);
    }

    public abstract View y();

    public void z() {
        ViewGroup.LayoutParams layoutParams;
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
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.dq);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bj8, (ViewGroup) null, false);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f341333g = viewInflate;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.df2) : null;
        this.f341334h = viewFindViewById;
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = x();
            View view = this.f341334h;
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
        }
        View view2 = this.f341334h;
        if (view2 != null) {
            view2.setOnTouchListener(new a(this));
        }
        View view3 = this.f341333g;
        this.f341336m = view3 != null ? view3.findViewById(R.id.ci6) : null;
        this.f341335i = y();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(3, R.id.df2);
        View view4 = this.f341333g;
        ViewGroup viewGroup = view4 instanceof ViewGroup ? (ViewGroup) view4 : null;
        if (viewGroup != null) {
            viewGroup.addView(this.f341335i, layoutParams2);
        }
        setCancelable(true);
        super.setOnDismissListener(new b(this));
    }
}
