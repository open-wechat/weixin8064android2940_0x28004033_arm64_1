package d64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.b0;
import e64.g2;
import e64.h2;
import nt0.kc;
import oh5.f0;
import p64.f1;
import qr.c1;
import so3.r;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b64.f f208431d;

    public f(b64.f fVar) {
        this.f208431d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        j jVar = j.f208434a;
        b64.f fVar = this.f208431d;
        g2 g2VarB = jVar.b(fVar.field_CreateTime);
        if (g2VarB != null) {
            if (fVar.field_CreateTime > g2VarB.f219105d.f219025q) {
                m2.s("MicroMsg.TextStatus.UploadManager", "reCommit, last item is new.(cur:" + fVar.field_CreateTime + ", new:" + g2VarB.f219105d.f219025q + ')', null);
                String str = g2VarB.f219115q;
                if (str != null) {
                    ((r) ((c1) n0.c(c1.class))).fa(8, "StatusTextPost_".concat(str), h2.class, new f64.l(str, 6L, "", ""));
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
                }
                m2.j("MicroMsg.TextStatus.UploadManager", "clearUploadTask: ", null);
                return;
            }
            m2.j("MicroMsg.TextStatus.UploadManager", "reCommit last post", null);
            if (!g2VarB.f219113o) {
                g2VarB.f219110i = 0;
            }
            g2VarB.f219111m = 0;
            g2VarB.f219114p = "";
            jVar.e(g2VarB.f219105d.f219025q);
            b0 b0Var = g2VarB.f219105d;
            int i16 = b0Var.f219025q;
            b0Var.f219025q = kc.e();
            fVar.field_CreateTime = g2VarB.f219105d.f219025q;
            j54.a aVarH = r44.f0.f341985a.H();
            b64.f fVarJ = aVarH.j(f1.a(), i16);
            if (fVarJ != null) {
                fVarJ.field_state = 3;
                fVarJ.field_CreateTime = g2VarB.f219105d.f219025q;
                m2.j("MicroMsg.TextStatus.UploadManager", "reCommitByUser: update item STATE_SENDING, CreateTime Old=" + i16 + ", New=" + fVarJ.field_CreateTime, null);
                aVarH.f(fVarJ);
            }
            jVar.g(g2VarB);
            jVar.f(g2VarB);
        }
    }
}
