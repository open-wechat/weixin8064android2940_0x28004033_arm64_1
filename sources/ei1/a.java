package ei1;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ji1.g0;
import kotlin.jvm.internal.o;
import s65.n6;

/* loaded from: classes6.dex */
public final class a extends r {
    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        o.g(recyclerView, "recyclerView");
        o.g(convertView, "convertView");
        return new b(convertView);
    }

    @Override // c75.r
    public int e() {
        return R.layout.e7e;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) {
        ii1.a item = (ii1.a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        if (holder instanceof b) {
            View view = holder.itemView;
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTranslationX(0.0f);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/convert/FloatBallListNormalItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/ball/ui/floatball/FloatBallLiveListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/convert/FloatBallListNormalItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/ball/ui/floatball/FloatBallLiveListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            g0 g0Var = g0.f280179a;
            FrameLayout frameLayout = ((b) holder).f221530o;
            View viewB = g0Var.b(frameLayout);
            li1.b bVar = viewB instanceof li1.b ? (li1.b) viewB : null;
            if (bVar != null) {
                bVar.b(item);
                return;
            }
            frameLayout.removeAllViews();
            Context context = holder.itemView.getContext();
            o.f(context, "getContext(...)");
            n6.b(frameLayout, new li1.b(context, item));
        }
    }
}
