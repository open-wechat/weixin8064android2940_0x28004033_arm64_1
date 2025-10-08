package dz0;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes.dex */
public final class h8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f217206a;

    public h8(di5.a aVar) {
        this.f217206a = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar).getCustom(2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SnsDeliveryBubbleService", "preload successfully. feedId=".concat(ah0.v.t(finderObject != null ? finderObject.getId() : 0L)), null);
            this.f217206a.invoke();
        }
        return oh5.f0.f319900a;
    }
}
