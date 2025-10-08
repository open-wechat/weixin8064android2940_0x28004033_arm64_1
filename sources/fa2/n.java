package fa2;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import java.util.List;

/* loaded from: classes3.dex */
public final class n extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final da2.a f227622e;

    public n(da2.a aVar) {
        this.f227622e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45001e50;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.b item = (ga2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f7623i = true;
        }
        RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) holder.itemView.findViewById(R.id.f41254t12);
        if (roundCornerLinearLayout != null) {
            float dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36550dv);
            roundCornerLinearLayout.c(dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f);
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f41256t14);
        if (textView != null) {
            int i18 = item.f236957h;
            if (i18 == 0) {
                textView.setText(textView.getContext().getResources().getString(R.string.dm8));
            } else {
                textView.setText(textView.getContext().getResources().getString(R.string.njx, Integer.valueOf(i18)));
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f41255t13);
        if (imageView != null) {
            imageView.setOnClickListener(new m(this));
        }
    }
}
