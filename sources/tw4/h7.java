package tw4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.AlertActivity;
import com.tencent.mm.ui.ij;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class h7 extends com.tencent.mm.ui.widget.dialog.h2 implements DialogInterface {

    /* renamed from: d, reason: collision with root package name */
    public TextView f367672d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f367673e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f367674f;

    /* renamed from: g, reason: collision with root package name */
    public View f367675g;

    /* renamed from: h, reason: collision with root package name */
    public final Handler f367676h;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h7(android.content.Context r2, int r3, int r4) {
        /*
            r1 = this;
            r1.<init>(r2, r3)
            tw4.f7 r3 = new tw4.f7
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r3.<init>(r1, r0)
            r1.f367676h = r3
            r1.f367674f = r2
            r3 = 1
            if (r4 == 0) goto L21
            if (r4 == r3) goto L1d
            r0 = 2
            if (r4 == r0) goto L19
            goto L21
        L19:
            r4 = 2131498000(0x7f0c1410, float:1.861961E38)
            goto L24
        L1d:
            r4 = 2131498007(0x7f0c1417, float:1.8619623E38)
            goto L24
        L21:
            r4 = 2131498006(0x7f0c1416, float:1.8619621E38)
        L24:
            r0 = 0
            android.view.View r2 = android.view.View.inflate(r2, r4, r0)
            r1.f367675g = r2
            r4 = 2131313744(0x7f094450, float:1.8245893E38)
            android.view.View r2 = r2.findViewById(r4)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r1.f367672d = r2
            android.view.View r2 = r1.f367675g
            r4 = 2131309426(0x7f093372, float:1.8237135E38)
            android.view.View r2 = r2.findViewById(r4)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r1.f367673e = r2
            r1.setCanceledOnTouchOutside(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw4.h7.<init>(android.content.Context, int, int):void");
    }

    public static h7 d(Drawable drawable, CharSequence charSequence, Context context, int i16, DialogInterface.OnDismissListener onDismissListener) {
        int i17 = R.style.f50319wi;
        if (i16 != 0 && i16 == 1) {
            i17 = R.style.f50314wd;
        }
        g7 g7Var = new g7(context);
        ij ijVar = g7Var.f367640c;
        ijVar.f195754a = i17;
        ijVar.f195755b = i16;
        ijVar.f195756c = charSequence;
        ijVar.f195757d = drawable;
        ijVar.f195758e = true;
        ijVar.f195759f = onDismissListener;
        if (g7Var.f367639b instanceof Activity) {
            if (g7Var.f367638a == null) {
                g7Var.f367638a = g7Var.a();
            }
            g7Var.f367638a.show();
        } else {
            AlertActivity.f184967o = g7Var;
            Intent intent = new Intent(g7Var.f367639b, (Class<?>) AlertActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("dialog_scene", 2);
            Context context2 = g7Var.f367639b;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/base/MMTipsDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/base/MMTipsDialog$Builder", "show", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return g7Var.f367638a;
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            e16.getMessage();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f367675g, new LinearLayout.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        onWindowAttributesChanged(attributes);
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            kk.d("MicroMsg.MMTipsDialog", e16, "", new Object[0]);
        }
        this.f367676h.sendEmptyMessageDelayed(0, 1000L);
    }
}
