package c84;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.jp1;
import wq4.wz0;
import xh0.w;

/* loaded from: classes9.dex */
public final class c implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ d f20856a;

    public c(d dVar) {
        this.f20856a = dVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 liveInfo;
        jp1 liveInfo2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        Integer numValueOf = (finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo2.getInteger(2));
        boolean z16 = (numValueOf != null && 2 == numValueOf.intValue()) || (numValueOf != null && 5 == numValueOf.intValue());
        d dVar = this.f20856a;
        m2.j(dVar.f20865i, "cgiGetFinderFeedComment end errType=" + fVar.f66520a + ", errCode=" + fVar.f66521b + ", liveStatus=" + numValueOf + ", isLiveEnd=" + z16, null);
        if (fVar.f66520a != 0 || fVar.f66521b != 0 || finderObject == null || finderObject.getLiveInfo() == null || z16) {
            a84.a aVar = dVar.f20858b;
            if (aVar != null) {
                a84.a.a(aVar, 12, null, 2, null);
            }
        } else if (dVar.f20859c || dVar.f20860d) {
            m2.s(dVar.f20865i, "hasCallStop do not call play " + dVar.f20859c + ", " + dVar.f20860d, null);
        } else {
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 != null && (liveInfo = finderObject2.getLiveInfo()) != null) {
                w.t(dVar.f20863g, liveInfo, null, 2, null);
            }
        }
        return f0.f319900a;
    }
}
