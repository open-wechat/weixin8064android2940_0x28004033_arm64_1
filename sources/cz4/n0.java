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
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public final class n0 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r */
    public xy4.n f207195r;

    /* renamed from: s */
    public final wu0.g f207196s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(a3.f181960a, 50);
        int iB2 = is4.a.b(a3.f181960a, 50);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417280a = true;
        this.f207196s = fVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    @Override // xy4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B2(android.view.View r22, int r23, yy4.f r24) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.n0.B2(android.view.View, int, yy4.f):void");
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("FTSMultiItemAppBrandUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.fgs), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207195r == null) {
            this.f207195r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207195r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("FTSMultiItemAppBrandUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.b(14);
        new m5(v16.getContext()).a(v16, new j0(this, v16), new k0(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a(viewInflate);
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
        rn0.a aVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        yy4.a aVar2 = (yy4.a) getItem(i16);
        a aVar3 = (a) holder;
        rn0.q qVar = aVar2.f440577k;
        if (qVar != null && (aVar = (rn0.a) qVar.x(rn0.a.class)) != null && aVar.f347182v == 1) {
            aVar3.f207038n.setVisibility(0);
        }
        boolean zK0 = x8.K0(aVar2.f440579m);
        wu0.g gVar = this.f207196s;
        ImageView imageView = aVar3.f207037m;
        TextView textView = aVar3.f207039o;
        if (zK0) {
            textView.setVisibility(8);
            vu0.a.b().h(aVar2.f440580n, imageView, gVar);
            return;
        }
        textView.setVisibility(0);
        textView.setText(aVar2.f440591c);
        holder.f428431h.setText(aVar2.f440579m);
        xy4.n nVar = this.f207195r;
        holder.h(textView, nVar != null ? nVar.f428438g : null);
        if (x8.K0(aVar2.f440581o)) {
            vu0.a.b().h(aVar2.f440580n, imageView, gVar);
        } else {
            wt0.d0.f417016a.n(new i0(holder, aVar2, this), aVar2.f440581o, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(45, 45));
        }
    }
}
