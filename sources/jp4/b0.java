package jp4;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import hu0.g2;
import hu0.j1;
import nt0.kc;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b0 implements g2 {

    /* renamed from: a */
    public final /* synthetic */ c0 f281839a;

    public b0(c0 c0Var) {
        this.f281839a = c0Var;
    }

    @Override // hu0.g2
    public void a(j1 j1Var) {
        f0 f0Var;
        f0 f0Var2;
        c0 c0Var = this.f281839a;
        if (c0Var.f281844i) {
            if (j1Var != null) {
                String strL = c0Var.l();
                StringBuilder sb6 = new StringBuilder("onApplyFileId fileId:");
                CdnLogic.ApplyFileidResult applyFileidResult = j1Var.f264999g;
                sb6.append(applyFileidResult != null ? applyFileidResult.fileId : null);
                sb6.append(", aesKey:");
                CdnLogic.ApplyFileidResult applyFileidResult2 = j1Var.f264999g;
                sb6.append(applyFileidResult2 != null ? applyFileidResult2.aesKey : null);
                m2.j(strL, sb6.toString(), null);
                CdnLogic.ApplyFileidResult applyFileidResult3 = j1Var.f264999g;
                f0Var = f0.f319900a;
                if (applyFileidResult3 != null) {
                    bn4.b bVarK = c0Var.k();
                    bn4.a aVar = (bn4.a) bVarK.getCustom(bVarK.f17155e + 8);
                    if (aVar != null) {
                        String fileId = applyFileidResult3.fileId;
                        kotlin.jvm.internal.o.f(fileId, "fileId");
                        aVar.set(aVar.f437857d + 2, fileId);
                    }
                    bn4.b bVarK2 = c0Var.k();
                    bn4.a aVar2 = (bn4.a) bVarK2.getCustom(bVarK2.f17155e + 8);
                    if (aVar2 != null) {
                        String aesKey = applyFileidResult3.aesKey;
                        kotlin.jvm.internal.o.f(aesKey, "aesKey");
                        aVar2.set(aVar2.f437857d + 3, aesKey);
                    }
                    bn4.b bVarK3 = c0Var.k();
                    bn4.a aVar3 = (bn4.a) bVarK3.getCustom(bVarK3.f17155e + 8);
                    if (aVar3 != null) {
                        aVar3.S(1);
                    }
                    f0Var2 = f0Var;
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    m2.e(c0Var.l(), "empty fileIdResult", null);
                }
                c0Var.l();
                i8 i8Var = c0Var.f281842g;
                if (i8Var != null) {
                    i8Var.j();
                }
                qn4.c cVar = new qn4.c();
                cVar.r(c0Var.k());
                i8 i8Var2 = c0Var.f281842g;
                if (i8Var2 != null) {
                    i8Var2.g1(cVar.toXml());
                }
                gp4.a.d(c0Var.h(), c0Var.k());
                k8 k8VarKa = ((u1) n0.c(u1.class)).Ka();
                i8 i8Var3 = c0Var.f281842g;
                k8VarKa.sb(i8Var3 != null ? i8Var3.getMsgId() : 0L, c0Var.f281842g);
                c0Var.a(new d(c0Var.f281842g));
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e(c0Var.l(), "empty cdnTransportEvent", null);
                i8 i8Var4 = c0Var.f281842g;
                if (i8Var4 != null) {
                    gp4.a.b(i8Var4, ms.a.d(-6));
                }
                c0Var.a(new x());
            }
        }
    }

    @Override // hu0.g2
    public void b(j1 j1Var) {
        if (j1Var != null) {
            com.tencent.mm.pluginsdk.model.app.e eVarAa = l5.aa();
            c0 c0Var = this.f281839a;
            eVarAa.get(c0Var.j().systemRowid, c0Var.j());
            dm.f fVar = j1Var.f264997e;
            if (fVar != null) {
                c0Var.j().field_offset = fVar.field_finishedLength;
            }
            c0Var.j().field_lastModifyTime = kc.e();
            c0Var.j().field_mediaId = c0Var.f281841f;
            if (c0Var.j().field_status == 105) {
                ((wv.f) ((xv.x) n0.c(xv.x.class))).fa(c0Var.f281841f);
            }
            c0Var.l();
            c0Var.j();
            boolean zC = gp4.a.c(c0Var.h(), c0Var.j(), true);
            if (zC) {
                return;
            }
            m2.e(c0Var.l(), "summerbig cdnCallback onGYNetEnd update info ret:" + zC + ", " + c0Var.j().field_msgInfoId, null);
        }
    }
}
