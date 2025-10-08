package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class g10 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m10 f126413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126414e;

    public g10(m10 m10Var, BaseFinderFeed baseFinderFeed) {
        this.f126413d = m10Var;
        this.f126414e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        m10 m10Var;
        com.tencent.mm.plugin.finder.assist.v4 v4Var;
        RecyclerView recyclerView;
        g42.d dVarR;
        g4Var.clear();
        com.tencent.mm.plugin.finder.assist.v4 v4Var2 = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        m10 m10Var2 = this.f126413d;
        Activity context = m10Var2.getContext();
        BaseFinderFeed baseFinderFeed = this.f126414e;
        com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var2, context, baseFinderFeed, 0, new e10(g4Var, baseFinderFeed, m10Var2), new f10(g4Var), 4, null);
        boolean z16 = h4VarM.f96714a;
        boolean z17 = h4VarM.f96715b;
        String str = h4VarM.f96718e;
        String str2 = h4VarM.f96719f;
        BaseFinderFeed baseFinderFeed2 = this.f126414e;
        if (baseFinderFeed2.getFeedObject().isNativeDramaFeedNotFree()) {
            v4Var2.p(m10Var2.getContext(), h4VarM, g4Var, this.f126414e, 6);
            return;
        }
        if (h4VarM.f96722i || baseFinderFeed2.getFeedObject().isPrivate()) {
            m10Var = m10Var2;
            v4Var = v4Var2;
        } else {
            m10Var = m10Var2;
            v4Var = v4Var2;
            g4Var.j(102, str, R.raw.finder_icons_filled_share, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35342m), z16);
        }
        if (!h4VarM.f96723j && !baseFinderFeed2.getFeedObject().isPrivate()) {
            g4Var.j(103, str2, R.raw.bottomsheet_icon_moment, 0, z17);
        }
        v4Var.k(m10Var.getContext(), g4Var, baseFinderFeed2);
        v4Var.E(g4Var, h4VarM);
        if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.O().p()).intValue() == 1 && !h4VarM.f96724k) {
            g4Var.j(104, m10Var.getContext().getString(R.string.c__), R.raw.bottomsheet_icon_fav, 0, h4VarM.f96726m);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.og((fk2.f3) mVarC, m10Var.getContext(), false, baseFinderFeed2.getItemId(), h4VarM.f96726m, 2, null);
        }
        v4Var.m(m10Var.getContext(), g4Var, baseFinderFeed2);
        v4Var.D(m10Var.getContext(), g4Var, baseFinderFeed2);
        v4Var.A(m10Var.getContext(), g4Var, baseFinderFeed2);
        v4Var.v(m10Var.getContext(), g4Var, baseFinderFeed2);
        v4Var.u(m10Var.getContext(), baseFinderFeed2, g4Var);
        v4Var.F(m10Var.getContext(), baseFinderFeed2, g4Var);
        Activity context2 = m10Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3();
        int i16 = m10Var.f127066f;
        lf0.g gVar = new lf0.g();
        gVar.h("ref_eid", i16 == 1 ? "forward" : "tridot");
        fk2.p5 p5Var = fk2.p5.f230556a;
        p5Var.d(al2VarJ3, "delete", false, gVar);
        p5Var.d(al2VarJ3, m10Var.f127066f != 1 ? "tridot" : "forward", true, new lf0.g());
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long itemId = baseFinderFeed2.getItemId();
        Activity context3 = m10Var.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context3).a(jz.class) : null;
        f3Var.Ca(itemId, jzVar != null ? jzVar.f126830m : 0);
        Activity context4 = m10Var.getContext();
        kotlin.jvm.internal.o.g(context4, "context");
        jz jzVar2 = context4 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context4).a(jz.class) : null;
        if (jzVar2 != null && (dVarR = pp2.k9.R(jzVar2, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, baseFinderFeed2.getItemId()));
        }
        fk2.n3.f230498a.a(g4Var);
        if (g4Var.z()) {
            com.tencent.mm.plugin.finder.view.xh xhVar = m10Var.f127064d;
            TextView textView = xhVar != null ? xhVar.f125331n : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.view.xh xhVar2 = m10Var.f127064d;
            recyclerView = xhVar2 != null ? xhVar2.f125325h : null;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        com.tencent.mm.plugin.finder.view.xh xhVar3 = m10Var.f127064d;
        TextView textView2 = xhVar3 != null ? xhVar3.f125331n : null;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.view.xh xhVar4 = m10Var.f127064d;
        recyclerView = xhVar4 != null ? xhVar4.f125325h : null;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        m10.B3(m10Var, g4Var);
    }
}
