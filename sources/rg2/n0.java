package rg2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.kt;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.r9;
import qb2.t9;
import qb2.x9;
import qb2.y9;
import sf2.j5;
import wq4.ac2;
import wq4.d22;
import wq4.w21;

/* loaded from: classes9.dex */
public final class n0 implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f345755a;

    public n0(z1 z1Var) {
        this.f345755a = z1Var;
    }

    @Override // rg2.j
    public void a(int i16, com.tencent.mm.protobuf.g gVar, int i17, di5.l gciListener) {
        kotlin.jvm.internal.o.g(gciListener, "gciListener");
        int i18 = i17 > 0 ? i17 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "loadData: InnerAdapterLinkOutsideOperator, containerId=" + i16 + ", pullType=" + i18 + ", containerNextPagePullType=" + i17, null);
        qh2.o oVar = qh2.o.f337059a;
        qh2.o.f337068j = true;
        z1.t(this.f345755a, false, i16, i18, 0L, gciListener, null, null, null, x61.b0.CTRL_INDEX, null);
    }

    @Override // rg2.j
    public void b(j5 feed, int i16, JSONObject jsonObject) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        bh2.l lVar = bh2.l.f15935a;
        z1 z1Var = this.f345755a;
        MMActivity mMActivity = z1Var.f345863a;
        ac2 ac2Var = z1Var.f345901y;
        lVar.a(mMActivity, i16, feed, jsonObject, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (128 & 32) != 0 ? 0 : 0, (128 & 64) != 0 ? 0 : 0, (128 & 128) != 0 ? true : z1Var.s());
        z1Var.f(jsonObject, feed);
    }

    @Override // rg2.j
    public FinderParentRecyclerView c() {
        FinderParentRecyclerView finderParentRecyclerView = this.f345755a.f345881j;
        if (finderParentRecyclerView != null) {
            return finderParentRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    @Override // rg2.j
    public void d(Bundle chnlExtraBundle, j5 j5Var) {
        kotlin.jvm.internal.o.g(chnlExtraBundle, "chnlExtraBundle");
        z1.a(this.f345755a, j5Var, chnlExtraBundle);
    }

    @Override // rg2.j
    public int e() {
        d22 d22Var;
        ac2 ac2Var = this.f345755a.f345901y;
        if (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) {
            return 0;
        }
        return d22Var.getInteger(1);
    }

    @Override // rg2.j
    public com.tencent.mm.protobuf.g f() {
        ac2 ac2Var = this.f345755a.f345901y;
        if (ac2Var != null) {
            return ac2Var.getByteString(6);
        }
        return null;
    }

    @Override // rg2.j
    public ac2 g() {
        return this.f345755a.f345901y;
    }

    @Override // rg2.j
    public void h(y9 option, int i16, ug2.f0 item) throws Resources.NotFoundException {
        r9 r9Var;
        x9 x9Var;
        kotlin.jvm.internal.o.g(option, "option");
        kotlin.jvm.internal.o.g(item, "item");
        z1 z1Var = this.f345755a;
        if (kotlin.jvm.internal.o.b((j5) ph5.n0.Y(z1Var.f345887m, i16), item)) {
            z1Var.f345887m.remove(i16);
            tg2.h hVar = z1Var.f345889n;
            if (hVar != null) {
                hVar.notifyItemRemoved(i16);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "commitNpsCardOption: " + option + " pos=" + i16, null);
        try {
            r9Var = item.f372844e;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveEntranceFragmentViewCallback", "commitNpsCardOption: " + e16, null);
        }
        if (r9Var != null && (x9Var = r9Var.f334872c) != null) {
            t9 t9Var = item.f372845f;
            if (t9Var != null) {
                t9Var.c(x9Var);
            }
            t9 t9Var2 = item.f372845f;
            if (t9Var2 != null) {
                t9Var2.b(x9Var, ph5.b0.c(option));
            }
            x9 x9Var2 = option.f335164c;
            if (x9Var2 == null) {
                item.a(z1Var.f345863a, i16);
                return;
            }
            MMActivity mMActivity = z1Var.f345863a;
            kotlin.jvm.internal.o.e(x9Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.FinderLiveQcPollQuestion");
            com.tencent.mm.plugin.finder.live.widget.d0.J(new kt(mMActivity, x9Var2, new k0(item), new l0(item, z1Var, i16), new m0(item, z1Var, i16)), null, false, 0, 7, null);
            try {
                t9 t9Var3 = item.f372845f;
                if (t9Var3 != null) {
                    kotlin.jvm.internal.o.e(x9Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.FinderLiveQcPollQuestion");
                    t9Var3.d(x9Var2);
                }
                item.c(z1Var.f345863a);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveEntranceFragmentViewCallback", "onDismissedWithoutResponse: " + e17, null);
            }
        }
    }

    @Override // rg2.j
    public boolean i() {
        return this.f345755a.s();
    }

    @Override // rg2.j
    public void j(boolean z16) {
        FinderParentRecyclerView finderParentRecyclerView = this.f345755a.f345881j;
        if (finderParentRecyclerView != null) {
            finderParentRecyclerView.setCanScrollVertically(z16);
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    @Override // rg2.j
    public boolean k() {
        return ((r00.i) ((ac.e) bv4.n0.c(ac.e.class))).fa();
    }

    @Override // rg2.j
    public w21 l() {
        this.f345755a.getClass();
        return null;
    }

    @Override // rg2.j
    public JSONObject m(View view, int i16, j5 feed) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        bh2.l lVar = bh2.l.f15935a;
        z1 z1Var = this.f345755a;
        MMActivity mMActivity = z1Var.f345863a;
        ac2 ac2Var = z1Var.f345901y;
        JSONObject jSONObjectD = lVar.d(mMActivity, i16, feed, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (176 & 16) != 0 ? 0 : 0, (176 & 32) != 0 ? 0 : 0, (176 & 64) != 0 ? true : z1Var.s(), (176 & 128) != 0);
        z1Var.f(jSONObjectD, feed);
        return jSONObjectD;
    }
}
