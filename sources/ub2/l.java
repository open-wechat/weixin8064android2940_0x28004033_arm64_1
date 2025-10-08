package ub2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import md2.k4;
import qb2.vc;
import rb2.i0;
import rb2.j0;
import wq4.by3;
import wq4.cy3;
import wq4.ku1;
import wq4.th1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class l extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f371843e;

    public l(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f371843e = buContext;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dh8;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException, IOException {
        String string;
        String string2;
        cy3 cy3Var;
        String string3;
        Object next;
        k item = (k) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (!(list == null || list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(next, 1)) {
                        break;
                    }
                }
            }
            if (next != null) {
                holder.n(R.id.f41337q42).setBackgroundResource(item.f371842e ? R.drawable.cgf : R.drawable.c49);
                return;
            }
        }
        i0 i0Var = j0.f343977y;
        by3 by3Var = item.f371841d;
        int integer = by3Var.getInteger(0);
        cy3 cy3Var2 = (cy3) by3Var.getCustom(4);
        if (cy3Var2 == null || (string = cy3Var2.getString(0)) == null) {
            string = "";
        }
        ku1 ku1VarA = i0Var.a("", 1, integer, string);
        th1 th1Var = new th1();
        tb2.e eVar = this.f371843e;
        th1Var.set(11, ((v0) eVar.a(v0.class)).f444155h);
        k4 k4Var = k4.f304092a;
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        th1Var.set(0, k4Var.o0(eVar));
        ku1VarA.set(8, th1Var);
        int integer2 = by3Var.getInteger(0);
        Context context = holder.f20431e;
        String string4 = integer2 != 2 ? integer2 != 3 ? (integer2 != 4 || (cy3Var = (cy3) by3Var.getCustom(4)) == null || (string3 = cy3Var.getString(1)) == null) ? context.getResources().getString(R.string.hha) : string3 : context.getResources().getString(R.string.j5v) : context.getResources().getString(R.string.i6j);
        kotlin.jvm.internal.o.d(string4);
        TextView textView = (TextView) holder.n(R.id.i8m);
        String str = (textView == null || (string2 = TextUtils.ellipsize(string4, textView.getPaint(), (float) is4.a.a(context, 51.5f), TextUtils.TruncateAt.END).toString()) == null) ? string4 : string2;
        s sVar = s.f371850a;
        tb2.e eVar2 = this.f371843e;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        sVar.a(eVar2, itemView, new vc(ku1VarA), str, false);
        MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.prg);
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            mMPAGView.d();
            mMPAGView.g();
        }
        MMPAGView mMPAGView2 = (MMPAGView) holder.n(R.id.f41290pu4);
        if (mMPAGView2 != null && mMPAGView2.getVisibility() == 0) {
            mMPAGView2.d();
            mMPAGView2.g();
        }
        View viewN = holder.n(R.id.c7g);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        holder.n(R.id.f41337q42).setBackgroundResource(item.f371842e ? R.drawable.cgf : R.drawable.c49);
        TextView textView2 = (TextView) holder.n(R.id.pvx);
        View viewN2 = holder.n(R.id.pvy);
        int integer3 = by3Var.getInteger(0);
        if (integer3 == 2 || integer3 == 3) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            int integer4 = by3Var.getInteger(2);
            textView2.setText(context.getResources().getString(R.string.idn, Integer.valueOf(integer4 >= 0 ? integer4 : 0)));
        } else if (integer3 != 4) {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (viewN2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (viewN2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/model/danmakuitem/LiveFloatMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/model/danmakuitem/FinderLiveFloatMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            cy3 cy3Var3 = (cy3) by3Var.getCustom(4);
            long j16 = cy3Var3 != null ? cy3Var3.getLong(2) : 0L;
            long j17 = j16 >= 0 ? j16 : 0L;
            TextView textView3 = viewN2 != null ? (TextView) viewN2.findViewById(R.id.f41326q41) : null;
            if (textView3 != null) {
                textView3.setText(String.valueOf(j17));
            }
        }
        View viewN3 = holder.n(R.id.ev_);
        if (viewN3 != null) {
            viewN3.measure(View.MeasureSpec.makeMeasureSpec(holder.l().getLayoutParams().width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(holder.l().getLayoutParams().width, Integer.MIN_VALUE));
            if (viewN3.getMeasuredWidth() > holder.n(R.id.f41337q42).getLayoutParams().width - (context.getResources().getDimensionPixelOffset(R.dimen.f36550dv) * 2)) {
                viewN3.getLayoutParams().width = viewN3.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = viewN3.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 3;
                }
                viewN3.setTranslationX(0.0f);
                return;
            }
            viewN3.getLayoutParams().width = -2;
            ViewGroup.LayoutParams layoutParams3 = viewN3.getLayoutParams();
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.gravity = 1;
            }
            if (holder.n(R.id.lti) != null) {
                viewN3.setTranslationX((r1.getPaddingRight() - r1.getPaddingLeft()) / 2.0f);
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.f41326q41);
        h12.f fVar = h12.f.f257991a;
        if (textView != null) {
            fVar.k(textView, 17.0f, false);
        }
        TextView textView2 = (TextView) holder.n(R.id.pvx);
        if (textView2 != null) {
            fVar.k(textView2, 17.0f, false);
        }
    }
}
