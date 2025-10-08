package ef4;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f221050a;

    /* renamed from: b, reason: collision with root package name */
    public final r0 f221051b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.o3 f221052c;

    /* renamed from: d, reason: collision with root package name */
    public Button f221053d;

    /* renamed from: e, reason: collision with root package name */
    public WalletTextView f221054e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f221055f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f221056g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.ui.tools.z3 f221057h;

    public p0(Context context, r0 parameter) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f221050a = context;
        this.f221051b = parameter;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 0, true, parameter.f221073b);
        this.f221052c = o3Var;
        View viewInflate = View.inflate(context, R.layout.f45597d62, null);
        View viewFindViewById = viewInflate.findViewById(R.id.pkl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221053d = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f40438c13);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f221054e = (WalletTextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.hdd);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f221055f = (WalletFormView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.hdu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f221056g = (TextView) viewFindViewById4;
        WalletFormView walletFormView = this.f221055f;
        if (walletFormView == null) {
            kotlin.jvm.internal.o.o("inputArea");
            throw null;
        }
        walletFormView.setmContentAbnormalMoneyCheck(true);
        Button button = this.f221053d;
        if (button == null) {
            kotlin.jvm.internal.o.o("confirmButton");
            throw null;
        }
        button.setEnabled(false);
        if (parameter.f221073b) {
            int color = context.getResources().getColor(R.color.BW_100_Alpha_0_8);
            int color2 = context.getResources().getColor(R.color.BW_100_Alpha_0_3);
            ((WeImageView) viewInflate.findViewById(R.id.aa8)).setIconColor(color);
            ((TextView) viewInflate.findViewById(R.id.obc)).setTextColor(color);
            ((TextView) viewInflate.findViewById(R.id.dim)).setTextColor(color2);
            ((WeImageView) viewInflate.findViewById(R.id.pk_)).setIconColor(color2);
            ((WalletTextView) viewInflate.findViewById(R.id.f43810pf5)).setTextColor(color);
            ((LinearLayout) viewInflate.findViewById(R.id.f42345jq3)).setBackgroundResource(R.drawable.baj);
            WalletFormView walletFormView2 = this.f221055f;
            if (walletFormView2 == null) {
                kotlin.jvm.internal.o.o("inputArea");
                throw null;
            }
            walletFormView2.setContentTextColor(color);
            WalletTextView walletTextView = this.f221054e;
            if (walletTextView == null) {
                kotlin.jvm.internal.o.o("coinAmount");
                throw null;
            }
            walletTextView.setTextColor(color2);
            Button button2 = this.f221053d;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("confirmButton");
                throw null;
            }
            button2.setTextColor(context.getResources().getColor(R.color.f35674in));
            Button button3 = this.f221053d;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("confirmButton");
                throw null;
            }
            button3.setBackgroundResource(R.drawable.f37862jm);
        }
        ((WeImageView) viewInflate.findViewById(R.id.aa8)).setOnClickListener(new l0(this));
        WalletFormView walletFormView3 = this.f221055f;
        if (walletFormView3 == null) {
            kotlin.jvm.internal.o.o("inputArea");
            throw null;
        }
        walletFormView3.b(new m0(this));
        Button button4 = this.f221053d;
        if (button4 == null) {
            kotlin.jvm.internal.o.o("confirmButton");
            throw null;
        }
        button4.setOnClickListener(new n0(this));
        o3Var.k(viewInflate, 0, 0);
        o3Var.y(48);
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
        z3Var.f197543b = new g0(this);
        this.f221057h = z3Var;
    }

    public final void a() {
        WalletFormView walletFormView = this.f221055f;
        if (walletFormView == null) {
            kotlin.jvm.internal.o.o("inputArea");
            throw null;
        }
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.clearFocus();
            ((InputMethodManager) walletFormView.getContext().getSystemService("input_method")).hideSoftInputFromWindow(walletFormView.f200804h.getWindowToken(), 0);
        }
        this.f221057h.d();
        this.f221052c.z();
    }
}
