package xp4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class v3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f426164d;

    public v3(d4 d4Var) {
        this.f426164d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d4 d4Var = this.f426164d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = d4Var.f425923e;
        if (g0Var != null) {
            g0Var.dismiss();
            d4Var.f425923e = null;
        }
        new com.tencent.mm.sdk.platformtools.e4(new u3(this), false).c(500L, 500L);
    }
}
