package qp3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.MMFBAuthUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.setting.ui.qrcode.ShareToQQUI;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import rg0.j1;
import tq4.lf;

/* loaded from: classes6.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShowQRCodeStep1UI f338792d;

    public o(ShowQRCodeStep1UI showQRCodeStep1UI) {
        this.f338792d = showQRCodeStep1UI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShowQRCodeStep1UI showQRCodeStep1UI = this.f338792d;
        int i16 = showQRCodeStep1UI.f150734g;
        if (i16 == 3) {
            byte[] bArrC = j1.n().c(1);
            String strS = w1.s();
            int iQ1 = x8.q1((Integer) j1.u().d().l(66561, null));
            x8.G1(x8.l(bArrC));
            StringBuilder sb6 = new StringBuilder("https://");
            sb6.append(w9.a(R.string.fyt));
            sb6.append("/cgi-bin/rweibourl?sid=");
            sb6.append(rj.k.g(bArrC));
            sb6.append("&u=");
            sb6.append(strS);
            sb6.append("&qr=");
            sb6.append(iQ1);
            sb6.append("&device=");
            int i17 = lf.f366620a;
            sb6.append(vn.q.f384892a);
            sb6.append("&version=");
            sb6.append(lf.f366626g);
            String string = sb6.toString();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, showQRCodeStep1UI.getString(R.string.ihh));
            oq4.l.j(showQRCodeStep1UI, "webview", ".ui.tools.WebViewUI", intent, null);
            showQRCodeStep1UI.finish();
        } else if (i16 == 4) {
            if (w1.v()) {
                Intent intent2 = new Intent(showQRCodeStep1UI, (Class<?>) ShareToQQUI.class);
                intent2.putExtra("show_to", 4);
                ShowQRCodeStep1UI showQRCodeStep1UI2 = this.f338792d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(showQRCodeStep1UI2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                showQRCodeStep1UI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(showQRCodeStep1UI2, "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                showQRCodeStep1UI.startActivity(MMFBAuthUI.class);
            }
            showQRCodeStep1UI.finish();
        } else if (i16 == 2) {
            Intent intent3 = new Intent(showQRCodeStep1UI, (Class<?>) ShareToQQUI.class);
            intent3.putExtra("show_to", 2);
            ShowQRCodeStep1UI showQRCodeStep1UI3 = this.f338792d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(showQRCodeStep1UI3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            showQRCodeStep1UI3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(showQRCodeStep1UI3, "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            showQRCodeStep1UI.finish();
        } else {
            Intent intent4 = new Intent(showQRCodeStep1UI, (Class<?>) ShareToQQUI.class);
            intent4.putExtra("show_to", 1);
            ShowQRCodeStep1UI showQRCodeStep1UI4 = this.f338792d;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent4);
            Collections.reverse(arrayList4);
            ie0.a.d(showQRCodeStep1UI4, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            showQRCodeStep1UI4.startActivity((Intent) arrayList4.get(0));
            ie0.a.f(showQRCodeStep1UI4, "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            showQRCodeStep1UI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/qrcode/ShowQRCodeStep1UI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
