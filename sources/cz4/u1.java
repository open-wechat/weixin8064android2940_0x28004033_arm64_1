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
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public final class u1 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r */
    public xy4.n f207249r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:499:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0945  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x095b  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:753:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0880 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // xy4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B2(android.view.View r31, int r32, yy4.f r33) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 2596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.u1.B2(android.view.View, int, yy4.f):void");
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg. FTSMultiItemUrlUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.fgx), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207249r == null) {
            this.f207249r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207249r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    public boolean J3(int i16) {
        return i16 == 5 || i16 == 7 || i16 == 27 || i16 == 26 || i16 == 97 || i16 == 15 || i16 == 4 || i16 == 68 || i16 == 119 || i16 == 120;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg. FTSMultiItemUrlUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        m5 m5Var = new m5(v16.getContext());
        bz4.a.f18829a.b(14);
        m5Var.a(v16, new q1(this, v16), new r1(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new w2(viewInflate);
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
        yy4.j jVar = (yy4.j) getItem(i16);
        if (x8.K0("") || !x8.K0(jVar.f440616k)) {
            ((w2) holder).f207276n.setVisibility(8);
        } else {
            TextView textView = ((w2) holder).f207276n;
            textView.setVisibility(0);
            textView.setText("");
        }
        w2 w2Var = (w2) holder;
        String str = jVar.f440616k;
        String str2 = str != null ? str : "";
        TextView textView2 = w2Var.f207277o;
        textView2.setText(str2);
        xy4.n nVar = this.f207249r;
        holder.h(textView2, nVar != null ? nVar.f428438g : null);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        Bitmap bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(null, jVar.f440617l, is4.a.g(getActivity()), false);
        ImageView imageView = w2Var.f207275m;
        if (bitmapE0 != null && !bitmapE0.isRecycled()) {
            imageView.setImageBitmap(bitmapE0);
            return;
        }
        Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(jVar.f440615j, 1, is4.a.g(getActivity()));
        boolean z16 = jVar.f440618m;
        String strB = vj.c.b(jVar.f440617l, 4, z16);
        if (bitmapGa != null && !bitmapGa.isRecycled()) {
            imageView.setImageBitmap(bitmapGa);
            return;
        }
        int i18 = z16 ? 4 : 0;
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.color.i1;
        fVar.f417282c = true;
        fVar.f417285f = au.a.b(strB);
        int iB = is4.a.b(a3.f181960a, 50);
        int iB2 = is4.a.b(a3.f181960a, 50);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417305z = new xp4.m0(i18);
        fVar.A = new xp4.v(i18);
        fVar.f417280a = true;
        vu0.a.b().h(strB, imageView, fVar.a());
    }
}
