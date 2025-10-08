package bm2;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.kd0;
import g32.i4;
import java.util.LinkedList;
import nt0.kc;
import wq4.as2;
import wq4.bs2;
import wq4.kd;

/* loaded from: classes2.dex */
public final class i extends n1 implements l0 {

    /* renamed from: d */
    public final o f17000d;

    /* renamed from: e */
    public u0 f17001e;

    /* renamed from: f */
    public final fm2.c f17002f;

    public i(fm2.c unsentComment, em2.b uniEntityItem) {
        kotlin.jvm.internal.o.g(unsentComment, "unsentComment");
        kotlin.jvm.internal.o.g(uniEntityItem, "uniEntityItem");
        as2 as2Var = new as2();
        this.f17002f = unsentComment;
        l lVar = new l();
        lVar.f66574a = as2Var;
        bs2 bs2Var = new bs2();
        bs2Var.BaseResponse = new kd();
        lVar.f66575b = bs2Var;
        lVar.f66582i = 30000;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunicomment";
        lVar.f66577d = 6964;
        this.f17000d = lVar.a();
        as2Var.f395061f = uniEntityItem.f222080a;
        as2Var.f395062g = uniEntityItem.f222081b;
        as2Var.f395076x = null;
        as2Var.f395059d = i4.f235504a.a(6964);
        as2Var.f395068p = 1;
        as2Var.f395069q = unsentComment.field_scene == 1 ? 3 : 2;
        as2Var.f395065m = unsentComment.j();
        long jQ0 = unsentComment.Q0();
        long jL0 = unsentComment.L0();
        as2Var.f395066n = jQ0;
        as2Var.f395067o = jL0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f17001e = u0Var;
        return dispatch(sVar, this.f17000d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6964;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        fm2.c cVar = this.f17002f;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f17000d.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUniCommentResponse");
            cVar.D0().setCreatetime(kc.a() / 1000);
            cVar.D0().setCommentId(((bs2) fVar).f395896d);
            LinkedList linkedList = cVar.Q;
            if (linkedList != null) {
                linkedList.clear();
            }
            cVar.field_state = 2;
        } else {
            cVar.field_state = 1;
        }
        fm2.h.f231783f.a().x0(cVar.field_feedId, cVar.y0(), cVar.field_localCommentId, kd0.P, cVar);
        u0 u0Var = this.f17001e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
