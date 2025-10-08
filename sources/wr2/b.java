package wr2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import as2.l1;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class b extends r {
    @Override // c75.r
    public int e() {
        return R.layout.bbd;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        yr2.c item = (yr2.c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        String strC = item.c();
        Drawable drawableB = item.b();
        int iA = item.a();
        TextView textView = (TextView) holder.n(R.id.bcj);
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6y);
        if (textView != null) {
            textView.setText(strC);
        }
        weImageView.setVisibility(drawableB != null ? 0 : 8);
        weImageView.setImageDrawable(drawableB);
        weImageView.setIconColor(iA);
        View viewN = holder.n(R.id.f40189b03);
        if (viewN != null) {
            viewN.setOnClickListener(new a(item));
        }
        o(holder, item, i16, i17, z16, list);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R.id.cgz);
        Context context = holder.f20431e;
        View viewInflate = ad.b(context).inflate(n(), (ViewGroup) null);
        p(recyclerView, holder, i16);
        frameLayout.addView(viewInflate);
        if (l1.I.a().f8934g) {
            View viewN = holder.n(R.id.b98);
            if (viewN != null) {
                viewN.setBackground(context.getDrawable(R.drawable.adq));
            }
            WeImageView weImageView = (WeImageView) holder.n(R.id.h6y);
            if (weImageView != null) {
                weImageView.setIconColor(context.getResources().getColor(R.color.r_));
            }
            TextView textView = (TextView) holder.n(R.id.bcj);
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.r_));
            }
            View viewN2 = holder.n(R.id.f40189b03);
            if (viewN2 != null) {
                viewN2.setBackground(context.getDrawable(R.drawable.f38074p2));
            }
            WeImageView weImageView2 = (WeImageView) holder.n(R.id.b06);
            if (weImageView2 != null) {
                weImageView2.setIconColor(context.getResources().getColor(R.color.f35972r2));
            }
        } else {
            View viewN3 = holder.n(R.id.b98);
            if (viewN3 != null) {
                viewN3.setBackground(context.getDrawable(R.drawable.adp));
            }
            WeImageView weImageView3 = (WeImageView) holder.n(R.id.h6y);
            if (weImageView3 != null) {
                weImageView3.setIconColor(context.getResources().getColor(R.color.f35977r7));
            }
            TextView textView2 = (TextView) holder.n(R.id.bcj);
            if (textView2 != null) {
                textView2.setTextColor(context.getResources().getColor(R.color.f35977r7));
            }
            View viewN4 = holder.n(R.id.f40189b03);
            if (viewN4 != null) {
                viewN4.setBackground(context.getDrawable(R.drawable.f38075p3));
            }
            WeImageView weImageView4 = (WeImageView) holder.n(R.id.b06);
            if (weImageView4 != null) {
                weImageView4.setIconColor(context.getResources().getColor(R.color.f35971r1));
            }
        }
        oj.o0(((TextView) holder.itemView.findViewById(R.id.odf)).getPaint(), 0.8f);
    }

    public abstract int n();

    public abstract void o(s0 s0Var, yr2.c cVar, int i16, int i17, boolean z16, List list);

    public abstract void p(RecyclerView recyclerView, s0 s0Var, int i16);
}
