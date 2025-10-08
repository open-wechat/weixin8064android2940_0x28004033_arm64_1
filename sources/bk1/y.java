package bk1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;
import wq4.ai;
import wq4.z8;
import wq4.zh;

/* loaded from: classes6.dex */
public final class y implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zh f16658a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16659b;

    public y(zh zhVar, int i16) {
        this.f16658a = zhVar;
        this.f16659b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        z zVar = z.f16660a;
        m2.j("MicroMsg.MPDataLogic", "getAppMsgRelatedInfo errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        LinkedList UrlInfo = this.f16658a.f416014d;
        kotlin.jvm.internal.o.f(UrlInfo, "UrlInfo");
        Iterator it = UrlInfo.iterator();
        while (it.hasNext()) {
            z.f16661b.remove(((z8) it.next()).f415816d);
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizAppMsgRelatedInfoResp");
            ai aiVar = (ai) fVar;
            z zVar2 = z.f16660a;
            r4 r4VarH = r4.H("MicroMsg.MPDataLogic");
            r4VarH.x("BizAppMsgRelatedInfoRefreshIntervalSec", aiVar.f394809e);
            int i18 = cl1.n.f24657b;
            r4VarH.x("BizAppMsgRelatedInfoMaxUrlCount", aiVar.f394810f);
            if (x8.L0(aiVar.f394808d)) {
                m2.s("MicroMsg.MPDataLogic", "getAppMsgRelatedInfo RelatedInfo is empty", null);
                return;
            }
            ((t0) t0.f344539d).h(new x(aiVar, this.f16658a, this.f16659b), "getAppMsgRelatedInfo");
        }
    }
}
