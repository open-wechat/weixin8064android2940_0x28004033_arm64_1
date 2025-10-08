package p93;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import oh5.f0;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class a extends i {

    /* renamed from: i, reason: collision with root package name */
    public final int f325834i;

    public a(n93.a aVar) {
        super(R.layout.bxn, aVar);
        this.f325834i = 4;
    }

    @Override // p93.i, c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        String string2;
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.jvb);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jvj);
        MultiTaskInfo multiTaskInfo = item.f303648d;
        eg4 eg4VarE0 = multiTaskInfo.E0();
        if (!x8.K0(multiTaskInfo.E0().getString(8))) {
            o93.a aVar = o93.a.f317424a;
            kotlin.jvm.internal.o.d(textView);
            if (eg4VarE0 == null || (string2 = eg4VarE0.getString(0)) == null) {
                string2 = "";
            }
            textView.setText(aVar.c(textView, string2, this.f325834i));
        }
        f0 f0Var = null;
        imageView.setImageDrawable(null);
        eg4 eg4VarE02 = multiTaskInfo.E0();
        if (eg4VarE02 != null && (string = eg4VarE02.getString(5)) != null) {
            fj0.e.f229622b.c(string, imageView, this.f325856g);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) holder.itemView.findViewById(R.id.crp);
            roundCornerImageView.setVisibility(0);
            roundCornerImageView.setImageResource(R.raw.spannable_app_brand_link_logo);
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
        return z16 ? strN : context.getResources().getString(R.string.gvb);
    }
}
