package vk2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveProductPairingView;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.p7;
import java.util.ArrayList;
import java.util.List;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import v52.d5;
import wq4.vs4;
import wq4.ws4;

/* loaded from: classes2.dex */
public final class r1 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f383890d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public ws4 f383891e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f383890d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        q1 holder = (q1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f383890d;
        vs4 vs4Var = (vs4) ph5.n0.Y(list, i16);
        if (vs4Var != null) {
            ws4 ws4Var = this.f383891e;
            int size = ((ArrayList) list).size();
            View view = holder.itemView;
            FinderLiveProductPairingView finderLiveProductPairingView = view instanceof FinderLiveProductPairingView ? (FinderLiveProductPairingView) view : null;
            if (finderLiveProductPairingView != null) {
                boolean z16 = i16 == 0;
                ImageView imageView = finderLiveProductPairingView.f118850d;
                if (z16) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i16 + 1);
                sb6.append('/');
                sb6.append(size);
                finderLiveProductPairingView.f118852f.setText(sb6.toString());
                oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
                d5 d5Var = (d5) bv4.n0.c(d5.class);
                String string = vs4Var.getString(0);
                if (string == null) {
                    string = "";
                }
                ((gj0.b) m1Var.a(((p7) d5Var).aa(string, f40.f119622f))).c(imageView);
                finderLiveProductPairingView.post(new zk2.u(finderLiveProductPairingView, vs4Var, ws4Var));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLiveProductPairingView finderLiveProductPairingView = new FinderLiveProductPairingView(context);
        finderLiveProductPairingView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new q1(this, finderLiveProductPairingView);
    }
}
