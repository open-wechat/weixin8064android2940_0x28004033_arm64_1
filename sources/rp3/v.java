package rp3;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.widget.dialog.r3;
import d30.o0;
import nt0.w1;
import p53.s1;
import qr.x0;
import tw4.e1;
import wk5.n0;

/* loaded from: classes3.dex */
public final class v implements v9 {

    /* renamed from: d */
    public final /* synthetic */ y f347714d;

    /* renamed from: e */
    public final /* synthetic */ String f347715e;

    public v(y yVar, String str) {
        this.f347714d = yVar;
        this.f347715e = str;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1 && intent != null && i16 == 1) {
            y yVar = this.f347714d;
            MMActivity mMActivity = yVar.f347718a;
            String str = this.f347715e;
            yVar.getClass();
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null) {
                stringExtra = "";
            }
            r3 r3VarP = e1.P(mMActivity, "", mMActivity.getResources().getString(R.string.hi3), true, false, null);
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            for (String str2 : n0.b0(stringExtra, new String[]{","}, false, 0, 6, null)) {
                o0 o0Var = new o0();
                o0Var.f207679a = 4;
                String strS = w1.s();
                boolean z16 = x8.f182599a;
                k30.g gVar = new k30.g(str, 0, strS == null ? "" : strS, str2 == null ? "" : str2, o0Var);
                gVar.f285961i = "qrcode_send_img";
                ((o30.r) ((x0) bv4.n0.c(x0.class))).Ta(gVar);
                ((u5) s1.a()).ma(stringExtra2, str2);
            }
            if (r3VarP != null) {
                r3VarP.dismiss();
            }
        }
    }
}
