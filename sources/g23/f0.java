package g23;

import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.c6;
import com.tencent.mm.plugin.luckymoney.model.r2;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import kotlin.jvm.internal.h0;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class f0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e9s;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Throwable {
        int iB;
        int i18;
        ImageView imageView;
        g0 item = (g0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        c6 c6Var = item.f235195d;
        String str = c6Var != null ? c6Var.f136551d : null;
        boolean z17 = c6Var != null && c6Var.f136552e == 1;
        RelativeLayout relativeLayout = (RelativeLayout) holder.n(R.id.tfv);
        ImageView imageView2 = (ImageView) holder.n(R.id.tft);
        ImageView imageView3 = (ImageView) holder.n(R.id.tfu);
        ImageView imageView4 = (ImageView) holder.n(R.id.tfx);
        ImageView imageView5 = (ImageView) holder.n(R.id.tfw);
        t55.b bVar = t55.b.f361673a;
        t55.b.a(bVar, relativeLayout, is4.a.b(context, 1), false, false, 12, null);
        t55.b.a(bVar, imageView2, is4.a.b(context, 1), false, false, 12, null);
        t55.b.a(bVar, imageView3, is4.a.b(context, 1), false, false, 12, null);
        if (str == null || str.length() == 0) {
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (imageView3 != null) {
                imageView3.setImageBitmap(null);
            }
            if (imageView4 != null) {
                imageView4.setImageBitmap(null);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            if (imageView5 != null && imageView5.getVisibility() == 4) {
                imageView5.setVisibility(0);
                return;
            }
            return;
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        h0 h0Var = new h0();
        if (z17) {
            h0Var.f292782d = imageView4;
            iB = is4.a.b(a3.f181960a, 26);
            i18 = (int) (iB / 0.5818f);
            imageView = imageView3;
        } else {
            h0Var.f292782d = imageView3;
            iB = is4.a.b(a3.f181960a, 24);
            i18 = (int) (iB / 0.59385f);
            imageView = imageView4;
        }
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        em3 em3Var = new em3();
        fm3 fm3Var = new fm3();
        fm3Var.K = str;
        em3Var.f398299g = fm3Var;
        em3Var.f398296d = str;
        em3Var.f398298f = str;
        ((r2) ((i13.f) n0.c(i13.f.class))).Ta((ImageView) h0Var.f292782d, em3Var, iB, i18, new e0(h0Var, imageView2, imageView5));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
