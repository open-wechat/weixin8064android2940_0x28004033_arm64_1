package ko2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.az1;
import wq4.h40;

/* loaded from: classes3.dex */
public final class p implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ s f292682a;

    /* renamed from: b */
    public final /* synthetic */ String f292683b;

    public p(s sVar, String str) {
        this.f292682a = sVar;
        this.f292683b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h40 h40Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("LiveNoticeClickLogicBlo", "CgiFinderLiveReceiveConcertTicket errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c + ", errType: " + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0 && (h40Var = (h40) ((az1) fVar.f66523d).getCustom(1)) != null) {
            ah0.v.V(new o(this.f292682a, h40Var, this.f292683b));
        }
        return oh5.f0.f319900a;
    }
}
