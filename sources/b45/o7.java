package b45;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o7 extends Dialog implements DialogInterface {

    /* renamed from: d, reason: collision with root package name */
    public n7 f12239d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f12240e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f12241f;

    /* renamed from: g, reason: collision with root package name */
    public Button f12242g;

    public o7(Context context) {
        super(context, R.style.f50314wd);
        this.f12239d = null;
        this.f12240e = context;
        LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.d1f, null);
        this.f12241f = linearLayout;
        this.f12242g = (Button) linearLayout.findViewById(R.id.oef);
        ImageView imageView = (ImageView) this.f12241f.findViewById(R.id.oe_);
        if (com.tencent.mm.sdk.platformtools.k2.j()) {
            imageView.setImageResource(R.drawable.cgl);
        } else {
            imageView.setImageResource(R.drawable.cgm);
        }
        this.f12242g.setOnClickListener(new l7(this));
    }

    public static void b(Context context, n7 n7Var) {
        o7 o7Var = new o7(context);
        o7Var.f12239d = n7Var;
        o7Var.setCancelable(false);
        o7Var.show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new m7(this));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.grouptodo.TodoIntroduceView", "dialog dismiss error!", null);
            return;
        }
        try {
            Context context = this.f12240e;
            if (context == null || !(context instanceof Activity) || !((Activity) context).isFinishing()) {
                super.dismiss();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.grouptodo.TodoIntroduceView", "dismiss exception, e = " + e16.getMessage(), null);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f12241f);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.grouptodo.TodoIntroduceView", "%s:%s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
