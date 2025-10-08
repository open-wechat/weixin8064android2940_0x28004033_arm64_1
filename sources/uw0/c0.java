package uw0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.tencent.mm.R;
import wd1.b2;
import wd1.g2;

/* loaded from: classes6.dex */
public class c0 implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f376297d;

    /* renamed from: e, reason: collision with root package name */
    public final View f376298e;

    /* renamed from: f, reason: collision with root package name */
    public g2 f376299f;

    /* renamed from: g, reason: collision with root package name */
    public a0 f376300g;

    public c0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f376297d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cx6, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f376298e = viewInflate;
        viewInflate.findViewById(R.id.khs).setOnClickListener(new z(this));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.agv);
        ue.z zVar = ue.y.f372556b;
        imageView.setBackgroundResource(zVar != null ? zVar.isDarkMode() : false ? R.drawable.cft : R.drawable.cfu);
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
        g2 g2Var = this.f376299f;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        g2 g2Var = this.f376299f;
        if (g2Var == null) {
            a0 a0Var = this.f376300g;
            if (a0Var != null) {
                a0Var.onDismiss();
                return;
            }
            return;
        }
        g2Var.d(new b0(this));
        g2 g2Var2 = this.f376299f;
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
        return this.f376298e;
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
        this.f376299f = g2Var;
        v vVar = w.f376396a;
        Object systemService = this.f376297d.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        vVar.a(((WindowManager) systemService).getDefaultDisplay().getRotation(), this.f376298e);
    }

    @Override // wd1.b2
    public void onCancel() {
        g2 g2Var = this.f376299f;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    @Override // wd1.b2
    public void r(int i16) {
        w.f376396a.a(i16, this.f376298e);
    }
}
