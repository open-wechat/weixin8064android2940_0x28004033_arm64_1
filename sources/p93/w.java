package p93;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import oh5.f0;

/* loaded from: classes9.dex */
public final class w extends i {
    public w(n93.a aVar) {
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
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.crp);
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.jvb);
        f0 f0Var = null;
        imageView2.setImageDrawable(null);
        imageView.setVisibility(8);
        MultiTaskInfo multiTaskInfo = item.f303648d;
        String string = multiTaskInfo.field_showData.getString(5);
        if (string != null) {
            if (!x8.K0(string)) {
                fj0.e.f229622b.c(string, imageView2, this.f325856g);
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            imageView.setImageDrawable(gk.e(holder.f20431e, o93.a.f317424a.a(multiTaskInfo.field_type), R.color.FG_4));
            imageView.setVisibility(0);
        }
    }

    @Override // p93.i, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }

    @Override // p93.i
    public String n(Context context, m93.a item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        String strN = super.n(context, item);
        boolean z16 = false;
        if (strN != null) {
            if (strN.length() > 0) {
                z16 = true;
            }
        }
        return z16 ? strN : context.getResources().getString(R.string.gvi);
    }
}
