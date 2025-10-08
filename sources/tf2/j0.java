package tf2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import fk2.f3;
import tw4.u7;
import wq4.bb2;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class j0 implements u0 {

    /* renamed from: d */
    public final Context f364219d;

    /* renamed from: e */
    public bb2 f364220e;

    public j0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f364219d = context;
    }

    public final void a(FinderObject finderObject) {
        bb2 bb2Var = this.f364220e;
        Context context = this.f364219d;
        if (bb2Var != null) {
            u7.makeText(context, R.string.cn0, 0).show();
        } else {
            u7.makeText(context, R.string.cmz, 0).show();
        }
        ((f3) n0.c(f3.class)).Me(context, 2, 4, finderObject != null ? Integer.valueOf(finderObject.getFollow_feed_count()) : null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = false;
        if (n1Var != null && n1Var.getType() == 7289) {
            z16 = true;
        }
        if (z16) {
            v0 reqResp = n1Var.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
            if (fVar instanceof ic2) {
            }
        }
    }
}
