package bk1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.pigeon.brand_service.EcsFinderLiveInfo;
import java.util.LinkedList;
import kotlin.Result;
import ph5.p0;
import wq4.md0;
import wq4.pd0;

/* loaded from: classes4.dex */
public final class f implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f16615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f16616e;

    public f(kotlin.jvm.internal.c0 c0Var, di5.l lVar) {
        this.f16615d = c0Var;
        this.f16616e = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.BrandEcsFinderLiveUtil", "getFinderLiveInfo callback %d/%d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        kotlin.jvm.internal.c0 c0Var = this.f16615d;
        if (c0Var.f292771d) {
            m2.j("MicroMsg.BrandEcsFinderLiveUtil", "Multiple callbacks for the same request, skip", null);
            return 0;
        }
        c0Var.f292771d = true;
        p0 p0Var = p0.f327427d;
        di5.l lVar = this.f16616e;
        if (i16 != 0 || i17 != 0) {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(p0Var)));
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.EcsBatchGetLiveInfoResp");
        md0 md0Var = (md0) fVar;
        LinkedList linkedList = md0Var.f404855d;
        if (linkedList == null || linkedList.isEmpty()) {
            m2.e("MicroMsg.BrandEcsFinderLiveUtil", "resp live_info_list null or empty", null);
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(p0Var)));
            return 0;
        }
        LinkedList linkedList2 = new LinkedList();
        LinkedList<pd0> live_info_list = md0Var.f404855d;
        kotlin.jvm.internal.o.f(live_info_list, "live_info_list");
        for (pd0 pd0Var : live_info_list) {
            if (pd0Var != null) {
                m2.j("MicroMsg.BrandEcsFinderLiveUtil", "export id: " + pd0Var.f407294g + ", live status: " + pd0Var.f407291d + ", live desc: " + pd0Var.f407292e + ", resp.interval: " + md0Var.f404856e, null);
                if (md0Var.f404856e > 0) {
                    String str2 = pd0Var.f407294g;
                    if (!(str2 == null || str2.length() == 0)) {
                        h hVar = h.f16620a;
                        r4 r4Var = (r4) h.f16621b.i();
                        String export_id = pd0Var.f407294g;
                        kotlin.jvm.internal.o.f(export_id, "export_id");
                        r4Var.x("kEcsFinderLiveRefreshSvrInterval-".concat(export_id), md0Var.f404856e);
                    }
                }
                linkedList2.add(new EcsFinderLiveInfo(pd0Var.f407294g, Long.valueOf(pd0Var.f407291d), pd0Var.f407292e));
            }
        }
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(linkedList2)));
        return 0;
    }
}
