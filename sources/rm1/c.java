package rm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.er;

/* loaded from: classes4.dex */
public final class c extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f346973d;

    public c(CardHomePageNewUI cardHomePageNewUI) {
        this.f346973d = cardHomePageNewUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        CardHomePageNewUI cardHomePageNewUI = this.f346973d;
        ArrayList arrayList = cardHomePageNewUI.f89815v;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = cardHomePageNewUI.f89816w;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        int i16 = cardHomePageNewUI.f89818y != null ? 1 : 0;
        cardHomePageNewUI.getClass();
        int i17 = cardHomePageNewUI.f89819z != null ? 1 : 0;
        ArrayList arrayList3 = cardHomePageNewUI.f89814u;
        return size + size2 + i16 + 0 + i17 + (arrayList3 != null ? arrayList3.size() : 0) + (cardHomePageNewUI.f89817x == null ? 0 : 1);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        a aVarV = v(i16);
        if (aVarV != null) {
            return aVarV.f346962b;
        }
        return 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        a aVarV = v(i16);
        if (aVarV != null) {
            int i17 = m.f347031z;
            holder.x(aVarV, i16, false);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(parent, "parent");
        switch (i16) {
            case 0:
                i17 = R.layout.f44414pv;
                break;
            case 1:
                i17 = R.layout.f44416px;
                break;
            case 2:
            case 3:
                i17 = R.layout.f44408pp;
                break;
            case 4:
            case 6:
                i17 = R.layout.f44417py;
                break;
            case 5:
                i17 = R.layout.f44409pq;
                break;
            case 7:
                i17 = R.layout.f44413pu;
                break;
            default:
                i17 = 0;
                break;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i17, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new m(this.f346973d, viewInflate, i16);
    }

    public final a v(int i16) {
        int size;
        CardHomePageNewUI cardHomePageNewUI = this.f346973d;
        ArrayList arrayList = cardHomePageNewUI.f89815v;
        if (arrayList != null) {
            arrayList.size();
        }
        ArrayList arrayList2 = cardHomePageNewUI.f89815v;
        if (arrayList2 != null) {
            arrayList2.size();
        }
        a aVar = cardHomePageNewUI.f89818y;
        ArrayList arrayList3 = cardHomePageNewUI.f89814u;
        if (arrayList3 != null) {
            int i17 = i16 + 0;
            if (i17 < arrayList3.size()) {
                return (a) arrayList3.get(i17);
            }
            size = arrayList3.size();
        } else {
            size = 0;
        }
        a aVar2 = cardHomePageNewUI.f89819z;
        if (aVar2 != null) {
            if (i16 == size) {
                return aVar2;
            }
            size++;
        }
        a aVar3 = cardHomePageNewUI.f89817x;
        if (aVar3 != null && i16 == size) {
            return aVar3;
        }
        ArrayList arrayList4 = cardHomePageNewUI.f89815v;
        if (arrayList4 != null) {
            int i18 = i16 - size;
            if (i18 < arrayList4.size()) {
                return (a) arrayList4.get(i18);
            }
            size = arrayList4.size() - 1;
        }
        a aVar4 = cardHomePageNewUI.f89818y;
        if (aVar4 != null && i16 == (size = size + 1)) {
            return aVar4;
        }
        ArrayList arrayList5 = cardHomePageNewUI.f89816w;
        if (arrayList5 == null || i16 <= size || i16 > arrayList5.size() + size) {
            return null;
        }
        return (a) arrayList5.get((i16 - size) - 1);
    }

    public final int w(String merchantId) {
        kotlin.jvm.internal.o.g(merchantId, "merchantId");
        CardHomePageNewUI cardHomePageNewUI = this.f346973d;
        int i16 = 0;
        int i17 = cardHomePageNewUI.f89814u != null ? 1 : 0;
        if (cardHomePageNewUI.f89819z != null) {
            i17++;
        }
        Iterator it = cardHomePageNewUI.f89815v.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                int size = (i17 + cardHomePageNewUI.f89815v.size()) - 1;
                if (cardHomePageNewUI.f89818y != null) {
                    size++;
                }
                Iterator it5 = cardHomePageNewUI.f89816w.iterator();
                while (it5.hasNext()) {
                    int i19 = i16 + 1;
                    er erVar = ((a) it5.next()).f346961a;
                    if (kotlin.jvm.internal.o.b(erVar != null ? erVar.f398414d : null, merchantId)) {
                        return size + i16 + 1;
                    }
                    i16 = i19;
                }
                return -1;
            }
            int i26 = i18 + 1;
            er erVar2 = ((a) it.next()).f346961a;
            if (kotlin.jvm.internal.o.b(erVar2 != null ? erVar2.f398414d : null, merchantId)) {
                return i17 + i18;
            }
            i18 = i26;
        }
    }

    public final void x(String merchantId) {
        kotlin.jvm.internal.o.g(merchantId, "merchantId");
        CardHomePageNewUI cardHomePageNewUI = this.f346973d;
        Iterator it = cardHomePageNewUI.f89815v.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            er erVar = aVar.f346961a;
            if (kotlin.jvm.internal.o.b(erVar != null ? erVar.f398414d : null, merchantId)) {
                cardHomePageNewUI.f89815v.remove(aVar);
                LoadMoreRecyclerView loadMoreRecyclerView = cardHomePageNewUI.f89806m;
                if (loadMoreRecyclerView == null) {
                    kotlin.jvm.internal.o.o("mRecyclerView");
                    throw null;
                }
                c2 adapter = loadMoreRecyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        Iterator it5 = cardHomePageNewUI.f89816w.iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            er erVar2 = aVar2.f346961a;
            if (kotlin.jvm.internal.o.b(erVar2 != null ? erVar2.f398414d : null, merchantId)) {
                cardHomePageNewUI.f89816w.remove(aVar2);
                if (cardHomePageNewUI.f89816w.size() == 0) {
                    cardHomePageNewUI.f89818y = null;
                    LoadMoreRecyclerView loadMoreRecyclerView2 = cardHomePageNewUI.f89806m;
                    if (loadMoreRecyclerView2 == null) {
                        kotlin.jvm.internal.o.o("mRecyclerView");
                        throw null;
                    }
                    c2 adapter2 = loadMoreRecyclerView2.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void y(String merchantId, er mchInfo) {
        kotlin.jvm.internal.o.g(merchantId, "merchantId");
        kotlin.jvm.internal.o.g(mchInfo, "mchInfo");
        CardHomePageNewUI cardHomePageNewUI = this.f346973d;
        Iterator it = cardHomePageNewUI.f89815v.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            er erVar = aVar.f346961a;
            if (kotlin.jvm.internal.o.b(erVar != null ? erVar.f398414d : null, merchantId)) {
                aVar.f346961a = mchInfo;
                int iW = w(merchantId);
                if (iW >= 0) {
                    LoadMoreRecyclerView loadMoreRecyclerView = cardHomePageNewUI.f89806m;
                    if (loadMoreRecyclerView == null) {
                        kotlin.jvm.internal.o.o("mRecyclerView");
                        throw null;
                    }
                    c2 adapter = loadMoreRecyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyItemChanged(iW, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        Iterator it5 = cardHomePageNewUI.f89816w.iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            er erVar2 = aVar2.f346961a;
            if (kotlin.jvm.internal.o.b(erVar2 != null ? erVar2.f398414d : null, merchantId)) {
                aVar2.f346961a = mchInfo;
                int iW2 = w(merchantId);
                if (iW2 >= 0) {
                    LoadMoreRecyclerView loadMoreRecyclerView2 = cardHomePageNewUI.f89806m;
                    if (loadMoreRecyclerView2 == null) {
                        kotlin.jvm.internal.o.o("mRecyclerView");
                        throw null;
                    }
                    c2 adapter2 = loadMoreRecyclerView2.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(iW2, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if ((!payloads.isEmpty()) && kotlin.jvm.internal.o.b(payloads.get(0), Boolean.TRUE)) {
            a aVarV = v(i16);
            if (aVarV != null) {
                holder.x(aVarV, i16, false);
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, i16, payloads);
    }
}
