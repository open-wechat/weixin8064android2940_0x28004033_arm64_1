package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class q implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f66408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f66409e;

    public q(r rVar, q0 q0Var) {
        this.f66409e = rVar;
        this.f66408d = null;
        this.f66408d = q0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        q0 q0Var = this.f66408d;
        if (q0Var == null || x8.K0(q0Var.e())) {
            m2.e("MicroMsg.AvatarService", "SaveNoImgAvatar imgFlag info is null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(138L, 13L, 1L, true);
            return false;
        }
        r rVar = this.f66409e;
        r0 r0VarG = rVar.g();
        if (r0VarG != null) {
            q0 q0VarQ0 = r0VarG.q0(q0Var.e());
            if (q0VarQ0 != null) {
                String strD = q0VarQ0.d();
                if (!x8.K0(strD)) {
                    y yVarE = rVar.e();
                    if (yVarE != null) {
                        yVarE.m(q0Var.e(), false);
                        yVarE.m(q0Var.e(), true);
                    }
                    m2.j("MicroMsg.AvatarService", "SaveNoImgAvatar, small url is not same, must remove avatar file!! oldSmallUrl: %s, curSmallUrl: %s", q0Var.d(), strD);
                    return false;
                }
                q0VarQ0.f66411b = 4;
                q0VarQ0.f66417h = 0;
                q0VarQ0.f66418i = -1;
                q0VarQ0.f();
                r0VarG.x0(q0VarQ0);
                m2.j("MicroMsg.AvatarService", "save no heading avatar curImgFlag username: %s", q0VarQ0.e());
            } else {
                q0Var.f66411b = 4;
                q0Var.f66417h = 0;
                q0Var.f66418i = -1;
                q0Var.f();
                r0VarG.x0(q0Var);
                m2.j("MicroMsg.AvatarService", "save no heading avatar imgFlag username: %s", q0Var.e());
            }
        } else {
            m2.j("MicroMsg.AvatarService", "istg is null!!", null);
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        q0 q0Var = this.f66408d;
        if (x8.K0(q0Var.e())) {
            return false;
        }
        this.f66409e.f66421e.remove(q0Var.e());
        return false;
    }
}
