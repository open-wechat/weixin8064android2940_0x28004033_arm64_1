package uj1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rj1.z0;
import wq4.ki6;
import wq4.mi6;

/* loaded from: classes9.dex */
public final class s implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f373422a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f373423b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f373424c;

    public s(LinkedList linkedList, t tVar, String str) {
        this.f373422a = linkedList;
        this.f373423b = tVar;
        this.f373424c = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        m2.j("BizFans.BizFansContactLooper", "cgi batch get profile contact. errCode: " + i17, null);
        t tVar = this.f373423b;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof mi6)) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.UserAttrResp");
            mi6 mi6Var = (mi6) fVar;
            m2.j("BizFans.BizFansContactLooper", "has get profile contact list: " + mi6Var.f404924d, null);
            LinkedList<ki6> list = mi6Var.f404924d;
            kotlin.jvm.internal.o.f(list, "list");
            for (ki6 ki6Var : list) {
                xj1.a aVar = new xj1.a();
                String openid = ki6Var.f403167d;
                kotlin.jvm.internal.o.f(openid, "openid");
                aVar.field_openid = zj1.l.a(openid);
                aVar.field_headImgUrl = ki6Var.f403168e;
                aVar.field_nickname = ki6Var.f403169f;
                aVar.field_identityType = ki6Var.f403171h;
                aVar.field_headType = ki6Var.f403170g;
                aVar.field_identityName = ki6Var.f403172i;
                aVar.field_cacheLifetime = ki6Var.f403173m;
                z0.da().G0(aVar);
                tVar.f373425a.a(true, aVar);
            }
        } else {
            for (String str2 : this.f373422a) {
                r rVar = tVar.f373425a;
                xj1.a aVar2 = new xj1.a();
                aVar2.field_openid = zj1.l.a(str2);
                rVar.a(false, aVar2);
            }
        }
        tVar.f373427c.set(false);
        tVar.b(this.f373424c);
    }
}
