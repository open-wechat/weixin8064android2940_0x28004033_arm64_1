package od2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qb2.fd;
import qb2.jd;

/* loaded from: classes3.dex */
public final class o8 extends c75.q0 {

    /* renamed from: h */
    public final tb2.e f318447h;

    /* renamed from: i */
    public final String f318448i;

    /* renamed from: m */
    public final ArrayList f318449m;

    /* renamed from: n */
    public final oh5.g f318450n;

    /* renamed from: o */
    public final oh5.g f318451o;

    public o8(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f318447h = buContext;
        this.f318448i = "FinderLiveShopMsgAdapter";
        this.f318449m = new ArrayList();
        this.f318450n = oh5.h.a(new n8(this));
        this.f318451o = oh5.h.a(new m8(this));
    }

    @Override // c75.q0
    /* renamed from: A */
    public void w(b2 holder, int i16, List payloads) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Object obj = this.f318449m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        fd fdVar = (fd) obj;
        i2.f318254t.a(holder);
        int type = fdVar.getType();
        if (type == 20002) {
            sb2.y1 y1Var = (sb2.y1) ((oh5.n) this.f318450n).getValue();
            Context context = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y1Var.c(context, holder, fdVar, i16);
        } else if (type == 20112) {
            sb2.m mVar = (sb2.m) ((oh5.n) this.f318451o).getValue();
            Context context2 = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            mVar.c(context2, holder, fdVar, i16);
        }
        jd jdVar = fdVar instanceof jd ? (jd) fdVar : null;
        if (jdVar != null) {
            ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.rlw);
            View viewFindViewById = viewGroup.findViewById(R.id.rlv);
            if (viewFindViewById == null) {
                viewFindViewById = ad.b(holder.itemView.getContext()).inflate(R.layout.dr4, (ViewGroup) null);
                viewGroup.addView(viewFindViewById);
            }
            View viewFindViewById2 = viewFindViewById.findViewById(R.id.rlt);
            View viewFindViewById3 = viewFindViewById.findViewById(R.id.rlu);
            viewFindViewById2.setOnClickListener(null);
            int iOrdinal = jdVar.getStatus().ordinal();
            if (iOrdinal == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (iOrdinal != 2) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveShopMsgAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new l8(fdVar, this));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318449m.size();
    }

    @Override // c75.q0
    public void v(c75.r0 r0Var, int i16) throws Resources.NotFoundException {
        b2 holder = (b2) r0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w(holder, i16, new ArrayList());
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.apg, null);
        viewInflate.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return new b2(viewInflate);
    }
}
