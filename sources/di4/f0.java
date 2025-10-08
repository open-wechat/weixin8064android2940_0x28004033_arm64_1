package di4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import java.util.Iterator;
import java.util.List;
import ji4.j0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class f0 implements ci4.n {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.i f211749a;

    /* renamed from: b, reason: collision with root package name */
    public final List f211750b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f211751c;

    /* renamed from: d, reason: collision with root package name */
    public final ci4.m f211752d;

    public f0(fi4.i boxData, List data, boolean z16) {
        kotlin.jvm.internal.o.g(boxData, "boxData");
        kotlin.jvm.internal.o.g(data, "data");
        this.f211749a = boxData;
        this.f211750b = data;
        this.f211751c = z16;
        this.f211752d = ci4.m.f23925h;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        View view;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = null;
        a0 a0Var = holder instanceof a0 ? (a0) holder : null;
        if (a0Var == null) {
            return;
        }
        List list = this.f211750b;
        int size = list.size();
        boolean z16 = !this.f211751c;
        c0 c0Var = new c0(this);
        j0 j0Var = (j0) a0Var;
        if (z16) {
            j0Var.j().setMinimumWidth(nk.b(a3.f181960a).x);
            j0Var.j().setWeightSum(1.0f);
        }
        Iterator it = n0.A0(j0Var.i(), ji5.p.l(size, j0Var.i().size())).iterator();
        while (it.hasNext()) {
            ah0.v.A((View) it.next());
        }
        int i16 = 0;
        for (Object obj2 : j0Var.i()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Integer numValueOf = Integer.valueOf(i16);
            Object tag = ((View) obj2).getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type android.widget.TextView");
            c0Var.invoke(numValueOf, (TextView) tag);
            i16 = i17;
        }
        int size2 = j0Var.i().size();
        while (true) {
            view = j0Var.f280279d;
            if (size2 >= size) {
                break;
            }
            View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.f45184e85, (ViewGroup) j0Var.j(), false);
            View viewFindViewById = viewInflate.findViewById(R.id.t7b);
            TextView textView = (TextView) viewFindViewById;
            if (z16) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                layoutParams.width = -1;
                textView.setLayoutParams(layoutParams);
            }
            viewInflate.setTag(viewFindViewById);
            if (z16) {
                ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 != null) {
                    layoutParams3.width = 0;
                    layoutParams3.weight = 0.25f;
                    viewInflate.setLayoutParams(layoutParams3);
                }
            }
            j0Var.j().addView(viewInflate);
            Integer numValueOf2 = Integer.valueOf(size2);
            Object tag2 = viewInflate.getTag();
            kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type android.widget.TextView");
            c0Var.invoke(numValueOf2, (TextView) tag2);
            size2++;
        }
        j0Var.n(z16);
        ji4.d0 d0Var = new ji4.d0(j0Var, z16);
        if (view.getWidth() > 0) {
            d0Var.invoke();
        } else {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ji4.f0(view, d0Var));
        }
        j0Var.f280285m = new d0(this);
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            ki4.e0 e0Var = (ki4.e0) ((fi4.j) next);
            if (e0Var.c() && e0Var.f290377g) {
                obj = next;
                break;
            }
        }
        fi4.j jVar = (fi4.j) obj;
        if (jVar != null) {
            View view2 = (View) n0.Y(j0Var.i(), list.indexOf(jVar));
            if (view2 != null) {
                ji4.e0 e0Var2 = new ji4.e0(view2, j0Var);
                if (view2.getWidth() > 0) {
                    e0Var2.invoke();
                } else {
                    view2.getViewTreeObserver().addOnGlobalLayoutListener(new ji4.f0(view2, e0Var2));
                }
            }
        }
    }

    @Override // ci4.n
    public ci4.m getType() {
        return this.f211752d;
    }

    @Override // gi4.g
    public String v() {
        return n0.e0(this.f211750b, null, null, null, 0, null, e0.f211748d, 31, null) + '-' + ((ki4.d0) this.f211749a).f290366d;
    }

    @Override // gi4.g
    public void w() {
    }
}
