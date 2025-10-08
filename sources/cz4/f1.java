package cz4;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.d6;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public final class f1 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r, reason: collision with root package name */
    public xy4.n f207103r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemMusicUIC", "onItemClick", null);
        G3();
        bz4.a.d(bz4.a.f18829a, 4, 0, 0, 6, null);
        if (i9.SessionMusic.k(v16.getContext(), null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemMusicUIC", "go to music " + item.f440592d, null);
            i8 i8VarN = sn0.g0.U0.n(item.f440597i, item.f440592d);
            d6.f188462a.c(getActivity(), i8VarN, rn0.q.u(i8VarN != null ? i8VarN.j() : null));
        }
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemMusicUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.fgu), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207103r == null) {
            this.f207103r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207103r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemMusicUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        m5 m5Var = new m5(v16.getContext());
        bz4.a.f18829a.b(14);
        m5Var.a(v16, new b1(this, v16), new c1(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new v1(viewInflate);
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
        v1 v1Var = (v1) holder;
        yy4.e eVar = (yy4.e) getItem(i16);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        Bitmap bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(null, eVar.f440588l, is4.a.g(getActivity()), false);
        ImageView imageView = v1Var.f207253m;
        if (bitmapE0 == null || bitmapE0.isRecycled()) {
            Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(eVar.f440586j, 1, is4.a.g(getActivity()));
            if (bitmapGa == null || bitmapGa.isRecycled()) {
                imageView.setImageResource(R.raw.app_attach_file_icon_webpage);
            } else {
                imageView.setImageBitmap(bitmapGa);
            }
        } else {
            imageView.setImageBitmap(bitmapE0);
        }
        String str = eVar.f440587k;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        TextView textView = v1Var.f207254n;
        textView.setText(str);
        xy4.n nVar = this.f207103r;
        holder.h(textView, nVar != null ? nVar.f428438g : null);
    }
}
