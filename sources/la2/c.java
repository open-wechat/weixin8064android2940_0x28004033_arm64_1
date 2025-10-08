package la2;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import x90.x;
import xd2.p;

/* loaded from: classes3.dex */
public final class c extends r {

    /* renamed from: e, reason: collision with root package name */
    public final String f297018e;

    /* renamed from: f, reason: collision with root package name */
    public final l f297019f;

    public c(String anchorUserId, l micEvent) {
        o.g(anchorUserId, "anchorUserId");
        o.g(micEvent, "micEvent");
        this.f297018e = anchorUserId;
        this.f297019f = micEvent;
    }

    @Override // c75.r
    public int e() {
        return R.layout.aug;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        CharSequence string;
        a item = (a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        p pVar = item.f297010d;
        if (pVar != null) {
            View viewN = holder.n(R.id.hxd);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicLayoutChangeItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicChangeData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicLayoutChangeItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicChangeData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setOnClickListener(new b(holder, item, this, i16));
            TextView textView = (TextView) holder.n(R.id.fso);
            if (o.b(pVar.f422719a, this.f297018e)) {
                string = textView.getContext().getResources().getString(R.string.d5o);
            } else {
                String str = pVar.f422722d;
                if (str == null || str.length() == 0) {
                    x xVar = (x) n0.c(x.class);
                    Context context = a3.f181960a;
                    String str2 = pVar.f422722d;
                    float textSize = textView.getTextSize();
                    ((w90.e) xVar).getClass();
                    string = a0.n(context, str2, textSize);
                } else {
                    x xVar2 = (x) n0.c(x.class);
                    Context context2 = a3.f181960a;
                    k4 k4Var = k4.f118307a;
                    String str3 = pVar.f422722d;
                    if (str3 == null) {
                        str3 = "";
                    }
                    Spanned spannedC = k4Var.c(str3, "");
                    float textSize2 = textView.getTextSize();
                    ((w90.e) xVar2).getClass();
                    string = a0.n(context2, spannedC, textSize2);
                }
            }
            textView.setText(string);
            View viewN2 = holder.n(R.id.hxe);
            int i18 = item.f297011e ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicLayoutChangeItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicChangeData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicLayoutChangeItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/mic/preview/FinderLiveMicSelectRecyclerAdapter$MicChangeData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
