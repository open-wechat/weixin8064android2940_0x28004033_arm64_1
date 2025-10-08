package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class i extends s {

    /* renamed from: p */
    public final wu0.g f189927p;

    public i(Context context) {
        super(context);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417280a = true;
        this.f189927p = fVar.a();
    }

    @Override // ox4.e
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryListPresenter", "[loadData] isFirst:%s", Boolean.valueOf(z16));
        ox4.f fVar = this.f189997f;
        if (fVar != null) {
            fVar.O(z16);
        }
        zc1.y yVar = (zc1.y) bv4.n0.c(zc1.y.class);
        zc1.e eVar = (zc1.e) yVar;
        synchronized (eVar) {
            eVar.f443485f = false;
            eVar.f443486g = false;
            eVar.f443483d.clear();
            eVar.f443484e.clear();
        }
        String str = this.f189996e;
        b bVar = new b(this, z16);
        zc1.e eVar2 = (zc1.e) yVar;
        synchronized (eVar2) {
            if (eVar2.f443485f) {
                eVar2.f443484e.add(bVar);
                return;
            }
            if (eVar2.f443486g) {
                bVar.a(eVar2.f443483d);
                return;
            }
            eVar2.f443485f = true;
            eVar2.f443484e.add(bVar);
            ((rd5.t0) rd5.t0.f344539d).h(new zc1.d(eVar2, str), "HistoryLoadData");
        }
    }

    @Override // ox4.e
    public String b() {
        return this.f189995d.getString(R.string.icc);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 c(ViewGroup viewGroup, int i16) {
        return new h(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.i_, viewGroup, false));
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void d(h3 h3Var, int i16, int i17) {
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public h3 e(ViewGroup viewGroup, int i16) {
        return null;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.j0
    public void f(com.tencent.mm.ui.chatting.adapter.e0 e0Var, int i16, int i17) {
        h hVar = (h) e0Var;
        g gVar = (g) i(i16);
        rn0.a aVar = (rn0.a) gVar.f189905k.x(rn0.a.class);
        if (aVar == null || aVar.f347182v != 1) {
            hVar.f189917m.setVisibility(8);
        } else {
            hVar.f189917m.setVisibility(0);
        }
        String str = gVar.f189907m;
        boolean zK0 = x8.K0(str);
        wu0.g gVar2 = this.f189927p;
        String str2 = gVar.f189908n;
        if (zK0) {
            hVar.f189918n.setVisibility(8);
            vu0.a.b().h(str2, hVar.f189916i, gVar2);
            return;
        }
        hVar.f189918n.setVisibility(0);
        TextView textView = hVar.f186760g;
        CharSequence text = textView.getText();
        TextView textView2 = hVar.f189918n;
        textView2.setText(text);
        textView.setText(str);
        hVar.h(textView2, this.f189998g.f186798e);
        String str3 = gVar.f189909o;
        if (x8.K0(str3)) {
            vu0.a.b().h(str2, hVar.f189916i, gVar2);
        } else {
            wt0.d0.f417016a.n(new f(this, hVar, gVar), str3, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(45, 45));
        }
    }

    @Override // ox4.e
    public String g() {
        return this.f189995d.getString(R.string.icc);
    }

    @Override // ox4.e
    public int getType() {
        return 33;
    }

    @Override // ox4.e
    public com.tencent.mm.ui.chatting.adapter.i0 h() {
        return new e(this);
    }

    public final void m(g gVar, String str) {
        String strB = pz4.x0.b(sn0.g0.ch(this.f189996e, gVar.f186767d));
        if (x8.K0(strB) || !pz4.x0.a(str, strB)) {
            return;
        }
        rn0.q qVar = gVar.f189905k;
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (aVar == null) {
            aVar = new rn0.a();
            qVar.f(aVar);
        }
        aVar.P = strB;
    }
}
