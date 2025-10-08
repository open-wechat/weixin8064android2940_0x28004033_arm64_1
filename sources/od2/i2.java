package od2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ae;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import qb2.fd;
import wq4.tf1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class i2 extends c75.q0 {

    /* renamed from: t, reason: collision with root package name */
    public static final a2 f318254t = new a2(null);

    /* renamed from: h, reason: collision with root package name */
    public final r62.i f318255h;

    /* renamed from: i, reason: collision with root package name */
    public final String f318256i = "Finder.FinderLiveCommentAdapter";

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f318257m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public di5.q f318258n;

    /* renamed from: o, reason: collision with root package name */
    public di5.q f318259o;

    /* renamed from: p, reason: collision with root package name */
    public di5.l f318260p;

    /* renamed from: q, reason: collision with root package name */
    public oh5.l f318261q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f318262r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f318263s;

    public i2(r62.i iVar) {
        this.f318255h = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.String] */
    @Override // c75.q0
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void w(b2 holder, int i16, List payloads) throws Resources.NotFoundException {
        di5.l lVarE;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Context context = holder.itemView.getContext();
        ArrayList arrayList = this.f318257m;
        Object obj = arrayList.get(i16);
        String str = this.f318256i;
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "commentList position:" + i16 + " is null, size = " + arrayList.size(), null);
            View view = holder.itemView;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = holder.itemView;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMNeat7extView mMNeat7extView = holder.f318002e;
        ViewGroup.LayoutParams layoutParams = mMNeat7extView.getLayoutParams();
        layoutParams.width = -2;
        mMNeat7extView.setLayoutParams(layoutParams);
        holder.itemView.setTag(Integer.valueOf(((fd) arrayList.get(i16)).getType()));
        f318254t.a(holder);
        r62.i iVar = this.f318255h;
        if (context == null) {
            View view3 = holder.itemView;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j(str, "commentList position:" + i16 + " context is null", null);
        } else if (iVar != null) {
            Object obj2 = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            iVar.a(context, holder, (fd) obj2, i16, payloads);
        }
        fd fdVar = (fd) ph5.n0.Y(arrayList, i16);
        holder.itemView.setClickable(true);
        if (iVar != null) {
            Object obj3 = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            lVarE = iVar.e((fd) obj3);
        } else {
            lVarE = null;
        }
        if (lVarE == null) {
            holder.itemView.setOnClickListener(null);
            holder.itemView.setOnLongClickListener(null);
            if (fdVar != null) {
                ae aeVar = vf.f108684y0;
                if (!(fdVar.getType() == 10018 || fdVar.getType() == 10019 || fdVar.getType() == 20040)) {
                    holder.itemView.setOnLongClickListener(new c2(this, holder, fdVar, i16));
                }
            }
            holder.itemView.setOnTouchListener(new d2(this, holder, fdVar, i16));
        } else {
            holder.itemView.setOnTouchListener(null);
            holder.itemView.setOnLongClickListener(null);
            holder.itemView.setOnClickListener(new e2(lVarE));
        }
        holder.f318005h.setOnClickListener(new f2(fdVar, this, i16, holder));
        holder.f318006i.setOnClickListener(new g2(fdVar, this, i16, holder));
        if (fdVar != null) {
            if (context != null) {
                th1 th1VarP = fdVar.p();
                list = th1VarP != null ? th1VarP.getList(11) : null;
                if (list == null || list.isEmpty()) {
                    linkedList = "";
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    for (tf1 tf1Var : list) {
                        int integer = tf1Var.getInteger(2);
                        int integer2 = tf1Var.getInteger(0);
                        if (integer2 != 1) {
                            if (integer2 == 2 && integer > 0) {
                                sb6.append(context.getResources().getString(R.string.d6i, Integer.valueOf(integer)));
                            }
                        } else if (integer > 0) {
                            sb6.append(context.getResources().getString(R.string.dyp));
                            sb6.append(integer);
                            sb6.append(" ");
                        }
                    }
                    ?? string = sb6.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    linkedList = string;
                }
                list = linkedList;
            }
            mMNeat7extView.setTag(R.id.f40977e63, list);
            md2.k4 k4Var = md2.k4.f304092a;
            mMNeat7extView.setTag(R.id.e66, md2.k4.G0(k4Var, fdVar.a(), fdVar.i(), false, 4, null));
            mMNeat7extView.setTag(R.id.e69, md2.k4.G0(k4Var, fdVar.r(), k4Var.Y(fdVar), false, 4, null));
            int type = fdVar.getType();
            if (!(type == 20013 || type == 20035 || type == 20019 || type == 20020)) {
                mMNeat7extView.setTag(R.id.f40979e65, fdVar.j());
            }
            mMNeat7extView.setTag(R.id.e67, Integer.valueOf(fdVar.getType()));
        }
    }

    public final void C(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    childAt.animate().cancel();
                    childAt.hasTransientState();
                    C(childAt);
                }
            }
            view.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318257m.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(androidx.recyclerview.widget.h3 h3Var) {
        b2 holder = (b2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        C(itemView);
    }

    @Override // c75.q0
    public void v(c75.r0 r0Var, int i16) throws Resources.NotFoundException {
        b2 holder = (b2) r0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w(holder, i16, new ArrayList());
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        View viewInflate = View.inflate(viewGroup.getContext(), R.layout.apg, null);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.topMargin = lk.a(viewGroup.getContext(), 4);
        viewInflate.setLayoutParams(marginLayoutParams);
        boolean z16 = viewInflate instanceof ViewGroup;
        ViewGroup viewGroup2 = z16 ? (ViewGroup) viewInflate : null;
        if (viewGroup2 != null) {
            viewGroup2.setClipChildren(false);
        }
        ViewGroup viewGroup3 = z16 ? (ViewGroup) viewInflate : null;
        if (viewGroup3 != null) {
            viewGroup3.setClipToPadding(false);
        }
        return new b2(viewInflate);
    }
}
