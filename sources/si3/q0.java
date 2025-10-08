package si3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.s3;

/* loaded from: classes3.dex */
public final class q0 extends s3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f356621d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f356622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(Context context) {
        super(context, R.style.f50314wd);
        kotlin.jvm.internal.o.g(context, "context");
        this.f356621d = oh5.h.a(new o0(this));
        this.f356622e = oh5.h.a(new p0(this));
    }

    public final void b(String str) {
        boolean z16 = str == null || str.length() == 0;
        oh5.g gVar = this.f356622e;
        if (z16) {
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(8);
        } else {
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
            ((TextView) ((oh5.n) gVar).getValue()).setText(str);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        setContentView((View) ((oh5.n) this.f356621d).getValue(), new ViewGroup.LayoutParams(-1, -1));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
