package bm2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import defpackage.t;
import ia0.f1;
import ja0.k0;
import java.util.LinkedList;
import nt0.kc;
import r44.f0;
import tw4.u7;
import wq4.as2;
import wq4.bs2;
import wq4.kd;

/* loaded from: classes2.dex */
public final class h extends n1 implements l0 {

    /* renamed from: d */
    public final em2.a f16996d;

    /* renamed from: e */
    public final o f16997e;

    /* renamed from: f */
    public u0 f16998f;

    /* renamed from: g */
    public final fm2.a f16999g;

    public h(fm2.a unsentComment, em2.a uniEntityItem) {
        kotlin.jvm.internal.o.g(unsentComment, "unsentComment");
        kotlin.jvm.internal.o.g(uniEntityItem, "uniEntityItem");
        this.f16996d = uniEntityItem;
        as2 as2Var = new as2();
        this.f16999g = unsentComment;
        l lVar = new l();
        lVar.f66574a = as2Var;
        bs2 bs2Var = new bs2();
        bs2Var.BaseResponse = new kd();
        lVar.f66575b = bs2Var;
        lVar.f66582i = 30000;
        lVar.f66576c = "/cgi-bin/micromsg-bin/statuscomment";
        lVar.f66577d = 9704;
        this.f16997e = lVar.a();
        as2Var.f395061f = "";
        as2Var.f395062g = uniEntityItem.f222073a;
        as2Var.f395074v = uniEntityItem.f222074b;
        as2Var.f395060e = String.valueOf(kc.c());
        as2Var.f395076x = null;
        as2Var.f395068p = 1;
        as2Var.f395069q = unsentComment.field_scene == 1 ? 3 : 2;
        as2Var.f395065m = unsentComment.j();
        as2Var.f395073u = kc.c();
        long jJ0 = unsentComment.J0();
        long replyCommentId = unsentComment.D0().getReplyCommentId();
        as2Var.f395066n = jJ0;
        as2Var.f395067o = replyCommentId;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f16998f = u0Var;
        StringBuilder sb6 = new StringBuilder("doScene: username=");
        em2.a aVar = this.f16996d;
        sb6.append(aVar.f222074b);
        sb6.append(", statusId=");
        sb6.append(aVar.f222073a);
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusToComment", sb6.toString(), null);
        k0 k0Var = (k0) n0.c(k0.class);
        String str = aVar.f222073a;
        ((f1) k0Var).getClass();
        boolean z16 = false;
        if (!x8.K0(str)) {
            j54.a aVarH = f0.f341985a.H();
            kotlin.jvm.internal.o.d(str);
            b64.f fVarR = aVarH.r(str);
            if (fVarR != null && (fVarR.F0() & 64) != 0) {
                z16 = true;
            }
        }
        if (!z16) {
            Context context = a3.f181960a;
            u7.m(context, context.getString(R.string.jwk));
        }
        return dispatch(sVar, this.f16997e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 9704;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kd kdVar;
        o oVar = this.f16997e;
        fm2.a aVar = this.f16999g;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUniCommentResponse");
            aVar.D0().setCreatetime(kc.a() / 1000);
            aVar.D0().setCommentId(((bs2) fVar).f395896d);
            LinkedList linkedList = aVar.N;
            if (linkedList != null) {
                linkedList.clear();
            }
            aVar.field_state = 2;
        } else {
            aVar.field_state = 1;
        }
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        bs2 bs2Var = fVar2 instanceof bs2 ? (bs2) fVar2 : null;
        if (bs2Var != null && (kdVar = bs2Var.BaseResponse) != null && kdVar.f403044d == -10101) {
            em2.a aVar2 = aVar.M;
            if (aVar2 != null) {
                fl2.a.f231309a.a(aVar2.f222074b, aVar2.f222073a, aVar2.f222075c);
            }
            Context context = a3.f181960a;
            u7.m(context, context.getString(R.string.jwi));
        }
        t.f360018f.a().x0(aVar.field_feedId, aVar.y0(), aVar.field_localCommentId, 2, aVar);
        u0 u0Var = this.f16998f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
