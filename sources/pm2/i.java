package pm2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import oh5.f0;
import wq4.f82;

/* loaded from: classes2.dex */
public final class i implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f328847a;

    public i(k kVar) {
        this.f328847a = kVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        k kVar = this.f328847a;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        FinderObject finderObject = ((f82) fVar.f66523d).f398862d;
        k.k(kVar, i16, i17, str, finderObject != null ? finderObject.getId() : 0L);
        return f0.f319900a;
    }
}
