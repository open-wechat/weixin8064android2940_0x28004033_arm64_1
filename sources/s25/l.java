package s25;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class l extends r {
    @Override // c75.r
    public int e() {
        return R.layout.cka;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jrw);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.jqn);
        Context context = holder.itemView.getContext();
        if (item.f351546y) {
            String string = context.getString(R.string.idk, context.getString(R.string.ffq));
            o.f(string, "getString(...)");
            e3.b(string, textView);
            imageView.setRotation(0.0f);
            return;
        }
        String string2 = context.getString(R.string.idl);
        o.f(string2, "getString(...)");
        e3.b(string2, textView);
        imageView.setRotation(180.0f);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
