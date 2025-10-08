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
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import wq4.af0;

/* loaded from: classes10.dex */
public final class g0 extends c2 {

    /* renamed from: d */
    public final Context f307007d;

    /* renamed from: e */
    public final List f307008e;

    /* renamed from: f */
    public final String f307009f;

    /* renamed from: g */
    public o0 f307010g;

    /* renamed from: h */
    public di5.a f307011h;

    /* renamed from: i */
    public di5.l f307012i;

    /* renamed from: m */
    public int f307013m;

    /* renamed from: n */
    public int f307014n;

    /* renamed from: o */
    public final v0 f307015o;

    /* renamed from: p */
    public int f307016p;

    /* renamed from: q */
    public di5.l f307017q;

    /* renamed from: r */
    public boolean f307018r;

    public g0(Context context, List itemListData) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemListData, "itemListData");
        this.f307007d = context;
        this.f307008e = itemListData;
        this.f307009f = "MicroMsg.EmojiStoreV3SingleProductAdapter";
        String string = context.getString(R.string.byv);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f307015o = new v0(string);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f307008e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        n0 n0Var = (n0) ph5.n0.Y(this.f307008e, i16);
        if (n0Var != null) {
            return n0Var.getType();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.f(new f0(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        di5.a aVar;
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.h((n0) this.f307008e.get(i16), new ArrayList());
        if (this.f307011h != null) {
            int itemCount = (getItemCount() - 1) - this.f307013m;
            if (itemCount < 0) {
                itemCount = 0;
            }
            if (i16 != itemCount || this.f307014n == 0 || (aVar = this.f307011h) == null) {
                return;
            }
            aVar.invoke();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i16 == 4) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.a8q, parent, false);
            Context context = this.f307007d;
            kotlin.jvm.internal.o.d(viewInflate);
            return new e0(context, viewInflate, this.f307010g, null, 8, null);
        }
        if (i16 == 8) {
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.a8m, parent, false);
            kotlin.jvm.internal.o.d(viewInflate2);
            return new d0(viewInflate2);
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.a8p, parent, false);
        this.f307016p++;
        kotlin.jvm.internal.o.d(viewInflate3);
        return new c0(viewInflate3);
    }

    public final void v(RecyclerView.LayoutManager layoutManager) {
        di5.l lVar;
        if (layoutManager == null) {
            m2.j(this.f307009f, "reportExposeData failed, recyclerview layoutManager null", null);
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
            int i16 = this.f307016p;
            nu1.l lVar2 = new nu1.l(0L, null, 0, 0, null, null, 63, null);
            StringBuilder sb6 = lVar2.f314743d;
            StringBuilder sb7 = lVar2.f314742c;
            int i17 = kVar.f280343e;
            if (iW <= i17) {
                boolean z16 = true;
                while (true) {
                    n0 n0Var = (n0) this.f307008e.get(iW);
                    if (n0Var instanceof a1) {
                        if (!z16) {
                            sb7.append("#");
                            sb6.append("#");
                        }
                        af0 af0Var = ((a1) n0Var).f306973a;
                        sb7.append(af0Var != null ? af0Var.f394713d : null);
                        sb6.append((iW + 1) - i16);
                        z16 = false;
                    }
                    if (iW == i17) {
                        break;
                    } else {
                        iW++;
                    }
                }
            }
            if ((x8.K0(sb7.toString()) && x8.K0(sb6.toString())) || (lVar = this.f307017q) == null) {
                return;
            }
            lVar.invoke(lVar2);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        m holder = (m) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (!payloads.isEmpty()) {
            holder.h((n0) this.f307008e.get(i16), payloads);
        } else {
            super.onBindViewHolder(holder, i16, payloads);
        }
    }
}
