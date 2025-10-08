package lc2;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import kotlin.jvm.internal.o;
import nz.r;
import wq4.ew1;
import wq4.ic2;
import x52.c2;

/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297459f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public void a(ic2 response) {
        o.g(response, "response");
        this.f297457e = response;
        ew1 ew1Var = (ew1) response.getCustom(31);
        if (ew1Var != null) {
            boolean z16 = ew1Var.getBoolean(2);
            ViewGroup viewGroup = this.f297456d;
            if (!z16) {
                viewGroup.setVisibility(8);
                return;
            }
            if (!this.f297459f) {
                this.f297459f = true;
                z3 z3Var = z3.f97244a;
                String strB = b();
                ((mz.m) ((r) n0.c(r.class))).getClass();
                z3Var.a(strB, "", fx1.b.c(), "person_page_product_orderid", "");
            }
            viewGroup.setVisibility(0);
        }
    }

    @Override // lc2.g
    public int c() {
        return 8;
    }

    @Override // lc2.g
    public void d() {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_product_orderid", "");
        Intent intent = new Intent();
        intent.putExtra("ORDER_FROM_SCENE", 1);
        int iIntValue = ((Number) c2.f420104a.a().p()).intValue();
        ViewGroup viewGroup = this.f297456d;
        if (iIntValue == 0) {
            ki2.h hVar = ki2.h.f289923a;
            Context context = viewGroup.getContext();
            o.f(context, "getContext(...)");
            hVar.b(context, intent);
            return;
        }
        ki2.h hVar2 = ki2.h.f289923a;
        Context context2 = viewGroup.getContext();
        o.f(context2, "getContext(...)");
        ic2 ic2Var = this.f297457e;
        hVar2.a(context2, ic2Var != null ? (FinderJumpInfo) ic2Var.getCustom(32) : null, 3);
    }
}
