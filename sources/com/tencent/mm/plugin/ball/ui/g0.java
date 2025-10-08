package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Vector;

/* loaded from: classes13.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f87876d;

    /* renamed from: e */
    public final /* synthetic */ BallInfo f87877e;

    /* renamed from: f */
    public final /* synthetic */ q0 f87878f;

    public g0(q0 q0Var, List list, BallInfo ballInfo) {
        this.f87878f = q0Var;
        this.f87876d = list;
        this.f87877e = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        Vector vector;
        n nVar;
        q0 q0Var = this.f87878f;
        q0Var.getClass();
        try {
            boolean z16 = q0Var.f87932g;
            List<BallInfo> list = this.f87876d;
            BallInfo ballInfo = this.f87877e;
            if (!z16) {
                if (!ji1.w.a(list)) {
                    m2.j("MicroMsg.FloatBallUIManager", "empty ball info list", null);
                    q0Var.c();
                    return;
                } else if (q0Var.f()) {
                    m2.j("MicroMsg.FloatBallUIManager", "float ball already created", null);
                    q0Var.g(list, null, null, ballInfo);
                    return;
                } else {
                    m2.j("MicroMsg.FloatBallUIManager", "float ball did not create", null);
                    q0Var.a();
                    q0Var.g(list, null, null, ballInfo);
                    return;
                }
            }
            List listD = ji1.w.d(list);
            if (ji1.w.a(list)) {
                vector = new Vector();
                for (BallInfo ballInfo2 : list) {
                    if (!ji1.w.q(ballInfo2)) {
                        vector.add(ballInfo2);
                    }
                }
            } else {
                vector = new Vector();
            }
            Vector vector2 = (Vector) listD;
            m2.j("MicroMsg.FloatBallUIManager", "doOnFloatBallInfoChanged contentBallInfoList: %s, nonContentBallInfoList: %s", Integer.valueOf(vector2.size()), Integer.valueOf(vector.size()));
            if (!vector2.isEmpty() || !vector.isEmpty()) {
                q0Var.a();
                if (!vector2.isEmpty()) {
                    n nVar2 = q0Var.f87929d;
                    if (nVar2.f87903e == null) {
                        nVar2.b();
                    }
                }
                q0Var.g(list, listD, vector, ballInfo);
            }
            if (vector2.isEmpty() && vector.isEmpty()) {
                q0Var.c();
            } else {
                if (!vector2.isEmpty() || (nVar = q0Var.f87929d) == null) {
                    return;
                }
                nVar.e();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallUIManager", e16, "onFloatBallInfoChangedInternal exception", new Object[0]);
        }
    }
}
