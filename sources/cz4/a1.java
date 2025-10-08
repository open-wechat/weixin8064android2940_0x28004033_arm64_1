package cz4;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public final class a1 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r, reason: collision with root package name */
    public xy4.n f207057r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemGiftUIC", "onItemClick", null);
        G3();
        i8 i8VarN = sn0.g0.U0.n(item.f440597i, item.f440592d);
        if (i8VarN == null) {
            return;
        }
        ((ux.o0) ((ox.r1) bv4.n0.c(ox.r1.class))).Ta(v16.getContext(), i8VarN, null);
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemGiftUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.nuv), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207057r == null) {
            this.f207057r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207057r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemGiftUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        m5 m5Var = new m5(v16.getContext());
        bz4.a.f18829a.b(14);
        m5Var.a(v16, new w0(this, v16), new x0(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new c(viewInflate);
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
        c cVar = (c) holder;
        yy4.d dVar = (yy4.d) getItem(i16);
        cVar.f207078m.setImageResource(dVar.f440585k);
        String str = dVar.f440584j;
        TextView textView = cVar.f207079n;
        textView.setText(str);
        xy4.n nVar = this.f207057r;
        holder.h(textView, nVar != null ? nVar.f428438g : null);
    }
}
