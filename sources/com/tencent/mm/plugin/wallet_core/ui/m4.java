package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaxListView;

/* loaded from: classes10.dex */
public class m4 extends com.tencent.mm.ui.widget.dialog.h2 {

    /* renamed from: d */
    public LayoutInflater f170456d;

    /* renamed from: e */
    public View f170457e;

    /* renamed from: f */
    public MaxListView f170458f;

    /* renamed from: g */
    public TextView f170459g;

    /* renamed from: h */
    public g0 f170460h;

    /* renamed from: i */
    public j4 f170461i;

    /* renamed from: m */
    public k4 f170462m;

    public m4(Context context) {
        super(context, R.style.wd);
        this.f170456d = LayoutInflater.from(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d6f, (ViewGroup) null);
        this.f170457e = viewInflate;
        this.f170458f = (MaxListView) viewInflate.findViewById(R.id.pcb);
        this.f170459g = (TextView) this.f170457e.findViewById(R.id.pc9);
        j4 j4Var = new j4(this);
        this.f170461i = j4Var;
        this.f170458f.setAdapter((ListAdapter) j4Var);
        this.f170457e.findViewById(R.id.pc_).setOnClickListener(new g4(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.wallet_core.ui.m4 d(android.content.Context r16, com.tencent.mm.plugin.wallet_core.model.Orders r17, java.lang.String r18, com.tencent.mm.plugin.wallet_core.ui.k4 r19, android.content.DialogInterface.OnCancelListener r20) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.m4.d(android.content.Context, com.tencent.mm.plugin.wallet_core.model.Orders, java.lang.String, com.tencent.mm.plugin.wallet_core.ui.k4, android.content.DialogInterface$OnCancelListener):com.tencent.mm.plugin.wallet_core.ui.m4");
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletFavorDialog", "dismiss exception, e = " + e16.getMessage(), null);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f170457e);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        j4 j4Var;
        if (i16 == 4 && (j4Var = this.f170461i) != null) {
            rf4.o0 o0Var = j4Var.f170325g;
            this.f170462m.a(this.f170460h.g(o0Var.a(o0Var.f345082c, -1)));
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }
}
