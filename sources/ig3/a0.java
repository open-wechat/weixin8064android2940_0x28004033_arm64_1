package ig3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wk5.n0;
import wq4.b5;
import wq4.d5;
import wq4.h5;
import xp4.l0;
import xp4.m0;

/* loaded from: classes13.dex */
public final class a0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f269912d;

    /* renamed from: e, reason: collision with root package name */
    public final String f269913e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f269914f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f269915g;

    /* renamed from: h, reason: collision with root package name */
    public String f269916h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f269917i;

    public a0(List dataList, String bizUsername) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        this.f269912d = dataList;
        this.f269913e = bizUsername;
        this.f269914f = oh5.h.a(x.f270000d);
        this.f269916h = "";
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f269912d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 < this.f269912d.size()) {
            return 0;
        }
        return this.f269915g ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Exception {
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof w)) {
            if (holder instanceof t) {
                di5.a aVar = this.f269917i;
                if (aVar != null) {
                    aVar.invoke();
                    return;
                }
                return;
            }
            if (holder instanceof u) {
                CharSequence text = n0.K(this.f269916h) ? holder.itemView.getContext().getText(R.string.alf) : this.f269916h;
                kotlin.jvm.internal.o.d(text);
                ((u) holder).f269991d.setText(text);
                return;
            }
            return;
        }
        w wVar = (w) holder;
        h5 h5Var = (h5) this.f269912d.get(i16);
        d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
        b5 b5Var = h5Var.f400534i.f397929d;
        l6.a(wVar.itemView);
        wVar.itemView.setOnClickListener(new y(wVar, d5Var, b5Var));
        if (h5Var.f400529d.f405389e == 49) {
            ((rj1.f0) ((sj1.u) ((oh5.n) this.f269914f).getValue())).getClass();
            if (p1.e(16)) {
                sj1.u uVar = (sj1.u) ((oh5.n) this.f269914f).getValue();
                LinkedList<d5> DetailInfo = h5Var.f400534i.f397930e;
                kotlin.jvm.internal.o.f(DetailInfo, "DetailInfo");
                ArrayList arrayList = new ArrayList(ph5.d0.q(DetailInfo, 10));
                for (d5 d5Var2 : DetailInfo) {
                    arrayList.add(ph5.c0.i(d5Var2.f397105h, String.valueOf(d5Var2.f397111p), this.f269913e));
                }
                ((rj1.f0) uVar).w(arrayList, 126);
            }
        }
        String str2 = d5Var.A;
        boolean z16 = str2 == null || n0.K(str2);
        TextView textView = wVar.f269995f;
        if (z16) {
            textView.setVisibility(8);
            View view = wVar.f269996g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter", "onBindVideoItem", "(Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter$BizProfileTabVideoVH;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter", "onBindVideoItem", "(Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter$BizProfileTabVideoVH;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setVisibility(0);
            View view2 = wVar.f269996g;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter", "onBindVideoItem", "(Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter$BizProfileTabVideoVH;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter", "onBindVideoItem", "(Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoAdapter$BizProfileTabVideoVH;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(d5Var.A);
        }
        wVar.f269994e.setText(rn0.f0.d(d5Var.f397126z));
        int iIntValue = ((Number) ((oh5.n) wVar.f269999m).getValue()).intValue();
        String str3 = d5Var.A;
        int i17 = str3 == null || n0.K(str3) ? R.drawable.f38795av0 : R.drawable.f38796av1;
        ImageView imageView = wVar.f269993d;
        imageView.setBackgroundResource(i17);
        String str4 = d5Var.f397101d;
        h0 h0Var = str4 == null || str4.length() == 0 ? new h0((a3.f181964e.getDisplayMetrics().density * 8.0f) + 0.5f, true, true) : new h0((a3.f181964e.getDisplayMetrics().density * 8.0f) + 0.5f, true, false);
        String[] strArr = {d5Var.L, d5Var.f397108m, d5Var.f397110o};
        int i18 = 0;
        while (true) {
            if (i18 >= 3) {
                str = null;
                break;
            }
            str = strArr[i18];
            if (!(str == null || n0.K(str))) {
                break;
            } else {
                i18++;
            }
        }
        if (str == null) {
            str = "";
        }
        String strB = vj.c.b(str, 2, true);
        kotlin.jvm.internal.o.f(strB, "getUrl(...)");
        z zVar = new z(this);
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.q.f89041a.e(d5Var.f397105h, 5, "");
        imageView.setImageBitmap(null);
        imageView.setImageDrawable(null);
        imageView.setImageResource(i17);
        imageView.setTag(strB);
        int iB = is4.a.B(imageView.getContext()) - ((int) (is4.a.g(imageView.getContext()) * 24));
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        StringBuilder sb6 = new StringBuilder("radius:");
        float f16 = h0Var.f269961a;
        sb6.append(f16);
        sb6.append("-topRound:true-bottomRound:");
        boolean z17 = h0Var.f269962b;
        sb6.append(z17);
        fVar.C = String.valueOf(sb6.toString());
        fVar.f417296q = i17;
        fVar.f417289j = iB;
        fVar.f417290k = iIntValue;
        fVar.f417301v = true;
        fVar.f417305z = new m0(3);
        fVar.A = new xp4.v(3);
        fVar.f417285f = au.a.b(strB);
        wu0.g gVarA = fVar.a();
        l0 l0Var = new l0(3, -1, -1, null, zVar);
        yi1.e.f437041a.g(imageView, f16, true, z17);
        vu0.a.b().i(strB, imageView, gVarA, l0Var);
        String str5 = d5Var.f397101d;
        boolean z18 = str5 == null || str5.length() == 0;
        ViewGroup viewGroup = wVar.f269997h;
        MMNeat7extView mMNeat7extView = wVar.f269998i;
        if (z18) {
            viewGroup.setVisibility(8);
            mMNeat7extView.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        mMNeat7extView.setVisibility(0);
        String Title = d5Var.f397101d;
        kotlin.jvm.internal.o.f(Title, "Title");
        String str6 = d5Var.f397105h;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = mMNeat7extView.getContext();
        ((w90.e) xVar).getClass();
        bk1.a.f16586a.f(com.tencent.mm.pluginsdk.ui.span.a0.i(context, Title), mMNeat7extView, false, str6, 4);
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new w0(mMNeat7extView.getContext())));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a1o, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new w(viewInflate);
        }
        if (i16 != 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44797a25, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new u(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.a19, parent, false);
        kotlin.jvm.internal.o.d(viewInflate3);
        return new t(viewInflate3);
    }

    public final void v(boolean z16) {
        if (this.f269915g == z16) {
            return;
        }
        this.f269915g = z16;
        notifyItemChanged(this.f269912d.size());
    }
}
