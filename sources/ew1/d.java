package ew1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import i40.f0;

/* loaded from: classes.dex */
public final class d implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f224353a;

    public d(Context context) {
        this.f224353a = context;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("SportUtils", "OpenLiteApp fail", null);
        int i16 = c4.f198366n;
        Context context = this.f224353a;
        b4 b4Var = new b4(context);
        b4Var.f198353c = context.getText(R.string.ggb);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }

    @Override // i40.f0
    public void success() {
        m2.j("SportUtils", "OpenLiteApp success", null);
    }
}
