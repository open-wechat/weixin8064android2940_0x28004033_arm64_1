package hp1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import wq4.yh5;

/* loaded from: classes10.dex */
public class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f263882d;

    public c4(d4 d4Var) {
        this.f263882d = d4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        String string;
        ep1.a3 a3Var;
        d4 d4Var = this.f263882d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "saveBitmap height: %s, width: %s", Integer.valueOf(d4Var.f263894d.getHeight()), Integer.valueOf(d4Var.f263894d.getWidth()));
        if (d4Var.f263901n.isFinishing() || d4Var.f263901n.isDestroyed() || d4Var.f263894d.getHeight() == 0 || d4Var.f263894d.getWidth() == 0) {
            return;
        }
        int width = d4Var.f263894d.getWidth();
        int height = d4Var.f263894d.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$22$1", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$22$1", "run", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        d4Var.f263894d.draw(new Canvas(bitmapCreateBitmap));
        try {
            StringBuilder sb6 = new StringBuilder();
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            sb6.append(mt4.c.d());
            sb6.append("mm_facetoface_collect_qrcode_");
            sb6.append(System.currentTimeMillis());
            sb6.append(".png");
            string = sb6.toString();
            com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 100, Bitmap.CompressFormat.PNG, string, false);
            a3Var = d4Var.f263895e;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUI", "save fixed amount qrcode failed!, errmsg:%s", e16.getMessage());
            co.a.makeText(d4Var.f263901n.getContext(), d4Var.f263901n.getString(R.string.b_v), 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 17, Integer.valueOf(d4Var.f263900m));
            d4Var.f263895e.getClass();
        }
        if (a3Var.P == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "doSaveQrCode success ", null);
            WalletCollectQrCodeUI walletCollectQrCodeUI = d4Var.f263901n;
            WalletCollectQrCodeUI.Q6(walletCollectQrCodeUI, walletCollectQrCodeUI.getContext(), d4Var.f263901n.getContext().getResources().getString(R.string.b_p), R.raw.icons_filled_done, d4Var.f263896f);
            return;
        }
        if (d4Var.f263897g == 1) {
            yh5 yh5Var = d4Var.f263898h;
            if (yh5Var != null && yh5Var.f415201d) {
                l6.b(d4Var.f263898h, l6.c(a3Var), d4Var.f263901n.getContext());
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("appId", "wxalite190b0cf18204487696c6d9890f89c090@pay");
            bundle.putBoolean("isHalfScreen", true);
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
            bundle.putBoolean("forbidRightGesture", true);
            bundle.putDouble("heightPercent", 0.99d);
            bundle.putString("query", "data=" + URLEncoder.encode(Base64.encodeToString(d4Var.f263895e.P.initialProtobufBytes(), 2), rv.f32703b));
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(d4Var.f263901n.getContext(), bundle, true, false, new b4(this));
        } else {
            WalletCollectQrCodeUI.R6(d4Var.f263901n, d4Var.f263899i, a3Var);
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        AppCompatActivity context = d4Var.f263901n.getContext();
        ((i70.e) oVar).getClass();
        mt4.c.f(string, context);
        d4Var.f263895e.getClass();
        View view = d4Var.f263901n.f91035y;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$22$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$22$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
