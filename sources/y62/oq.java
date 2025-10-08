package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Map;

/* loaded from: classes9.dex */
public final class oq implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ er f431432a;

    public oq(er erVar) {
        this.f431432a = erVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderJumpInfo finderJumpInfo;
        c75.c cVar = this.f431432a.f430562r;
        Integer numValueOf = null;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        if (hVar != null && (finderJumpInfo = hVar.f334415d) != null) {
            numValueOf = Integer.valueOf(finderJumpInfo.getJumpinfo_type());
        }
        return ph5.b1.d(new oh5.l("banner_jump_type", numValueOf));
    }
}
