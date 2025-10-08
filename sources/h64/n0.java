package h64;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.w6;
import e64.t1;
import pp2.f5;

/* loaded from: classes9.dex */
public final class n0 extends s44.o0 {

    /* renamed from: c */
    public t1 f259463c;

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        e64.j0 j0Var = this.f351847b;
        if (j0Var != null && kotlin.jvm.internal.o.b(j0Var.f219189d, "8")) {
            t1 t1Var = this.f259463c;
            String str = t1Var != null ? t1Var.f219348d : null;
            if (!(str == null || wk5.n0.K(str))) {
                Intent intent = new Intent();
                boolean zB = kotlin.jvm.internal.o.b(str, ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(context));
                intent.putExtra("finder_username", str);
                b32.a1 a1Var = b32.a1.f11528a;
                if (!zB) {
                    ((w6) ((f5) bv4.n0.c(f5.class))).Rb(20, 2, 32, intent);
                    if (context != null) {
                        ((f5) bv4.n0.c(f5.class)).getClass();
                        a1Var.t(context, intent);
                    }
                } else if (context != null) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    a1Var.u(context, intent, 20, 2);
                }
                return true;
            }
        }
        return false;
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        super.m(str, j0Var);
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "8")) {
            return;
        }
        byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
        t1 t1Var = new t1();
        t1Var.parseFrom(bArrDecode);
        this.f259463c = t1Var;
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        ImageView imageView = (ImageView) container.findViewWithTag("FinderTextStatusProfileService");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.removeAllViews();
        container.addView(imageView);
        t1 t1Var = this.f259463c;
        String str = t1Var != null ? t1Var.f219349e : null;
        ((f5) bv4.n0.c(f5.class)).getClass();
        if (str == null) {
            str = "";
        }
        f40 f40Var = f40.W;
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.a().c(new oe2.w(str, f40Var), imageView, p1Var.h(oe2.o1.f319029h));
        return true;
    }
}
