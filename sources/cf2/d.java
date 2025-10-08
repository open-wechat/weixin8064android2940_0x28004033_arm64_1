package cf2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.megavideo.topstory.seelaterflow.SeeLaterLoader;
import j42.i0;
import wq4.qr2;

/* loaded from: classes2.dex */
public final class d extends IResponse {

    /* renamed from: a */
    public qr2 f23400a;

    public d(SeeLaterLoader seeLaterLoader, int i16, int i17, String str) {
        super(i16, i17, str);
    }

    public String toString() {
        qr2 qr2Var = this.f23400a;
        return i0.j(qr2Var != null ? qr2Var.getList(1) : null);
    }
}
