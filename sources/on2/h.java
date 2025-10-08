package on2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import kotlin.jvm.internal.o;
import oe2.d1;
import oe2.o1;
import oe2.p1;
import oh5.n;
import wq4.hw1;
import wq4.q04;

/* loaded from: classes2.dex */
public class h extends uw4.d {
    public final void A(q04 q04Var, ImageView imageView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        imageView.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        gj0.c cVarA = dVarE.a(new d1(q04Var, f40.f119621e, null, 4, null));
        a20 a20Var = a20.f118939a;
        cVarA.f247286e = ((Number) ((o32.g) ((n) a20.f119120m1).getValue()).p()).intValue() > 0 ? new kj0.g(null, null, 3, null) : null;
        cVarA.h(p1Var.h(o1.f319026e));
        cVarA.f247285d = new g(q04Var);
        cVarA.c(imageView);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        m mVarC = n0.c(ap.i.class);
        o.f(mVarC, "getService(...)");
        if (((Boolean) a20.f118939a.s0().p()).booleanValue() && ((q04) this.f376499d.get(i16)).getInteger(2) == 2) {
            if (((hw1) ((q04) this.f376499d.get(i16)).getCustom(67)) != null) {
                return CodecError.CONFIG_SURFACE_NULL;
            }
            return 2;
        }
        return ((q04) this.f376499d.get(i16)).getInteger(2);
    }

    @Override // uw4.d, androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        uw4.e holder = (uw4.e) h3Var;
        o.g(holder, "holder");
        super.onBindViewHolder(holder, i16);
        holder.f20435i = v(i16);
        int itemViewType = getItemViewType(i16);
        if (itemViewType == 2 || itemViewType == 7) {
            q04 q04Var = (q04) v(i16);
            ImageView imageView = (ImageView) holder.n(R.id.e_j);
            o.d(q04Var);
            o.d(imageView);
            A(q04Var, imageView);
            return;
        }
        if (itemViewType != 10003) {
            return;
        }
        q04 q04Var2 = (q04) v(i16);
        ImageView imageView2 = (ImageView) holder.n(R.id.e_j);
        o.d(q04Var2);
        o.d(imageView2);
        A(q04Var2, imageView2);
    }

    @Override // uw4.d
    public View y(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 10003) {
            View viewInflate = ad.b(parent.getContext()).inflate(R.layout.e61, parent, false);
            o.d(viewInflate);
            return viewInflate;
        }
        View viewInflate2 = ad.b(parent.getContext()).inflate(R.layout.b2h, parent, false);
        o.f(viewInflate2, "inflate(...)");
        return viewInflate2;
    }
}
