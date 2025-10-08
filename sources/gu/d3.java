package gu;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class d3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f255894a;

    public d3(String str) {
        this.f255894a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && finderObject != null && finderObject.getLiveInfo() != null) {
            av.r rVar = (av.r) bv4.n0.c(av.r.class);
            rVar.getClass();
            String exportId = this.f255894a;
            kotlin.jvm.internal.o.g(exportId, "exportId");
            rVar.f9472d.put(exportId, finderObject);
        }
        return oh5.f0.f319900a;
    }
}
