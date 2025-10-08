package hp1;

import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.ws;

/* loaded from: classes10.dex */
public class o4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264035a;

    public o4(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264035a = walletCollectQrCodeUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiApplyQRcode\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264035a;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
            return null;
        }
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0) {
            ws wsVar = (ws) fVar;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = walletCollectQrCodeUI.f91017J;
            if ((o3Var == null || !o3Var.h()) && walletCollectQrCodeUI.f91018e != 2) {
                ep1.a3 a3VarC7 = walletCollectQrCodeUI.c7(1);
                com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(walletCollectQrCodeUI, 1, 3, false);
                walletCollectQrCodeUI.f91017J = o3Var2;
                o3Var2.f198538g.setFocusable(false);
                walletCollectQrCodeUI.f91017J.m(wsVar.f413669g.f413131d, wsVar.f413670h.f413131d);
                TextView textView = new TextView(walletCollectQrCodeUI);
                textView.setPadding(is4.a.b(walletCollectQrCodeUI, 24), is4.a.b(walletCollectQrCodeUI, 40), is4.a.b(walletCollectQrCodeUI, 24), is4.a.b(walletCollectQrCodeUI, 24));
                textView.setTextSize(1, is4.a.q(walletCollectQrCodeUI.getContext()) * 17.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextColor(walletCollectQrCodeUI.getResources().getColor(R.color.FG_0));
                textView.setText(wsVar.f413666d);
                walletCollectQrCodeUI.f91017J.s(textView);
                RecyclerView recyclerView = new RecyclerView(walletCollectQrCodeUI, null);
                ep1.y yVar = new ep1.y(walletCollectQrCodeUI, wsVar.f413668f);
                yVar.f222913e = wsVar.f413667e;
                yVar.f222916h = walletCollectQrCodeUI;
                recyclerView.setFocusable(false);
                recyclerView.setAdapter(yVar);
                recyclerView.setLayoutManager(new LinearLayoutManager(walletCollectQrCodeUI));
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                walletCollectQrCodeUI.f91017J.j(recyclerView);
                yVar.f222915g = new r4(walletCollectQrCodeUI, wsVar, a3VarC7);
                t4 t4Var = new t4(walletCollectQrCodeUI, wsVar);
                v4 v4Var = new v4(walletCollectQrCodeUI, wsVar);
                walletCollectQrCodeUI.f91017J.b(false);
                com.tencent.mm.ui.widget.dialog.o3 o3Var3 = walletCollectQrCodeUI.f91017J;
                o3Var3.D = t4Var;
                o3Var3.E = v4Var;
                o3Var3.A();
                walletCollectQrCodeUI.N = walletCollectQrCodeUI.f91017J.f198538g.getMeasuredHeight();
            }
        }
        return Boolean.TRUE;
    }
}
