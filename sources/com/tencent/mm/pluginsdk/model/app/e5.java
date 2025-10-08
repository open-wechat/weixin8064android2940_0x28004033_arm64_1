package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import wq4.km5;
import wq4.lm5;

/* loaded from: classes7.dex */
public class e5 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ d f178649d;

    /* renamed from: e */
    public final /* synthetic */ i8 f178650e;

    /* renamed from: f */
    public final /* synthetic */ long f178651f;

    /* renamed from: g */
    public final /* synthetic */ String f178652g;

    /* renamed from: h */
    public final /* synthetic */ String f178653h;

    /* renamed from: i */
    public final /* synthetic */ j5 f178654i;

    public e5(j5 j5Var, d dVar, i8 i8Var, long j16, String str, String str2) {
        this.f178654i = j5Var;
        this.f178649d = dVar;
        this.f178650e = i8Var;
        this.f178651f = j16;
        this.f178652g = str;
        this.f178653h = str2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(n1Var.getType());
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        objArr[3] = str == null ? "" : str;
        objArr[4] = Long.valueOf(this.f178649d.field_msgInfoId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SceneAppMsg", "sendFileUploadMsgCallback type:%d errType:%d errCode:%d errMsg:%s msgId:%s", objArr);
        km5 km5Var = (km5) oVar.f66620a.f66594a;
        if (km5Var != null) {
            String str2 = km5Var.f403259e;
            i8 i8Var = this.f178650e;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
            sb6.append('_');
            sb6.append(i8Var != null ? Long.valueOf(i8Var.getCreateTime()) : null);
            if (x8.D0(str2, sb6.toString())) {
                if (i16 == 0 && i17 == 0) {
                    lm5 lm5Var = (lm5) oVar.f66621b.f66604a;
                    if (lm5Var != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SceneAppMsg", "FileUploadToken:%s NewMsgId:%s msgId:%s", lm5Var.f404240d, Long.valueOf(lm5Var.f404241e), km5Var.f403259e);
                        d dVar = this.f178649d;
                        i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
                        if (i8VarCh.getMsgId() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SceneAppMsg", "sendFileUploadMsgCallback msg:%s no exist!", km5Var.f403259e);
                            return 0;
                        }
                        rn0.q qVarU = rn0.q.u(i8VarCh.j());
                        tn0.b bVar = new tn0.b();
                        String str3 = lm5Var.f404240d;
                        kotlin.jvm.internal.o.g(str3, "<set-?>");
                        bVar.f365971c = str3;
                        bVar.f365970b = lm5Var.f404241e;
                        qVarU.f(bVar);
                        i8VarCh.g1(rn0.q.t(qVarU, null, null));
                        i8VarCh.C1(2);
                        i8VarCh.v1(lm5Var.f404241e);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
                        ((rd5.t0) rd5.t0.f344539d).g(new vz4.x(qVarU, i8VarCh, 1));
                        this.f178654i.e(this.f178649d, i8VarCh, this.f178651f, this.f178652g, this.f178653h);
                    }
                } else {
                    t0.N(this.f178649d.systemRowid, ms.a.c(i17, i16, str, n1Var.getType()));
                }
            }
        }
        return 0;
    }
}
