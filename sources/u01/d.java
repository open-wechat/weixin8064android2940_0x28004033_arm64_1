package u01;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.sy;
import pp2.e5;

/* loaded from: classes9.dex */
public final class d implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sy f368709a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f368710b;

    public d(sy syVar, di5.l lVar) {
        this.f368709a = syVar;
        this.f368710b = lVar;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        di5.l lVar = this.f368710b;
        if (obj == null || !(obj instanceof FinderObject)) {
            m2.e("MicroMsg.Ting" + ".".concat("TingFinderSourcePlugin"), "requestMediaInfo fail, errType: " + i16 + ", errCode: " + i17, null);
            if (lVar != null) {
                lVar.invoke(new byte[0]);
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("requestMediaInfo success, tid:");
        String tid = this.f368709a.getTid();
        kotlin.jvm.internal.o.d(tid);
        sb6.append((Object) oh5.x.a(wk5.q0.c(tid)));
        m2.j("MicroMsg.Ting" + ".".concat("TingFinderSourcePlugin"), sb6.toString(), null);
        if (lVar != null) {
            byte[] byteArray = ((FinderObject) obj).toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            lVar.invoke(byteArray);
        }
    }
}
