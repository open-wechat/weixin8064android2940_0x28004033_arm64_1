package kb1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import wd1.b2;
import wd1.g2;

/* loaded from: classes6.dex */
public class d0 implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f288048d;

    /* renamed from: e, reason: collision with root package name */
    public final View f288049e;

    /* renamed from: f, reason: collision with root package name */
    public g2 f288050f;

    public d0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288048d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44244ij, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f288049e = viewInflate;
        viewInflate.findViewById(R.id.khs).setOnClickListener(new b0(this));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.agv);
        ue.z zVar = ue.y.f372556b;
        imageView.setBackgroundResource(zVar != null ? zVar.isDarkMode() : false ? R.raw.appbrand_wmpf_voip_call_in_notify_tip_bottom_dialog_bg_dark : R.raw.appbrand_wmpf_voip_call_in_notify_tip_bottom_dialog_bg_light);
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        g2 g2Var = this.f288050f;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        g2 g2Var = this.f288050f;
        if (g2Var != null) {
            g2Var.d(new c0(this));
        }
        g2 g2Var2 = this.f288050f;
        if (g2Var2 != null) {
            g2Var2.c(this);
        }
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f288049e;
    }

    @Override // wd1.b2
    public int getPosition() {
        return 2;
    }

    @Override // wd1.b2
    public void m() {
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        this.f288050f = g2Var;
    }

    @Override // wd1.b2
    public void onCancel() {
        g2 g2Var = this.f288050f;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    @Override // wd1.b2
    public void r(int i16) {
    }
}
