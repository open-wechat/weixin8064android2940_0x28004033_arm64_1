package ko1;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class k0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f292111d = ph5.p0.f327427d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f292112e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f292113f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292114g;

    public k0(CleanCacheNewUI cleanCacheNewUI) throws Resources.NotFoundException {
        this.f292114g = cleanCacheNewUI;
        String[] stringArray = cleanCacheNewUI.getResources().getStringArray(R.array.f34824b6);
        kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
        this.f292112e = stringArray;
        this.f292113f = g0.f292012d;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f292111d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return ((m0) this.f292111d.get(i16)).f292221a;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        int i17 = ((m0) this.f292111d.get(i16)).f292221a;
        if (i17 != -5) {
            return (i17 == -4 || i17 == -3) ? 1 : 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof s0)) {
            if (holder instanceof t0) {
                t0 t0Var = (t0) holder;
                m0 gd6 = (m0) this.f292111d.get(i16);
                kotlin.jvm.internal.o.g(gd6, "gd");
                t0Var.f292457d.setVisibility(gd6.f292221a == -4 ? 8 : 0);
                return;
            }
            if (holder instanceof l0) {
                l0 l0Var = (l0) holder;
                m0 gd7 = (m0) this.f292111d.get(i16);
                kotlin.jvm.internal.o.g(gd7, "gd");
                l0Var.f292201d.setText(l0Var.f292202e.getString(R.string.n7a, ho1.l0.b(gd7.f292222b)));
                return;
            }
            return;
        }
        s0 s0Var = (s0) holder;
        m0 gd8 = (m0) this.f292111d.get(i16);
        kotlin.jvm.internal.o.g(gd8, "gd");
        String[] titles = this.f292112e;
        kotlin.jvm.internal.o.g(titles, "titles");
        s0Var.f292434d = gd8;
        CleanCacheNewUI cleanCacheNewUI = s0Var.f292440m;
        int i17 = gd8.f292221a;
        s0Var.f292436f.setText(i17 != -2 ? i17 != -1 ? titles[i17] : cleanCacheNewUI.getString(R.string.n7c) : cleanCacheNewUI.getString(R.string.n7b));
        View view = s0Var.f292438h;
        int i18 = (i17 == -2 || i17 == -1 || i17 == 3) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder", "bind", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$GroupData;[Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder", "bind", "(Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$GroupData;[Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View.OnClickListener q0Var = (i17 == -2 || i17 == -1) ? new q0(cleanCacheNewUI, i17) : i17 != 3 ? null : new r0(cleanCacheNewUI, gd8);
        View view2 = s0Var.f292439i;
        view2.setOnClickListener(q0Var);
        lq1.a.c(view2);
        if (i17 == -2 || i17 == -1) {
            lq1.a.h(view2, "visual_origin_detail");
            String str = cleanCacheNewUI.f90275n;
            if (str == null) {
                kotlin.jvm.internal.o.o("cleanSessionID");
                throw null;
            }
            lq1.a.i(view2, "cache_remove_sessionid", str);
            lq1.a.i(view2, "cache_visual_type", Integer.valueOf(i17 == -1 ? 1 : 2));
            lq1.a.k(view2, 8, 32903);
        }
        s0Var.h();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        CleanCacheNewUI cleanCacheNewUI = this.f292114g;
        if (i16 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.e0i, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new s0(cleanCacheNewUI, viewInflate);
        }
        if (i16 != 1) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.e0h, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new l0(cleanCacheNewUI, viewInflate2);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.e0j, parent, false);
        kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
        return new t0(cleanCacheNewUI, viewInflate3);
    }

    public final void v(int i16, long j16, boolean z16) {
        List list = this.f292111d;
        Iterator it = list.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            } else {
                if (((m0) it.next()).f292221a == i16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (i17 < 0) {
            return;
        }
        ((m0) list.get(i17)).f292224d = j16;
        ((m0) list.get(i17)).f292223c = z16;
        notifyItemChanged(i17, "");
        this.f292113f.invoke();
    }

    public final long w() {
        long j16 = 0;
        for (m0 m0Var : this.f292111d) {
            j16 += m0Var.f292221a >= 0 ? m0Var.f292224d : 0L;
        }
        return j16;
    }

    public final void x(boolean z16) {
        CleanService$SelectedItems cleanService$SelectedItems;
        List<m0> list = this.f292111d;
        for (m0 m0Var : list) {
            if (m0Var.f292221a >= -2) {
                m0Var.f292224d = z16 ? m0Var.f292222b : 0L;
                m0Var.f292223c = z16;
            }
        }
        CleanCacheNewUI cleanCacheNewUI = this.f292114g;
        int length = cleanCacheNewUI.f90281t.length;
        for (int i16 = 0; i16 < length; i16++) {
            CleanService$SelectedItems[] cleanService$SelectedItemsArr = cleanCacheNewUI.f90281t;
            if (z16) {
                CleanService$SelectedItems[] cleanService$SelectedItemsArr2 = cleanCacheNewUI.f90282u;
                if (cleanService$SelectedItemsArr2 == null) {
                    kotlin.jvm.internal.o.o("allOriginItems");
                    throw null;
                }
                cleanService$SelectedItems = cleanService$SelectedItemsArr2[i16];
            } else {
                cleanService$SelectedItems = cleanCacheNewUI.f90283v;
            }
            cleanService$SelectedItemsArr[i16] = cleanService$SelectedItems;
        }
        notifyItemRangeChanged(0, list.size(), "");
        this.f292113f.invoke();
    }

    public final void y() {
        Integer[][] numArr = CleanCacheNewUI.f90267w;
        ArrayList arrayList = new ArrayList(16);
        CleanCacheNewUI cleanCacheNewUI = this.f292114g;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 12) {
            int i18 = i17 + 1;
            long j16 = 0;
            for (Integer num : numArr[i16]) {
                j16 += cleanCacheNewUI.f90272h[num.intValue()];
            }
            if (j16 > 0) {
                arrayList.add(new m0(i17, j16, false, 4, null));
            }
            i16++;
            i17 = i18;
        }
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new h0());
        }
        CleanCacheNewUI cleanCacheNewUI2 = this.f292114g;
        if (cleanCacheNewUI2.f90278q + cleanCacheNewUI2.f90277p > 0) {
            ArrayList arrayList2 = new ArrayList(4);
            long j17 = this.f292114g.f90278q;
            if (j17 > 0) {
                arrayList2.add(new m0(-2, j17, false));
            }
            long j18 = this.f292114g.f90277p;
            if (j18 > 0) {
                arrayList2.add(new m0(-1, j18, false));
            }
            if (arrayList2.size() > 1) {
                ph5.g0.t(arrayList2, new i0());
            }
            arrayList2.add(0, new m0(-3, 0L, false, 6, null));
            arrayList2.add(new m0(-4, 0L, false, 6, null));
            arrayList.addAll(0, arrayList2);
        }
        long j19 = this.f292114g.f90276o;
        if (j19 > 0) {
            arrayList.add(0, new m0(-5, j19, false));
        }
        ((rd5.t0) rd5.t0.f344539d).B(new j0(this, arrayList));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
        } else if (holder instanceof s0) {
            ((s0) holder).h();
        }
    }
}
