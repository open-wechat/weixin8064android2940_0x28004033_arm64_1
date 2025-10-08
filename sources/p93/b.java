package p93;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import ji1.a0;

/* loaded from: classes9.dex */
public final class b extends i {
    public b(n93.a aVar) {
        super(R.layout.bxn, aVar);
    }

    @Override // p93.i, c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.jvb);
        imageView.setImageDrawable(null);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.itemView.findViewById(R.id.crp);
        imageView.setVisibility(8);
        roundCornerImageView.setVisibility(0);
        o93.a aVar = o93.a.f317424a;
        String string = item.f303648d.E0().getString(4);
        Boolean bool = ji1.w.f280213a;
        Integer numB = a0.b(string);
        if (numB == null) {
            numB = a0.b(Platform.UNKNOWN);
        }
        kotlin.jvm.internal.o.d(numB);
        roundCornerImageView.setImageResource(numB.intValue());
    }

    @Override // p93.i, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }

    @Override // p93.i
    public String n(Context context, m93.a item) {
        String upperCase;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder();
        String string = item.f303648d.E0().getString(4);
        if (string != null) {
            upperCase = string.toUpperCase();
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        sb6.append(upperCase);
        sb6.append(context.getResources().getString(R.string.gvc));
        return sb6.toString();
    }
}
