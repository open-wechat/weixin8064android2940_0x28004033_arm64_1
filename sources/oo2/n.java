package oo2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.ui.ad;
import wq4.q04;

/* loaded from: classes2.dex */
public final class n extends uw4.d {

    /* renamed from: g */
    public final /* synthetic */ SnsFinderImageBackView f321213g;

    public n(SnsFinderImageBackView snsFinderImageBackView) {
        this.f321213g = snsFinderImageBackView;
    }

    @Override // uw4.d, androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        uw4.e holder = (uw4.e) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onBindViewHolder(holder, i16);
        q04 q04Var = (q04) v(i16);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.lii);
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.agl);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(holder.f20431e.getResources().getDisplayMetrics().widthPixels, -2);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView.post(new l(q04Var, imageView));
        imageView2.post(new m(q04Var, imageView2, this.f321213g));
    }

    @Override // uw4.d
    public View y(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.cr8, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
