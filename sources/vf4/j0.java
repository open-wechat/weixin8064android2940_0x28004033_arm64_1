package vf4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.h2;

/* loaded from: classes4.dex */
public class j0 extends h2 {

    /* renamed from: d, reason: collision with root package name */
    public View f381437d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f381438e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f381439f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f381440g;

    public j0(Context context) {
        super(context, R.style.f50314wd);
        View viewInflate = View.inflate(getContext(), R.layout.f45623d93, null);
        this.f381437d = viewInflate;
        this.f381439f = (ImageView) viewInflate.findViewById(R.id.ppa);
        this.f381440g = (ViewGroup) this.f381437d.findViewById(R.id.ppb);
        this.f381438e = (TextView) this.f381437d.findViewById(R.id.pgk);
        ImageView imageView = this.f381439f;
        int i16 = WcPayCashierDialog.f170166y0;
        x8.q(imageView, i16, i16, i16, i16);
        this.f381439f.setOnClickListener(new i0(this));
        setContentView(this.f381437d);
        setCanceledOnTouchOutside(false);
    }
}
