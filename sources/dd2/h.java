package dd2;

import gl.j4;
import ht4.e0;
import ht4.i0;
import java.util.LinkedList;
import wq4.ez1;

/* loaded from: classes3.dex */
public final class h extends y52.f {

    /* renamed from: e, reason: collision with root package name */
    public final i0 f210252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i0 db6) {
        super(db6, z52.i.f441979p, "FinderLiveLastRewardInfo", j4.f250310g);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = z52.i.f441979p;
        this.f210252e = db6;
    }

    public void x0(String liveId, LinkedList infoList) {
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        z52.i iVar = new z52.i();
        iVar.field_liveId = liveId;
        ez1 ez1Var = new ez1();
        ez1Var.set(0, infoList);
        iVar.field_lastRewardInfo = ez1Var.toByteArray();
        replace(iVar);
    }
}
