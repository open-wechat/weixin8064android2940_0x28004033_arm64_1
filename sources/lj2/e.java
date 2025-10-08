package lj2;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import pp2.w5;
import wq4.af4;

/* loaded from: classes7.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f298343d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f298344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f298345f;

    public e(j jVar) {
        this.f298345f = jVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f298343d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((af4) this.f298343d.get(i16)).getInteger(0);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        SpannableString spannableStringU5;
        o.g(holder, "holder");
        Object obj = this.f298343d.get(i16);
        o.f(obj, "get(...)");
        af4 af4Var = (af4) obj;
        boolean z16 = true;
        if (holder instanceof f) {
            this.f298344e = true;
            holder.itemView.setOnClickListener(new c(this, af4Var));
            return;
        }
        if (holder instanceof g) {
            View view = holder.itemView;
            int i17 = this.f298344e ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            g gVar = (g) holder;
            String string = af4Var.getString(1);
            TextView textView = gVar.f298346d;
            textView.setText(string);
            String string2 = af4Var.getString(2);
            j jVar = this.f298345f;
            if (string2 != null) {
                bv4.m mVarC = n0.c(w5.class);
                o.f(mVarC, "getService(...)");
                spannableStringU5 = w5.u5((w5) mVarC, string2, (int) jVar.E.getResources().getDimension(R.dimen.f36392r), false, null, 0, null, 60, null);
            } else {
                spannableStringU5 = null;
            }
            TextView textView2 = gVar.f298347e;
            textView2.setText(spannableStringU5);
            CharSequence text = textView.getText();
            if (text != null && text.length() != 0) {
                z16 = false;
            }
            if (z16) {
                textView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                }
                if (marginLayoutParams != null) {
                    textView2.setLayoutParams(marginLayoutParams);
                }
            } else {
                textView.setVisibility(0);
            }
            textView2.setTextColor(af4Var.getInteger(0) == 2 ? jVar.E.getResources().getColor(R.color.Link_100) : jVar.E.getResources().getColor(R.color.abw));
            textView2.setOnClickListener(new d(af4Var, holder));
            View view2 = gVar.f298348f;
            int i18 = af4Var.getInteger(0) == 4 ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        j jVar = this.f298345f;
        if (i16 == 3) {
            View viewInflate = LayoutInflater.from(jVar.E).inflate(R.layout.e6t, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new f(jVar, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(jVar.E).inflate(R.layout.e6u, parent, false);
        o.f(viewInflate2, "inflate(...)");
        return new g(jVar, viewInflate2);
    }
}
