package lc2;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.d2;
import dz0.pa;
import kotlin.jvm.internal.o;
import nz.r;
import wq4.ew1;
import wq4.ic2;

/* loaded from: classes.dex */
public final class j extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297460f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public void a(ic2 response) {
        o.g(response, "response");
        this.f297457e = response;
        ew1 ew1Var = (ew1) response.getCustom(31);
        if (ew1Var != null) {
            boolean z16 = ew1Var.getBoolean(3);
            ViewGroup viewGroup = this.f297456d;
            if (!z16) {
                viewGroup.setVisibility(8);
                return;
            }
            if (!this.f297460f) {
                this.f297460f = true;
                z3 z3Var = z3.f97244a;
                String strB = b();
                ((mz.m) ((r) n0.c(r.class))).getClass();
                z3Var.a(strB, "", fx1.b.c(), "person_page_buy", "");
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
        FinderJumpInfo finderJumpInfo;
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_buy", "");
        Intent intent = new Intent();
        ic2 ic2Var = this.f297457e;
        if (ic2Var != null && (finderJumpInfo = (FinderJumpInfo) ic2Var.getCustom(37)) != null) {
            intent.putExtra("KEY_PURCHASE_PAY_MIC_COURSE_JUMP_INTENT", finderJumpInfo.toByteArray());
        }
        pa paVar = (pa) n0.c(pa.class);
        Context context = this.f297456d.getContext();
        o.f(context, "getContext(...)");
        ic2 ic2Var2 = this.f297457e;
        int integer = ic2Var2 != null ? ic2Var2.getInteger(29) : 0;
        ic2 ic2Var3 = this.f297457e;
        int integer2 = ic2Var3 != null ? ic2Var3.getInteger(12) : 0;
        ic2 ic2Var4 = this.f297457e;
        int integer3 = ic2Var4 != null ? ic2Var4.getInteger(33) : 0;
        ic2 ic2Var5 = this.f297457e;
        int integer4 = ic2Var5 != null ? ic2Var5.getInteger(35) : 0;
        ic2 ic2Var6 = this.f297457e;
        int integer5 = ic2Var6 != null ? ic2Var6.getInteger(36) : 0;
        ((d2) paVar).getClass();
        ((j0) n0.c(j0.class)).se(context, intent, integer, integer2, integer3, integer4, integer5);
    }
}
