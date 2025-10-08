package cz4;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.m5;
import oe2.z3;
import pp2.f5;

/* loaded from: classes7.dex */
public final class p1 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r */
    public xy4.n f207213r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "onItemClick", null);
        G3();
        i8 i8VarN = sn0.g0.U0.n(item.f440597i, item.f440592d);
        if (i8VarN == null) {
            return;
        }
        int i17 = item.f440590b;
        if (i17 == 82) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "click product item", null);
            Object context = v16.getContext();
            kotlinx.coroutines.l.d(new LifecycleScope("MicroMsg.FTSMultiItemShopProductUIC", context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, 0, 4, null), null, null, new k1(v16, item, i8VarN, null), 3, null);
        } else {
            if (i17 != 111) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FTSMultiItemShopProductUIC", "unknown item clicked", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "click SHOP item", null);
            Object context2 = v16.getContext();
            kotlinx.coroutines.l.d(new LifecycleScope("MicroMsg.FTSMultiItemShopProductUIC", context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, 0, 4, null), null, null, new j1(v16, item, i8VarN, null), 3, null);
        }
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.nuw), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207213r == null) {
            this.f207213r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207213r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemShopProductUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        m5 m5Var = new m5(v16.getContext());
        bz4.a.f18829a.b(14);
        m5Var.a(v16, new l1(this, v16), new m1(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new l2(viewInflate);
    }

    @Override // xy4.q
    public int getCount() {
        return this.f207064m.size();
    }

    @Override // xy4.q
    public yy4.f getItem(int i16) {
        Object obj = this.f207064m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (yy4.f) obj;
    }

    @Override // xy4.q
    public void t0(xy4.k holder, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        l2 l2Var = (l2) holder;
        yy4.i iVar = (yy4.i) getItem(i16);
        int i18 = iVar.f440590b;
        oe2.p1 p1Var = oe2.p1.f319052a;
        ImageView imageView = l2Var.f207182m;
        if (i18 == 111) {
            fj0.d dVarG = p1Var.g();
            ((f5) bv4.n0.c(f5.class)).getClass();
            dVarG.c(new z3(iVar.f440614k, f40.f119622f), imageView, p1Var.h(oe2.o1.f319034p));
        } else {
            fj0.d dVarF = p1Var.f();
            ((f5) bv4.n0.c(f5.class)).getClass();
            dVarF.c(new z3(iVar.f440614k, f40.f119622f), imageView, p1Var.h(oe2.o1.f319034p));
        }
        String str = iVar.f440613j;
        TextView textView = l2Var.f207183n;
        textView.setText(str);
        xy4.n nVar = this.f207213r;
        holder.h(textView, nVar != null ? nVar.f428438g : null);
    }
}
