package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.report.service.g0;
import im2.e0;

/* loaded from: classes2.dex */
public final class w extends lm2.n {

    /* renamed from: e */
    public final FinderItem f328884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderItem finderObj, int i16) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f328884e = finderObj;
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        FinderItem finderItem = this.f328884e;
        boolean zIsLongVideo = finderItem.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 18L, 1L);
        if (zIsLongVideo) {
            g0Var.B(1523L, 18L, 1L);
        }
        e0 e0Var = e0.f270956a;
        ah0.v.V(new im2.v(finderItem.getLocalId(), false));
    }
}
