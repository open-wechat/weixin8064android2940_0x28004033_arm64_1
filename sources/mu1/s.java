package mu1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.j4;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.w1;
import wq4.af0;
import wq4.gg0;
import wq4.rf0;

/* loaded from: classes10.dex */
public class s extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f307055d;

    /* renamed from: e, reason: collision with root package name */
    public final w f307056e;

    /* renamed from: f, reason: collision with root package name */
    public final String f307057f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f307058g;

    /* renamed from: h, reason: collision with root package name */
    public p0 f307059h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f307060i;

    /* renamed from: m, reason: collision with root package name */
    public final Set f307061m;

    /* renamed from: n, reason: collision with root package name */
    public final List f307062n;

    /* renamed from: o, reason: collision with root package name */
    public di5.l f307063o;

    /* renamed from: p, reason: collision with root package name */
    public di5.p f307064p;

    /* renamed from: q, reason: collision with root package name */
    public di5.l f307065q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.emoji.model.q0 f307066r;

    public s(Context context, w singleProductAlbumItemSizeResolver) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(singleProductAlbumItemSizeResolver, "singleProductAlbumItemSizeResolver");
        this.f307055d = context;
        this.f307056e = singleProductAlbumItemSizeResolver;
        this.f307057f = "MicroMsg.EmojiStoreV3HomeMainAdapter";
        this.f307058g = new ArrayList();
        this.f307060i = new HashMap();
        this.f307061m = new LinkedHashSet();
        this.f307062n = new ArrayList();
    }

    public final void A(p event) {
        kotlin.jvm.internal.o.g(event, "event");
        String strA = event.a();
        Integer num = (Integer) this.f307060i.get(strA);
        String str = this.f307057f;
        if (num != null) {
            int iIntValue = num.intValue();
            ArrayList arrayList = this.f307058g;
            if (iIntValue < arrayList.size()) {
                Object obj = arrayList.get(num.intValue());
                m0 m0Var = obj instanceof m0 ? (m0) obj : null;
                pt1.i iVar = m0Var != null ? m0Var.f307045a : null;
                if (event instanceof o) {
                    x(iVar, strA, ((o) event).f307050b);
                    if (iVar != null && iVar.f330607f == -1) {
                        m2.j(str, "force refresh emotionItem status, productId:" + strA, null);
                        boolean z16 = w1.z();
                        com.tencent.mm.plugin.emoji.model.q0 q0Var = this.f307066r;
                        iVar.b(z16, q0Var != null ? ((com.tencent.mm.plugin.emoji.model.q) q0Var).b(strA) : null, com.tencent.mm.plugin.emoji.model.q.f92199c.a(strA));
                    }
                } else if (event instanceof n) {
                    int i16 = ((n) event).f307048b;
                    if (i16 >= 0 && i16 < 100) {
                        x(iVar, strA, 6);
                        if (iVar != null) {
                            iVar.f330606e = i16;
                        }
                    }
                    if (i16 >= 100) {
                        x(iVar, strA, 7);
                    }
                }
                notifyItemChanged(num.intValue(), event);
                return;
            }
        }
        m2.j(str, "updateListItemProgress failed, cache pos error, productId:" + strA, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f307058g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        n0 n0Var = (n0) ph5.n0.Y(this.f307058g, i16);
        if (n0Var != null) {
            return n0Var.getType();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.f(new r(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        gg0 gg0Var;
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f307058g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        n0 n0Var = (n0) obj;
        holder.h(n0Var, new ArrayList());
        int type = n0Var.getType();
        if (type == 1) {
            pt1.i iVar = ((m0) n0Var).f307045a;
            String str = (iVar == null || (gg0Var = iVar.f330603b) == null) ? null : gg0Var.f399871d;
            if (str == null) {
                return;
            }
            this.f307060i.put(str, Integer.valueOf(i16));
            return;
        }
        List list = this.f307062n;
        if (type == 2) {
            ((ArrayList) list).add(new q(i16, 0, ((l0) n0Var).f307042b + 10000, 2, null));
            return;
        }
        if (type == 5) {
            this.f307061m.add(Integer.valueOf(i16));
        } else {
            if (type != 6) {
                return;
            }
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                ((q) ph5.n0.g0(arrayList)).f307052b = i16;
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterB = ad.b(parent.getContext());
        if (i16 == 1) {
            View viewInflate = layoutInflaterB.inflate(R.layout.a8k, parent, false);
            Context context = this.f307055d;
            kotlin.jvm.internal.o.d(viewInflate);
            return new v(context, viewInflate, null, false, false, this.f307059h, 28, null);
        }
        if (i16 == 2) {
            View viewInflate2 = layoutInflaterB.inflate(R.layout.a8j, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new x(viewInflate2, this.f307059h);
        }
        Context context2 = this.f307055d;
        if (i16 == 3) {
            View viewInflate3 = layoutInflaterB.inflate(R.layout.a8n, parent, false);
            kotlin.jvm.internal.o.d(viewInflate3);
            return new j0(context2, viewInflate3, this.f307059h, this.f307056e);
        }
        if (i16 != 6) {
            View viewInflate4 = layoutInflaterB.inflate(R.layout.a8a, parent, false);
            kotlin.jvm.internal.o.d(viewInflate4);
            return new g(context2, viewInflate4, this.f307059h);
        }
        View viewInflate5 = layoutInflaterB.inflate(R.layout.a8i, parent, false);
        kotlin.jvm.internal.o.d(viewInflate5);
        return new y(context2, viewInflate5, this.f307059h);
    }

    public final q v(int i16) {
        List list = this.f307062n;
        if (((ArrayList) list).isEmpty()) {
            return null;
        }
        boolean z16 = false;
        int i17 = 0;
        q qVar = null;
        while (true) {
            if (i17 >= ((ArrayList) list).size()) {
                break;
            }
            int i18 = i17 + 1;
            q qVar2 = (q) ((ArrayList) list).get(i17);
            if (i16 > qVar2.f307051a && i16 < qVar2.f307052b) {
                z16 = true;
                qVar = qVar2;
                break;
            }
            qVar = qVar2;
            i17 = i18;
        }
        if (z16) {
            return qVar;
        }
        return null;
    }

    public final void w(RecyclerView.LayoutManager layoutManager) {
        di5.p pVar;
        gg0 gg0Var;
        String str = null;
        if (layoutManager == null) {
            m2.j(this.f307057f, "reportExposeData failed, recyclerview layoutManager null", null);
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (iY - iW <= 0) {
                return;
            }
            ji5.k kVar = new ji5.k(iW, iY);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int i16 = kVar.f280343e;
            if (iW <= i16) {
                int i17 = 0;
                while (true) {
                    Object obj = this.f307058g.get(iW);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    n0 n0Var = (n0) obj;
                    if (n0Var instanceof m0) {
                        List list = this.f307062n;
                        if (!list.isEmpty()) {
                            q qVar = (q) ((ArrayList) list).get(i17);
                            int i18 = i17;
                            while (true) {
                                if (i18 < ((ArrayList) list).size()) {
                                    if (iW > qVar.f307051a && iW < qVar.f307052b) {
                                        i17 = i18;
                                        break;
                                    }
                                    i18++;
                                    if (i18 >= ((ArrayList) list).size()) {
                                        break;
                                    } else {
                                        qVar = (q) ((ArrayList) list).get(i18);
                                    }
                                } else {
                                    break;
                                }
                            }
                            int i19 = qVar.f307053c;
                            if (!linkedHashMap.containsKey(Integer.valueOf(i19))) {
                                linkedHashMap.put(Integer.valueOf(i19), new LinkedList());
                            }
                            List list2 = (List) linkedHashMap.get(Integer.valueOf(i19));
                            if (list2 != null) {
                                int i26 = iW - qVar.f307051a;
                                pt1.i iVar = ((m0) n0Var).f307045a;
                                String str2 = (iVar == null || (gg0Var = iVar.f330603b) == null) ? str : gg0Var.f399873f;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                list2.add(new nu1.j(i26, str2, iVar != null ? iVar.f330603b : null, iVar != null ? iVar.f330612k : null));
                            }
                        }
                    }
                    if (n0Var instanceof y0) {
                        y0 y0Var = (y0) n0Var;
                        rf0 rf0Var = y0Var.f307111b;
                        int i27 = rf0Var != null ? rf0Var.f409006g : 0;
                        if (!linkedHashMap2.containsKey(Integer.valueOf(i27))) {
                            Integer numValueOf = Integer.valueOf(i27);
                            long j16 = i27;
                            rf0 rf0Var2 = y0Var.f307111b;
                            String str3 = rf0Var2 != null ? rf0Var2.f409004e : null;
                            linkedHashMap2.put(numValueOf, new nu1.l(j16, str3 == null ? "" : str3, 0, 0, null, null, 60, null));
                        }
                        int i28 = y0Var.f307112c;
                        nu1.l lVar = (nu1.l) linkedHashMap2.get(Integer.valueOf(i27));
                        if (lVar != null) {
                            if (1 <= i28) {
                                int i29 = 1;
                                while (true) {
                                    StringBuilder sb6 = lVar.f314742c;
                                    StringBuilder sb7 = lVar.f314743d;
                                    if (i29 != 1) {
                                        sb7.append("#");
                                        sb6.append("#");
                                    }
                                    sb7.append(i29);
                                    af0 af0Var = ((a1) y0Var.f307110a.get(i29 - 1)).f306973a;
                                    sb6.append(af0Var != null ? af0Var.f394713d : null);
                                    if (i29 == i28) {
                                        break;
                                    } else {
                                        i29++;
                                    }
                                }
                            }
                            di5.l lVar2 = this.f307065q;
                            if (lVar2 != null) {
                                lVar2.invoke(lVar);
                            }
                        }
                    }
                    if ((n0Var instanceof a) && (pVar = this.f307064p) != null) {
                        pVar.invoke(Integer.valueOf(iW), n0Var);
                    }
                    if (iW == i16) {
                        break;
                    }
                    iW++;
                    str = null;
                }
            }
            di5.l lVar3 = this.f307063o;
            if (lVar3 != null) {
                lVar3.invoke(new nu1.k(linkedHashMap));
            }
        }
    }

    public final void x(pt1.i iVar, String str, int i16) {
        j4 j4Var;
        if (iVar == null || str == null || kotlin.jvm.internal.o.b(str, "")) {
            return;
        }
        iVar.c(i16);
        com.tencent.mm.plugin.emoji.model.q0 q0Var = this.f307066r;
        if (q0Var == null || (j4Var = (j4) ((com.tencent.mm.plugin.emoji.model.q) q0Var).f92204b.get(str)) == null) {
            return;
        }
        j4Var.a(i16);
    }

    public final void y(boolean z16) {
        Object obj = z16 ? i.f307022a : j.f307026a;
        Iterator it = this.f307061m.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (((n0) this.f307058g.get(iIntValue)).getType() == 5) {
                notifyItemChanged(iIntValue, obj);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (!payloads.isEmpty()) {
            Object obj = this.f307058g.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            holder.h((n0) obj, payloads);
            return;
        }
        super.onBindViewHolder(holder, i16, payloads);
    }
}
