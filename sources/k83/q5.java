package k83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class q5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f287590d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f287591e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f287592f;

    /* renamed from: g, reason: collision with root package name */
    public final int f287593g;

    public q5(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f287590d = context;
        this.f287591e = new ArrayList();
        this.f287593g = 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f287591e.size() + this.f287593g;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == 0 ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        int iX;
        r5 holder = (r5) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = i16 == 0 ? 2 : true;
        ArrayList arrayList = this.f287591e;
        ImageView imageView = holder.f287603d;
        if (!z16) {
            if ((i16 == 0 ? (char) 2 : (char) 1) != 2 || arrayList.size() < 5) {
                return;
            }
            int i17 = i1.f287441m;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i17 / 2, i17);
            layoutParams.topMargin = i1.f287435g;
            layoutParams.setMarginStart(0);
            holder.itemView.setLayoutParams(layoutParams);
            imageView.setVisibility(8);
            View view = holder.f287604e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarAdapterInContactUI", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarHolderInContactUI;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarAdapterInContactUI", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarHolderInContactUI;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int i18 = i16 - 1;
        Object obj = arrayList.get(i18);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        View view2 = holder.f287604e;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarAdapterInContactUI", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarHolderInContactUI;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarAdapterInContactUI", "onBindViewHolder", "(Lcom/tencent/mm/plugin/multitalk/ui/widget/SmallAvatarHolderInContactUI;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i19 = i1.f287441m;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i19, i19);
        layoutParams2.addRule(1);
        layoutParams2.topMargin = i1.f287435g;
        if (i18 != 0) {
            iX = i1.f287434f;
        } else {
            iX = x() >= 0 ? x() : 0;
        }
        layoutParams2.setMarginStart(iX);
        holder.itemView.setLayoutParams(layoutParams2);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        holder.itemView.setTag(R.id.nwv, nt0.x1.c(str));
        imageView.setOnClickListener(this.f287592f);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287590d).inflate(R.layout.f45476co1, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new r5(viewInflate);
    }

    public final boolean v(String str) {
        Object next;
        Iterator it = this.f287591e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b((String) next, str)) {
                break;
            }
        }
        return next != null;
    }

    public final StringBuffer w() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(com.tencent.mm.sdk.platformtools.a3.j(R.string.h27));
        Iterator it = this.f287591e.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(((p53.u0) bv4.n0.c(p53.u0.class)) != null ? nt0.x1.c(str) : null);
            sb6.append(',');
            stringBuffer.append(sb6.toString());
        }
        return stringBuffer;
    }

    public final int x() {
        int i16 = oj.h(this.f287590d).x;
        int i17 = i1.f287441m;
        return ((i16 - ((this.f287591e.size() * i17) + (i1.f287434f * (r2.size() - 1)))) / 2) - i17;
    }

    public final void y(ArrayList userNameList, View.OnClickListener onClickListener) {
        kotlin.jvm.internal.o.g(userNameList, "userNameList");
        kotlin.jvm.internal.o.g(onClickListener, "onClickListener");
        ArrayList arrayList = this.f287591e;
        arrayList.clear();
        arrayList.add(nt0.w1.s());
        int size = userNameList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = userNameList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            if (!v((String) obj) && !kotlin.jvm.internal.o.b(userNameList.get(i16), nt0.w1.s())) {
                arrayList.add(userNameList.get(i16));
            }
        }
        this.f287592f = onClickListener;
        notifyDataSetChanged();
    }
}
