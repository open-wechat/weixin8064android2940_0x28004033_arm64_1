package as0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.s3;

/* loaded from: classes6.dex */
public final class f0 extends s3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f8854d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f8855e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f8856f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f8857g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f8858h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8859i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context) {
        super(context, R.style.f50314wd);
        kotlin.jvm.internal.o.g(context, "context");
        this.f8854d = "MicroMsg.MaasProgressDialog";
        this.f8855e = oh5.h.a(new b0(this));
        this.f8856f = oh5.h.a(new c0(this));
        this.f8857g = oh5.h.a(new d0(this));
        this.f8858h = oh5.h.a(new e0(this));
    }

    public final View b() {
        Object value = ((oh5.n) this.f8856f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void d(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        ((TextView) ((oh5.n) this.f8858h).getValue()).setText(msg);
    }

    public final void e(boolean z16) {
        if (this.f8859i != z16) {
            this.f8859i = z16;
            int iH = z16 ? (getContext().getResources().getDisplayMetrics().heightPixels / 2) - nk.h(getContext()) : ((Number) ((oh5.n) this.f8857g).getValue()).intValue();
            b().setPadding(b().getPaddingLeft(), b().getPaddingTop(), b().getPaddingRight(), iH);
            m2.j(this.f8854d, "updateLoadingContainerPaddingBottom: " + this.f8859i + ',' + iH, null);
        }
        super.show();
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        setContentView((View) ((oh5.n) this.f8855e).getValue(), new ViewGroup.LayoutParams(-1, -1));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        m2.j(this.f8854d, "onCreate: " + ((Number) ((oh5.n) this.f8857g).getValue()).intValue(), null);
    }

    @Override // android.app.Dialog
    public void show() {
        e(false);
    }
}
