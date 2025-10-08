package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes9.dex */
public class g0 extends zh1.d0 {

    /* renamed from: a */
    public final /* synthetic */ k0 f91910a;

    public g0(k0 k0Var) {
        this.f91910a = k0Var;
    }

    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
        com.tencent.mm.game.report.l.c(a3.f181960a, 34, 3403, 0, 1, 0, this.f91910a.h2());
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        k0.g2(this.f91910a);
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        k0 k0Var = this.f91910a;
        if (k0Var.f91920n.isEmpty()) {
            return;
        }
        com.tencent.mm.game.report.l.c(a3.f181960a, 34, 3403, 2, 21, 0, k0Var.h2());
        k0Var.f91922p = true;
        Context context = a3.f181960a;
        View viewInflate = View.inflate(context, R.layout.dgt, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.qdy);
        String string = context.getString(R.string.cvi);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(R.color.adl)), string.length() - 5, string.length(), 18);
        textView.setText(spannableString);
        r1 r1Var = new r1(context);
        k0Var.f91923q = r1Var;
        r1Var.t(context.getString(R.string.brj));
        r1Var.d(viewInflate);
        r1Var.n(context.getString(R.string.cub));
        r1Var.q();
        k0Var.f91925s.alive();
        viewInflate.setOnClickListener(new h0(k0Var));
        k0Var.j2(true);
    }
}
