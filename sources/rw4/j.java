package rw4;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes13.dex */
public abstract class j {
    public static SecurityImage a(Context context, int i16, int i17, byte[] bArr, String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnDismissListener onDismissListener, k kVar) {
        SecurityImage securityImage = (SecurityImage) View.inflate(context, R.layout.cj7, null);
        securityImage.setNetworkModel(kVar);
        securityImage.f185600g = (ProgressBar) securityImage.findViewById(R.id.lrb);
        securityImage.f185601h = (ImageView) securityImage.findViewById(R.id.a8e);
        securityImage.f185602i = (Button) securityImage.findViewById(R.id.a8c);
        securityImage.f185603m = (EditText) securityImage.findViewById(R.id.a8d);
        securityImage.f185602i.setOnClickListener(new h(securityImage));
        k kVar2 = securityImage.f185605o;
        if (kVar2 != null) {
            kVar2.b();
        }
        securityImage.b(i17, bArr, str, str2);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = c05.b.a(context).getString(i16);
        aVar.f198338v = c05.b.a(context).getString(R.string.sq);
        aVar.E = new i(securityImage, onClickListener);
        aVar.G = onCancelListener;
        aVar.L = securityImage;
        aVar.A = true;
        g0 g0Var = new g0(context, R.style.wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        securityImage.f185604n = g0Var;
        g0Var.setOnDismissListener(onDismissListener);
        securityImage.f185604n.show();
        return securityImage;
    }
}
