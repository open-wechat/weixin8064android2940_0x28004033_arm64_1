package di4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ki4.k0;
import kotlin.jvm.internal.h0;
import pe0.n0;

/* loaded from: classes7.dex */
public final class v implements ci4.n {

    /* renamed from: a */
    public final List f211779a;

    /* renamed from: b */
    public ct4.s f211780b;

    public v(j delegate, List data) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(data, "data");
        this.f211779a = data;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        b bVar = holder instanceof b ? (b) holder : null;
        if (bVar == null) {
            return;
        }
        int i16 = 0;
        for (Object obj : (List) ((oh5.n) bVar.f211741d).getValue()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            View view = (View) obj;
            List list = this.f211779a;
            if (i16 >= list.size()) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchLineItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchLineItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchLineItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachHotSearchLineItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            k0 k0Var = (k0) list.get(i16);
            float f16 = view.getResources().getDisplayMetrics().density;
            h0 h0Var = new h0();
            h0Var.f292782d = view.findViewById(R.id.t9l);
            h0 h0Var2 = new h0();
            h0Var2.f292782d = view.findViewById(R.id.h5n);
            h0 h0Var3 = new h0();
            h0Var3.f292782d = view.findViewById(R.id.ci2);
            TextView textView = (TextView) view.findViewById(R.id.cut);
            h0 h0Var4 = new h0();
            h0Var4.f292782d = view.findViewById(R.id.cw7);
            h0 h0Var5 = new h0();
            h0Var5.f292782d = view.findViewById(R.id.t9c);
            h0 h0Var6 = new h0();
            h0Var6.f292782d = view.findViewById(R.id.im5);
            TextView textView2 = (TextView) h0Var3.f292782d;
            if (textView2 != null) {
                textView2.setText(k0Var.f290425a);
            }
            if (textView != null) {
                textView.setText(k0Var.f290426b);
            }
            WeImageView weImageView = (WeImageView) h0Var2.f292782d;
            if (weImageView != null) {
                ii4.b.c(weImageView, 16.0f);
            }
            WeImageView weImageView2 = (WeImageView) h0Var2.f292782d;
            if (weImageView2 != null) {
                ii4.b.b(weImageView2, 16.0f);
            }
            ((TextView) h0Var3.f292782d).post(new r(h0Var, h0Var3, h0Var2));
            if (kotlin.jvm.internal.o.b(k0Var.f290430f, "")) {
                ((ImageView) h0Var4.f292782d).setVisibility(8);
                ((ImageView) h0Var5.f292782d).setVisibility(8);
                ((FrameLayout) h0Var6.f292782d).setVisibility(8);
            } else {
                pe0.k kVar = new pe0.k(((ImageView) h0Var4.f292782d).getWidth(), ((ImageView) h0Var4.f292782d).getHeight());
                this.f211780b = new s(k0Var, h0Var4, h0Var5, h0Var6);
                n0 n0Var = (n0) bv4.n0.c(n0.class);
                Object element = h0Var4.f292782d;
                kotlin.jvm.internal.o.f(element, "element");
                ImageView imageView = (ImageView) element;
                ct4.s sVar = this.f211780b;
                kotlin.jvm.internal.o.d(sVar);
                WeakReference weakReference = new WeakReference(sVar);
                qy2.g gVar = (qy2.g) n0Var;
                gVar.getClass();
                String url = k0Var.f290430f;
                kotlin.jvm.internal.o.g(url, "url");
                pe0.h hVar = new pe0.h(url);
                ct4.z zVarBb = n0.bb(gVar, gVar.ga(hVar, kVar), kVar, imageView, null, 8, null);
                zVarBb.l("Common_TempFolder", gVar.Ba());
                zVarBb.l("Common_HttpParams", hVar);
                oh5.g gVar2 = qy2.g.f340921d;
                zVarBb.l("Common_ImageViewRefMap", (HashMap) ((oh5.n) qy2.g.f340921d).getValue());
                gVar.sa().a(zVarBb, weakReference);
            }
            int i18 = (int) (2 * f16);
            view.setPadding(0, i18, i18, i18);
            view.setOnClickListener(new t(k0Var));
            i16 = i17;
        }
    }

    @Override // ci4.n
    public ci4.m getType() {
        return ci4.m.f23934t;
    }

    @Override // gi4.g
    public String v() {
        ci4.l lVar = ci4.m.f23922e;
        return "11:".concat(ph5.n0.e0(this.f211779a, "-", null, null, 0, null, u.f211778d, 30, null));
    }

    @Override // gi4.g
    public void w() {
        Iterator it = this.f211779a.iterator();
        while (it.hasNext()) {
            ((k0) it.next()).getClass();
        }
    }
}
