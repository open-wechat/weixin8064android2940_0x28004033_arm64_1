package ag4;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import wq4.dy4;

/* loaded from: classes6.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dy4 f3178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f3179e;

    public a(dy4 dy4Var, WalletBaseUI walletBaseUI, e eVar) {
        this.f3178d = dy4Var;
        this.f3179e = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dy4 dy4Var = this.f3178d;
        if (!x8.K0(dy4Var.f397761g)) {
            String str = dy4Var.f397761g;
            m2.j("MicroMsg.ECardUtil", "url: %s", str);
            if (!x8.K0(str)) {
                if (str.startsWith("native.")) {
                    m2.j("MicroMsg.ECardUtil", "goto native", null);
                    if (!str.equals("native.qryacctdesc") && !str.equals("native.openecardauth") && !str.equals("native.cancloseecard")) {
                        str.equals("native.withdraw");
                    }
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", str);
                    intent.putExtra("showShare", false);
                    r1.W(this.f3179e, intent);
                }
            }
        }
        dialogInterface.dismiss();
    }
}
