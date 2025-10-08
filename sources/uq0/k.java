package uq0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.s3;

/* loaded from: classes6.dex */
public final class k extends s3 {

    /* renamed from: d */
    public final oh5.g f374763d;

    /* renamed from: e */
    public final oh5.g f374764e;

    /* renamed from: f */
    public final oh5.g f374765f;

    /* renamed from: g */
    public final oh5.g f374766g;

    /* renamed from: h */
    public final oh5.g f374767h;

    /* renamed from: i */
    public boolean f374768i;

    /* renamed from: m */
    public boolean f374769m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context, R.style.wd);
        kotlin.jvm.internal.o.g(context, "context");
        this.f374763d = oh5.h.a(new g(this));
        this.f374764e = oh5.h.a(new e(this));
        this.f374765f = oh5.h.a(new f(this));
        this.f374766g = oh5.h.a(new i(this));
        this.f374767h = oh5.h.a(new h(this));
    }

    public final View b() {
        return (View) ((oh5.n) this.f374764e).getValue();
    }

    public final void d(boolean z16) {
        Context context;
        int i16;
        if (this.f374768i == z16) {
            return;
        }
        this.f374768i = z16;
        ((View) ((oh5.n) this.f374765f).getValue()).setEnabled(!this.f374768i);
        b().setEnabled(!this.f374768i);
        TextView textView = (TextView) ((oh5.n) this.f374767h).getValue();
        if (b().isEnabled()) {
            context = getContext();
            i16 = R.string.mu1;
        } else {
            context = getContext();
            i16 = R.string.mu0;
        }
        textView.setText(is4.a.r(context, i16));
    }

    public final View getContentView() {
        return (View) ((oh5.n) this.f374763d).getValue();
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        setContentView(getContentView(), new ViewGroup.LayoutParams(-1, -1));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        ((ProgressBar) ((oh5.n) this.f374766g).getValue()).setMax(100);
        b().requestFocus();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f374769m = false;
        d(false);
    }
}
