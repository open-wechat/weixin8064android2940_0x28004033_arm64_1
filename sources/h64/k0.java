package h64;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.w6;
import pp2.f5;
import pp2.m9;

/* loaded from: classes9.dex */
public final class k0 extends s44.o0 {

    /* renamed from: c */
    public e64.d0 f259447c;

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        e64.d0 d0Var = this.f259447c;
        if (d0Var != null) {
            e64.j0 j0Var = this.f351847b;
            if (kotlin.jvm.internal.o.b(j0Var != null ? j0Var.f219189d : null, "16")) {
                Intent intent = new Intent();
                intent.putExtra("feed_encrypted_object_id", d0Var.f219058d);
                intent.putExtra("feed_object_nonceId", d0Var.f219059e);
                intent.putExtra("key_need_related_list", false);
                ((w6) ((f5) bv4.n0.c(f5.class))).Rb(20, 2, 25, intent);
                ((f5) bv4.n0.c(f5.class)).getClass();
                b32.a1 a1Var = b32.a1.f11528a;
                kotlin.jvm.internal.o.d(context);
                m9.c(a1Var, context, intent, false, 4, null);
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
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "16")) {
            return;
        }
        byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
        e64.d0 d0Var = new e64.d0();
        d0Var.parseFrom(bArrDecode);
        this.f259447c = d0Var;
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        ImageView imageView = (ImageView) container.findViewWithTag("MicroMsg.Finder3rdVideoStatusService");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.removeAllViews();
        container.addView(imageView);
        e64.d0 d0Var = this.f259447c;
        String str = d0Var != null ? d0Var.f219061g : null;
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
