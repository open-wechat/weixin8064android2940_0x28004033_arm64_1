package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftPreviewView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.a15;

/* loaded from: classes3.dex */
public final class s4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: n */
    public static float f318534n;

    /* renamed from: d */
    public final Context f318535d;

    /* renamed from: e */
    public final WxRecyclerView f318536e;

    /* renamed from: f */
    public boolean f318537f;

    /* renamed from: g */
    public final ArrayList f318538g;

    /* renamed from: h */
    public i82.h f318539h;

    /* renamed from: i */
    public final ArrayList f318540i;

    /* renamed from: m */
    public final oh5.g f318541m;

    public s4(Context context, WxRecyclerView gridView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(gridView, "gridView");
        this.f318535d = context;
        this.f318536e = gridView;
        this.f318538g = new ArrayList();
        this.f318540i = new ArrayList();
        this.f318541m = oh5.h.a(new q4(this));
    }

    public static final void v(LinkedList linkedList, g4 g4Var, int i16) {
        long jLongValue;
        int i17 = 0;
        if (linkedList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (true) {
                boolean z16 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                a15 a15Var = (a15) next;
                if (a15Var.getLong(1) <= 0 || (a15Var.getLong(6) > 0 && a15Var.getLong(6) - i16 <= 0)) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(Long.valueOf(((a15) it5.next()).getLong(1)));
            }
            Iterator it6 = arrayList2.iterator();
            jLongValue = 0;
            while (it6.hasNext()) {
                jLongValue += ((Number) it6.next()).longValue();
            }
        } else {
            jLongValue = 0;
        }
        TextView textView = g4Var.f318202q;
        if (jLongValue > 0) {
            textView.setText("x" + jLongValue);
            md2.k4.f304092a.a3(g4Var.f318202q);
        } else {
            i17 = 8;
        }
        textView.setVisibility(i17);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318538g.size() + this.f318540i.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        int i17 = 0;
        if (i16 >= 0 && i16 < this.f318538g.size()) {
            i17 = 1;
        }
        return i17 ^ 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0135 A[LOOP:0: B:114:0x0102->B:125:0x0135, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0132 A[SYNTHETIC] */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r33, int r34) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.s4.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f318535d;
        if (i16 == 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.ark, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new g4(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.aru, parent, false);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new h4(viewInflate2);
    }

    public final void w(String curGiftId, int i16) {
        kotlin.jvm.internal.o.g(curGiftId, "curGiftId");
        ArrayList arrayList = this.f318538g;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            Object obj = arrayList.get(i17);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            z52.h hVar = (z52.h) obj;
            androidx.recyclerview.widget.h3 h3VarO0 = this.f318536e.o0(i17);
            g4 g4Var = h3VarO0 instanceof g4 ? (g4) h3VarO0 : null;
            if (g4Var != null) {
                if (kotlin.jvm.internal.o.b(hVar.field_rewardProductId, curGiftId)) {
                    g4Var.h(curGiftId, i16);
                } else {
                    FinderLiveGiftPreviewView finderLiveGiftPreviewView = g4Var.f318201p;
                    finderLiveGiftPreviewView.f109577f.n();
                    finderLiveGiftPreviewView.setVisibility(8);
                }
            }
        }
    }

    public final void x(List giftList, int i16, LinkedList eachPageIndexList, boolean z16) {
        Object next;
        kotlin.jvm.internal.o.g(giftList, "giftList");
        kotlin.jvm.internal.o.g(eachPageIndexList, "eachPageIndexList");
        int size = giftList.size();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftGridAdapter", "updateGift pageIndex:" + i16 + ",size:" + size + ",eachPageIndexList:" + eachPageIndexList, null);
        ArrayList arrayList = this.f318538g;
        arrayList.clear();
        if (eachPageIndexList.size() > 1) {
            Object obj = eachPageIndexList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            for (String str : (Iterable) obj) {
                Iterator it = giftList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((z52.h) next).field_rewardProductId, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                z52.h hVar = (z52.h) next;
                if (hVar != null) {
                    arrayList.add(hVar);
                }
            }
        } else if (z16) {
            String str2 = rk.C1;
            int i17 = i16 * 8;
            int i18 = i17 + 8;
            while (i17 < size && i17 < i18) {
                arrayList.add(giftList.get(i17));
                i17++;
            }
        } else {
            arrayList.addAll(giftList);
        }
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new r4());
        }
        int size2 = arrayList.size();
        String str3 = rk.C1;
        if (size2 > 8) {
            View view = (View) ((oh5.n) this.f318541m).getValue();
            kotlin.jvm.internal.o.f(view, "<get-listEndFooterView>(...)");
            ArrayList arrayList2 = this.f318540i;
            if (arrayList2.contains(view)) {
                return;
            }
            arrayList2.add(view);
        }
    }
}
