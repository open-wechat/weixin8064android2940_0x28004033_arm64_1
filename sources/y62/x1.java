package y62;

import com.tencent.mm.ui.MMActivity;
import wq4.cz3;

/* loaded from: classes.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f432113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f432114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, int i16) {
        super(1);
        this.f432113d = y1Var;
        this.f432114e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cz3 it = (cz3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", "New replay setting received: [" + it.getBoolean(0) + ',' + it.getBoolean(1) + ',' + it.getBoolean(2) + ',' + it.getBoolean(3) + ']', null);
        y1 y1Var = this.f432113d;
        y1.N3(y1Var, it);
        if (this.f432114e == 1) {
            ((zd2.v0) y1Var.business(zd2.v0.class)).M5 = it;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingController", "modifyLiveReplaySetting: " + it, null);
            w1 w1Var = new w1(it, y1Var);
            qb2.dd ddVarC3 = y1Var.C3();
            if (ddVarC3 != null) {
                y1Var.B3();
                long j16 = ((zd2.x0) y1Var.business(zd2.x0.class)).f444317q.getLong(0);
                long j17 = ((zd2.x0) y1Var.business(zd2.x0.class)).f444313m;
                qb2.e4 e4Var = (qb2.e4) ddVarC3;
                com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "setReplaySetting liveId:" + j16 + " objectId:" + j17 + " replaySetting:" + it.getBoolean(0) + ", " + it.getBoolean(2) + ", " + it.getBoolean(1) + ", " + it.getBoolean(3), null);
                ma5.g gVarJ = new i62.g(j16, j17, ((zd2.v0) e4Var.l(zd2.v0.class)).f444195p, np2.c.f(e4Var.f334292c), 0, null, null, null, it, 1073741824L, w1Var, null, 2288, null).j();
                Object objJ = e4Var.J();
                if (objJ != null && (objJ instanceof MMActivity)) {
                    gVarJ.m((c65.b) objJ);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
