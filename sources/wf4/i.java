package wf4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.Calendar;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class i extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f391658d;

    /* renamed from: e, reason: collision with root package name */
    public List f391659e;

    /* renamed from: f, reason: collision with root package name */
    public String f391660f;

    /* renamed from: g, reason: collision with root package name */
    public int f391661g;

    /* renamed from: h, reason: collision with root package name */
    public int f391662h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f391663i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f391664m;

    /* renamed from: n, reason: collision with root package name */
    public a f391665n;

    public i(Context context, List data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        this.f391658d = context;
        this.f391659e = data;
        this.f391660f = "";
        this.f391663i = true;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f391659e.size() + this.f391661g + this.f391662h;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 == 0) {
            if (this.f391661g == 1) {
                return 3;
            }
            return ((j) this.f391659e.get(0)).f391667a;
        }
        if (i16 == getItemCount() - 1 && this.f391662h == 1) {
            return 3;
        }
        return ((j) this.f391659e.get(i16 - this.f391661g)).f391667a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        j jVar;
        uf4.q qVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (getItemCount() <= i16) {
            m2.e("MicroMsg.WalletLedgerDayAdapter", "itemCount:" + getItemCount() + " is small than " + i16, null);
            return;
        }
        if (holder instanceof b) {
            j jVar2 = (j) this.f391659e.get(i16 - this.f391661g);
            b bVar = (b) holder;
            bVar.f391619f.a(new e(this, jVar2));
            k kVar = jVar2.f391668b;
            int i17 = kVar.f391672a;
            u uVar = bVar.f391619f;
            uVar.f391736c = i17;
            uVar.b(kVar.f391673b, kVar.f391674c, kVar.f391675d, kVar.f391676e);
            return;
        }
        if (holder instanceof d) {
            if (i16 == 0) {
                if (this.f391661g == 0) {
                    ((d) holder).f391637e.setVisibility(8);
                } else {
                    ((d) holder).f391637e.setVisibility(0);
                }
            }
            if (i16 == getItemCount() - 1) {
                if (this.f391662h == 0) {
                    ((d) holder).f391637e.setVisibility(8);
                    return;
                } else {
                    ((d) holder).f391637e.setVisibility(0);
                    return;
                }
            }
            return;
        }
        if (!(holder instanceof c) || (qVar = (jVar = (j) this.f391659e.get(i16 - this.f391661g)).f391669c) == null) {
            return;
        }
        if (qVar.f372681c == 0 && qVar.f372680b == 0) {
            ((c) holder).f391622e.setVisibility(8);
        } else {
            ((c) holder).f391622e.setVisibility(0);
        }
        Calendar calendar = Calendar.getInstance();
        int iT = com.tencent.mm.wallet_core.ui.r1.t(calendar.getTimeInMillis());
        calendar.add(6, -1);
        int iT2 = com.tencent.mm.wallet_core.ui.r1.t(calendar.getTimeInMillis());
        int i18 = qVar.f372679a;
        Context context = this.f391658d;
        if (i18 > 0) {
            c cVar = (c) holder;
            TextView textView = cVar.f391623f;
            textView.setVisibility(0);
            if (this.f391664m) {
                textView.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(qVar.f372679a)));
            } else {
                textView.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.f47982fc2), com.tencent.mm.wallet_core.ui.r1.f(qVar.f372679a)));
            }
            TextView textView2 = cVar.f391624g;
            textView2.setVisibility(8);
            int i19 = qVar.f372679a;
            if (i19 == iT) {
                textView2.setVisibility(0);
                textView2.setText(context.getString(R.string.fd_));
            } else if (i19 == iT2) {
                textView2.setVisibility(0);
                textView2.setText(context.getString(R.string.fdi));
            }
            oj.o0(textView.getPaint(), 0.8f);
        } else {
            c cVar2 = (c) holder;
            cVar2.f391623f.setVisibility(8);
            cVar2.f391624g.setVisibility(8);
        }
        c cVar3 = (c) holder;
        oj.o0(cVar3.f391627m.getPaint(), 0.8f);
        oj.o0(cVar3.f391631q.getPaint(), 0.8f);
        LinearLayout linearLayout = cVar3.f391625h;
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = cVar3.f391629o;
        linearLayout2.setVisibility(8);
        if (qVar.f372680b != 0) {
            LinkedHashMap linkedHashMap = qVar.f372682d;
            if (linkedHashMap.size() > 0) {
                linearLayout.setVisibility(0);
                cVar3.f391626i.setText(com.tencent.mm.wallet_core.ui.r1.E(qVar.f372680b));
                Collection collectionValues = linkedHashMap.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                o oVar = new o(context, ph5.n0.Q0(collectionValues));
                String str = this.f391660f;
                kotlin.jvm.internal.o.g(str, "<set-?>");
                oVar.f391701f = str;
                RecyclerView recyclerView = cVar3.f391628n;
                recyclerView.setAdapter(oVar);
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
                oVar.f391702g = new f(this);
            }
        }
        if (qVar.f372681c != 0) {
            LinkedHashMap linkedHashMap2 = qVar.f372683e;
            if (linkedHashMap2.size() > 0) {
                linearLayout2.setVisibility(0);
                cVar3.f391630p.setText(com.tencent.mm.wallet_core.ui.r1.E(qVar.f372681c));
                Collection collectionValues2 = linkedHashMap2.values();
                kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
                o oVar2 = new o(context, ph5.n0.Q0(collectionValues2));
                String str2 = this.f391660f;
                kotlin.jvm.internal.o.g(str2, "<set-?>");
                oVar2.f391701f = str2;
                RecyclerView recyclerView2 = cVar3.f391632r;
                recyclerView2.setAdapter(oVar2);
                recyclerView2.setLayoutManager(new LinearLayoutManager(context));
                oVar2.f391702g = new g(this);
            }
        }
        boolean z16 = this.f391663i;
        LinearLayout linearLayout3 = cVar3.f391633s;
        if (!z16) {
            linearLayout3.setVisibility(8);
        } else {
            linearLayout3.setVisibility(0);
            linearLayout3.setOnClickListener(new h(this, jVar));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45603de1, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new b(viewInflate);
        }
        if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddx, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new c(viewInflate2);
        }
        if (i16 != 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddx, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new c(viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45604de2, parent, false);
        kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
        return new d(viewInflate4);
    }
}
