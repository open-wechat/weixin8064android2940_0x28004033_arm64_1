package hp1;

import android.graphics.Bitmap;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.i84;

/* loaded from: classes10.dex */
public class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f263961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f263962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263963g;

    public i4(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16, ep1.b3 b3Var) {
        this.f263963g = walletCollectQrCodeUI;
        this.f263960d = a3Var;
        this.f263961e = i16;
        this.f263962f = b3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263963g;
        ep1.a3 collectMchDataModel = this.f263960d;
        double d16 = collectMchDataModel.f222659k;
        String str = collectMchDataModel.f222661m;
        boolean z16 = collectMchDataModel.f222663o;
        String str2 = collectMchDataModel.f222662n;
        int i16 = WalletCollectQrCodeUI.V;
        boolean zN7 = walletCollectQrCodeUI.n7(d16, str, z16, str2);
        LinkedList linkedList = collectMchDataModel.U;
        Long lValueOf = Long.valueOf(collectMchDataModel.T);
        WalletCollectQrCodeUI walletCollectQrCodeUI2 = this.f263963g;
        i84 i84VarK7 = walletCollectQrCodeUI2.k7(linkedList, lValueOf);
        String shop_name = "";
        String str3 = i84VarK7 != null ? i84VarK7.f401409f : "";
        boolean z17 = collectMchDataModel.S;
        int i17 = this.f263961e;
        if (!z17 || i17 != 2) {
            str3 = collectMchDataModel.Q;
        }
        if (zN7) {
            if (x8.K0(collectMchDataModel.f222657i)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletCollectQrCodeUI", "func[refreshQRCodeArea] : mFixedPayUrl null", null);
                return;
            }
            collectMchDataModel.f222669u = walletCollectQrCodeUI2.U6(i17, collectMchDataModel.f222657i, str3, collectMchDataModel.f222664p);
        } else {
            if (x8.K0(collectMchDataModel.f222647a)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletCollectQrCodeUI", "func[refreshQRCodeArea] : qrcode_url null", null);
                return;
            }
            collectMchDataModel.f222669u = walletCollectQrCodeUI2.U6(i17, collectMchDataModel.f222647a, str3, collectMchDataModel.f222652d);
        }
        Bitmap bitmap = collectMchDataModel.f222669u;
        ep1.b3 collectMchViewModel = this.f263962f;
        if (bitmap != null && !bitmap.isRecycled()) {
            collectMchViewModel.f222707u.setImageBitmap(null);
            collectMchViewModel.f222707u.setImageBitmap(collectMchDataModel.f222669u);
        }
        collectMchViewModel.f222707u.setOnLongClickListener(new h4(this));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) collectMchViewModel.f222704r.getLayoutParams();
        int i18 = 0;
        if (collectMchDataModel.f222659k > 0.0d) {
            collectMchViewModel.f222702p.setVisibility(0);
            collectMchViewModel.f222703q.setPrefix(walletCollectQrCodeUI2.e7(i17));
            collectMchViewModel.f222703q.setText(com.tencent.mm.wallet_core.ui.r1.o(collectMchDataModel.f222659k));
            layoutParams.topMargin = is4.a.b(walletCollectQrCodeUI2.getContext(), 8);
        } else {
            collectMchViewModel.f222702p.setVisibility(8);
            layoutParams.topMargin = is4.a.b(walletCollectQrCodeUI2.getContext(), 16);
        }
        collectMchViewModel.f222704r.setLayoutParams(layoutParams);
        walletCollectQrCodeUI2.w7(i17, collectMchViewModel.f222704r);
        walletCollectQrCodeUI2.x7(i17, collectMchViewModel.f222705s);
        if (i17 != 2 || !collectMchDataModel.S) {
            collectMchViewModel.f222699m.setVisibility(8);
            collectMchViewModel.f222698l.setVisibility(0);
            collectMchViewModel.f222698l.setText(walletCollectQrCodeUI2.l7(i17));
            return;
        }
        collectMchViewModel.f222698l.setVisibility(8);
        collectMchViewModel.f222699m.setVisibility(0);
        AppCompatActivity activity = walletCollectQrCodeUI2.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        q2 q2Var = (q2) d05.z.f207384a.a(activity).a(q2.class);
        q2Var.getClass();
        kotlin.jvm.internal.o.g(collectMchDataModel, "collectMchDataModel");
        kotlin.jvm.internal.o.g(collectMchViewModel, "collectMchViewModel");
        vc5.g.c("MicroMsg.WalletCollectQrCodeMultiShopUIC", "refreshMultiShopChangeBtn");
        LinkedList linkedList2 = collectMchDataModel.U;
        if (linkedList2 == null || linkedList2.isEmpty()) {
            vc5.g.a("MicroMsg.WalletCollectQrCodeMultiShopUIC", "collectMchDataModel.shop_list is empty!");
            return;
        }
        TextView textView = collectMchViewModel.f222701o;
        LinkedList shop_list = collectMchDataModel.U;
        kotlin.jvm.internal.o.f(shop_list, "shop_list");
        long j16 = collectMchDataModel.T;
        int size = shop_list.size();
        while (true) {
            if (i18 >= size) {
                break;
            }
            if (j16 == ((i84) shop_list.get(i18)).f401407d) {
                shop_name = ((i84) shop_list.get(i18)).f401408e;
                kotlin.jvm.internal.o.f(shop_name, "shop_name");
                break;
            }
            i18++;
        }
        textView.setText(shop_name);
        collectMchViewModel.f222700n.setOnClickListener(new p2(q2Var, collectMchDataModel, collectMchViewModel));
    }
}
