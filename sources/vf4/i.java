package vf4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.mm.wallet_core.model.n1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class i extends h2 {

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f381418d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f381419e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f381420f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f381421g;

    /* renamed from: h, reason: collision with root package name */
    public final List f381422h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f381423i;

    /* renamed from: m, reason: collision with root package name */
    public PayInfo f381424m;

    /* renamed from: n, reason: collision with root package name */
    public Orders f381425n;

    /* renamed from: o, reason: collision with root package name */
    public FavorPayInfo f381426o;

    /* renamed from: p, reason: collision with root package name */
    public Bankcard f381427p;

    /* renamed from: q, reason: collision with root package name */
    public int f381428q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f381429r;

    /* renamed from: s, reason: collision with root package name */
    public int f381430s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f381431t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.wallet_core.utils.m f381432u;

    /* renamed from: v, reason: collision with root package name */
    public h f381433v;

    /* renamed from: w, reason: collision with root package name */
    public final h0 f381434w;

    public i(Context context) {
        super(context, R.style.f50314wd);
        this.f381422h = new ArrayList();
        this.f381424m = new PayInfo();
        this.f381425n = new Orders();
        this.f381431t = true;
        this.f381434w = new a(this);
        this.f381423i = context;
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.d8y, null);
        this.f381418d = viewGroup;
        this.f381419e = (ImageView) viewGroup.findViewById(R.id.pop);
        this.f381420f = (ViewGroup) this.f381418d.findViewById(R.id.pom);
        this.f381421g = (TextView) this.f381418d.findViewById(R.id.por);
        ImageView imageView = this.f381419e;
        int i16 = WcPayCashierDialog.f170166y0;
        x8.q(imageView, i16, i16, i16, i16);
        this.f381419e.setOnClickListener(new d(this));
        setContentView(this.f381418d);
        setCanceledOnTouchOutside(false);
        setOnCancelListener(new b(this));
        setOnDismissListener(new c(this));
        this.f381432u = new com.tencent.mm.plugin.wallet_core.utils.m();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f381424m == null) {
            m2.s("MicroMsg.WcPayCashierBankcardDialog", "pay info is null!!", null);
            dismiss();
        }
        n1.d(7, 0);
    }
}
