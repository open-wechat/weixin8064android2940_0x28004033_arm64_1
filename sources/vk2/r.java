package vk2;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import md2.j4;
import md2.k4;
import wq4.is5;
import wq4.jn2;
import zd2.c6;
import zk2.j5;

/* loaded from: classes3.dex */
public final class r extends c75.q0 {

    /* renamed from: h, reason: collision with root package name */
    public boolean f383879h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f383880i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f383881m;

    /* renamed from: n, reason: collision with root package name */
    public j5 f383882n;

    /* renamed from: o, reason: collision with root package name */
    public di5.q f383883o;

    /* renamed from: p, reason: collision with root package name */
    public di5.p f383884p;

    public r(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this.f383879h = (i16 & 1) != 0 ? true : z16;
        this.f383880i = new ArrayList();
        this.f383881m = new ArrayList();
        j5 j5Var = FinderLiveShoppingPriceView.f118903p;
        j5Var.f445583e = false;
        j5Var.f445586h = false;
        this.f383882n = j5Var;
    }

    public static final void A(r rVar, c75.r0 r0Var, int i16, e eVar) {
        rVar.getClass();
        boolean z16 = !eVar.f383745b;
        eVar.f383745b = z16;
        if (r0Var instanceof f) {
            ((f) r0Var).f383748e.setChecked(z16);
        } else if (r0Var instanceof d) {
            ((d) r0Var).f383728e.setChecked(z16);
        }
        di5.q qVar = rVar.f383883o;
        if (qVar != null) {
            View itemView = r0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            qVar.invoke(itemView, Integer.valueOf(i16), eVar.f383744a);
        }
    }

    public final String C(int i16) {
        jn2 jn2Var;
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        if (eVar != null && (jn2Var = ((c6) eVar.a(c6.class)).f443671x0) != null && jn2Var.getInteger(0) == 1) {
            z16 = true;
        }
        return z16 ? String.valueOf(i16 + 1) : String.valueOf(getItemCount() - i16);
    }

    public final List F() {
        ArrayList arrayList = this.f383880i;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(I(((e) it.next()).f383744a));
        }
        return arrayList2;
    }

    public final void G(ArrayList arrayList, String str) {
        if (j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder(str + ':');
            if (arrayList != null) {
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sb6.append("[" + i16 + ',' + ((e) obj).f383744a.getItemId() + ']');
                    i16 = i17;
                }
            }
            m2.j("FinderLiveShoppingEditAdapter", sb6.toString(), null);
        }
    }

    public final int H() {
        ArrayList arrayList = this.f383880i;
        int i16 = 0;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((e) it.next()).f383745b && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        return i16;
    }

    public final is5 I(sf2.j5 j5Var) {
        is5 is5Var = new is5();
        if (j5Var instanceof qd2.m0) {
            is5Var.set(0, Long.valueOf(((qd2.m0) j5Var).f335607w));
            is5Var.set(1, 0);
        } else if (j5Var instanceof qd2.i0) {
            is5Var.set(0, Long.valueOf(((qd2.i0) j5Var).f335592v.getLong(0)));
            is5Var.set(1, 3);
        }
        return is5Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        int size = this.f383880i.size();
        k4.f304092a.M2("FinderLiveShoppingEditAdapter", "getItemCount " + size);
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((e) this.f383880i.get(i16)).f383744a instanceof qd2.i0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x03b7  */
    @Override // c75.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(c75.r0 r32, int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1149
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vk2.r.v(c75.r0, int):void");
    }

    @Override // c75.q0
    public void w(c75.r0 holder, int i16, List payloads) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            v(holder, i16);
            return;
        }
        if (holder instanceof f) {
            Iterator it = payloads.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(it.next(), 1)) {
                    ((f) holder).f383750g.setText(C(i16));
                }
            }
        }
        if (holder instanceof d) {
            Iterator it5 = payloads.iterator();
            while (it5.hasNext()) {
                if (kotlin.jvm.internal.o.b(it5.next(), 1)) {
                    ((TextView) ((oh5.n) ((d) holder).f383730g).getValue()).setText(C(i16));
                }
            }
        }
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44951e42, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new d(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.az_, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new f(this, viewInflate2);
    }
}
