package qd2;

import android.content.Context;
import android.content.res.Resources;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;
import ud2.c1;
import wk5.n0;
import wq4.k91;
import wq4.th1;

/* loaded from: classes3.dex */
public final class h extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f335585e;

    public h(di5.l lVar) {
        this.f335585e = lVar;
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(convertView, "convertView");
        ViewGroup.LayoutParams layoutParams = convertView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = (int) recyclerView.getContext().getResources().getDimension(R.dimen.f36490c9);
        convertView.setLayoutParams(marginLayoutParams);
        return new f(convertView);
    }

    @Override // c75.r
    public int e() {
        return R.layout.doa;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        e item = (e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (holder instanceof f) {
            int integer = k12.b.f285577e.u1().getInteger(4);
            k91 k91Var = item.f335574d;
            k91Var.getInteger(2);
            f fVar = (f) holder;
            ImageView imageView = fVar.f335576n;
            if (imageView != null) {
                oe2.h0.a(imageView, k91Var.getString(1), k91Var.getInteger(2) == 3);
            }
            ArrayList arrayList = new ArrayList();
            c1 c1Var = c1.f372194a;
            th1 th1Var = (th1) k91Var.getCustom(6);
            ImageSpan imageSpanM = c1.m(c1Var, th1Var != null ? th1Var.getList(11) : null, null, 2, null);
            if (imageSpanM != null) {
                arrayList.add(imageSpanM);
            }
            Context context = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = k91Var.getString(0);
            if (string == null) {
                string = "";
            }
            fVar.f335577o.setText(c1Var.p(context, string, arrayList, false));
            String strK1 = k4.f304092a.k1(k91Var.getInteger(2));
            TextView textView = fVar.f335578p;
            textView.setText(strK1);
            CharSequence text = textView.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            int i18 = n0.K(text) ^ true ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(textView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/view/convert/FinderLiveAliasInfoConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/view/convert/FinderLiveAliasInfoConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view = fVar.f335579q;
            kotlin.jvm.internal.o.f(view, "<get-currentRole>(...)");
            int i19 = k91Var.getInteger(2) == integer ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i19));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/view/convert/FinderLiveAliasInfoConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/convert/FinderLiveSwitchRoleConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/live/view/convert/FinderLiveAliasInfoConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.itemView.setOnClickListener(new g(k91Var, integer, this));
        }
    }
}
