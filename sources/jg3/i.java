package jg3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.widget.happybubble.LabelsView;
import di5.q;
import gf5.h50;
import gf5.x5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.yk;
import x90.x;
import y45.n;

/* loaded from: classes9.dex */
public final class i extends c2 {

    /* renamed from: d */
    public final List f279841d;

    /* renamed from: e */
    public q f279842e;

    /* renamed from: f */
    public boolean f279843f;

    public i(List menuList) {
        o.g(menuList, "menuList");
        this.f279841d = menuList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f279841d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((yk) this.f279841d.get(i16)).f415285e == 0 ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        int i17;
        int i18;
        CharSequence charSequenceI;
        x5 x5VarB;
        o.g(holder, "holder");
        boolean z16 = holder instanceof c;
        List list = this.f279841d;
        if (!z16) {
            if (!(holder instanceof b)) {
                if (holder instanceof a) {
                    l6.a(holder.itemView);
                    holder.itemView.setOnClickListener(new h(this));
                    return;
                }
                return;
            }
            x xVar = (x) n0.c(x.class);
            b bVar = (b) holder;
            TextView textView = bVar.f279825e;
            Context context = textView.getContext();
            String str = ((yk) list.get(i16)).f415286f;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = a0.i(context, str);
            View view = bVar.f279824d;
            i17 = i16 != 0 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(spannableStringI);
            e eVar = new e(this, i16);
            LabelsView labelsView = bVar.f279826f;
            labelsView.setOnLabelClickListener(eVar);
            labelsView.g(((yk) list.get(i16)).f415289i, new g(this, holder, i16));
            return;
        }
        c cVar = (c) holder;
        TextView textView2 = cVar.f279828e;
        Context context2 = textView2.getContext();
        yk ykVar = (yk) list.get(i16);
        switch (ykVar.f415292o) {
            case 1:
                i18 = R.raw.biz_link_regular;
                break;
            case 2:
                i18 = R.raw.biz_mini_program_circle_regular;
                break;
            case 3:
                i18 = R.raw.biz_subscriptions_regular;
                break;
            case 4:
                i18 = R.raw.biz_bubble_circle_regular;
                break;
            case 5:
                i18 = R.raw.biz_scan_regular;
                break;
            case 6:
            case 7:
                i18 = R.raw.ecs_regular;
                break;
            case 8:
            default:
                i18 = 0;
                break;
            case 9:
                i18 = R.raw.actionbar_particular_icon;
                break;
        }
        if (i18 != 0) {
            Drawable drawableE = gk.e(context2, i18, context2.getResources().getColor(R.color.FG_2));
            drawableE.setBounds(0, 0, lk.a(context2, 12), lk.a(context2, 12));
            n nVar = new n(drawableE, 1);
            SpannableString spannableString = new SpannableString("@");
            spannableString.setSpan(nVar, 0, 1, 33);
            StringBuilder sb6 = new StringBuilder();
            x xVar2 = (x) n0.c(x.class);
            String str2 = ykVar.f415286f;
            ((w90.e) xVar2).getClass();
            sb6.append(a0.i(context2, str2).toString());
            sb6.append(' ');
            charSequenceI = TextUtils.concat(sb6.toString(), spannableString);
            o.d(charSequenceI);
        } else {
            m2.e("MicroMsg.BizProfileMenuAdapter", "get empty res id, username: %s, icon show type: %d", ykVar.f415286f, Integer.valueOf(ykVar.f415292o));
            x xVar3 = (x) n0.c(x.class);
            String str3 = ykVar.f415286f;
            ((w90.e) xVar3).getClass();
            charSequenceI = a0.i(context2, str3);
        }
        View view2 = cVar.f279827d;
        i17 = i16 != 0 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView2.setText(charSequenceI);
        holder.itemView.setOnClickListener(new d(this, i16));
        if (this.f279843f) {
            return;
        }
        int i19 = ykVar.f415285e;
        if (i19 != 5) {
            if (i19 != 7) {
                return;
            }
            h50 h50Var = ykVar.f415293p;
            if (((h50Var == null || (x5VarB = h50Var.b()) == null) ? null : x5VarB.d()) == null) {
                return;
            }
        }
        ((h4) n0.c(h4.class)).ng(r5.W);
        this.f279843f = true;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a22, parent, false);
            o.d(viewInflate);
            return new c(viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a16, parent, false);
            o.d(viewInflate2);
            return new a(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a21, parent, false);
        o.d(viewInflate3);
        return new b(viewInflate3);
    }
}
