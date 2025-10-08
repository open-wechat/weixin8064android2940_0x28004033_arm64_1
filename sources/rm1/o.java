package rm1;

import android.app.Dialog;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.l93;
import wq4.zr;

/* loaded from: classes4.dex */
public final class o implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347058a;

    public o(CardHomePageNewUI cardHomePageNewUI) {
        this.f347058a = cardHomePageNewUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardHomePageNewUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        CardHomePageNewUI cardHomePageNewUI = this.f347058a;
        Dialog dialog = cardHomePageNewUI.M;
        if (dialog != null) {
            dialog.dismiss();
        }
        cardHomePageNewUI.N = null;
        ViewGroup viewGroup = cardHomePageNewUI.f89809p;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("mLoadingView2");
            throw null;
        }
        viewGroup.setVisibility(8);
        cardHomePageNewUI.B = false;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            cardHomePageNewUI.F = 0;
            if (cardHomePageNewUI.A) {
                cardHomePageNewUI.A = false;
            }
            um1.a0.q(cardHomePageNewUI, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 31);
            return oh5.f0.f319900a;
        }
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        l93 l93Var = (l93) fVar2;
        m2.j("MicroMsg.CardHomePageNewUI", "retCode: %s", Integer.valueOf(l93Var.f403860d));
        if (l93Var.f403860d == 0) {
            cardHomePageNewUI.f89810q = l93Var.f403862f;
            cardHomePageNewUI.f89812s = l93Var.f403863g == 1;
            ArrayList arrayList = cardHomePageNewUI.G;
            arrayList.clear();
            zr zrVar = l93Var.f403870q;
            if (zrVar != null) {
                arrayList.addAll(zrVar.f416345d);
            }
            if (!x8.K0(l93Var.f403867n)) {
                cardHomePageNewUI.f89813t = l93Var.f403867n;
            }
            if (cardHomePageNewUI.f89812s) {
                LoadMoreRecyclerView loadMoreRecyclerView = cardHomePageNewUI.f89806m;
                if (loadMoreRecyclerView == null) {
                    kotlin.jvm.internal.o.o("mRecyclerView");
                    throw null;
                }
                loadMoreRecyclerView.k1(false);
                cardHomePageNewUI.I = l93Var.f403866m;
                cardHomePageNewUI.Q6();
            } else {
                LoadMoreRecyclerView loadMoreRecyclerView2 = cardHomePageNewUI.f89806m;
                if (loadMoreRecyclerView2 == null) {
                    kotlin.jvm.internal.o.o("mRecyclerView");
                    throw null;
                }
                loadMoreRecyclerView2.k1(true);
            }
            if (cardHomePageNewUI.A || cardHomePageNewUI.L) {
                cardHomePageNewUI.f89815v.clear();
                cardHomePageNewUI.f89816w.clear();
                cardHomePageNewUI.f89814u.clear();
                cardHomePageNewUI.f89818y = null;
                if (cardHomePageNewUI.A) {
                    cardHomePageNewUI.A = false;
                }
                cardHomePageNewUI.L = false;
            } else {
                l93Var.f403871r = null;
            }
            cardHomePageNewUI.R6(l93Var.f403864h, l93Var.f403865i, l93Var.f403871r);
            LoadMoreRecyclerView loadMoreRecyclerView3 = cardHomePageNewUI.f89806m;
            if (loadMoreRecyclerView3 == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            c2 adapter = loadMoreRecyclerView3.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            if (cardHomePageNewUI.A) {
                cardHomePageNewUI.A = false;
            }
            um1.a0.r(cardHomePageNewUI, l93Var.f403861e);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 31);
        }
        if (l93Var.f403868o != 1) {
            return fVar2;
        }
        cardHomePageNewUI.L = true;
        cardHomePageNewUI.f89810q = 0;
        cardHomePageNewUI.F = l93Var.f403869p;
        cardHomePageNewUI.P6();
        return fVar2;
    }
}
