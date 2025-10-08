package fa2;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class b extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final da2.a f227607e;

    public b(da2.a aVar) {
        this.f227607e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e4v;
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
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.t0b);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new a(this));
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.t0c);
        boolean z17 = item.f236956g;
        if (textView != null) {
            if (z17) {
                textView.setText(textView.getContext().getResources().getString(R.string.f47557dv0));
            } else {
                textView.setText(textView.getContext().getResources().getString(R.string.dvs));
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.t0d);
        if (imageView != null) {
            if (z17) {
                imageView.setRotation(-90.0f);
            } else {
                imageView.setRotation(90.0f);
            }
        }
    }
}
