package cd2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import pp2.o4;
import wq4.jp1;
import wq4.m11;

/* loaded from: classes9.dex */
public final class b0 implements o4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f22966a;

    public b0(d0 d0Var) {
        this.f22966a = d0Var;
    }

    @Override // pp2.o4
    public void a(int i16, int i17, String str, m11 resp) {
        FinderObject finderObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 != 0 || i17 != 0 || (finderObject = (FinderObject) resp.getCustom(1)) == null || (liveInfo = finderObject.getLiveInfo()) == null) {
            return;
        }
        d0 d0Var = this.f22966a;
        d0Var.f22970e.put(ah0.v.t(liveInfo.getLong(0)), liveInfo);
        if (d0Var.f22971f == 1) {
            d0Var.n();
        }
    }
}
