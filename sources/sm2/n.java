package sm2;

import ah0.v;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.report.service.g0;
import im2.e0;

/* loaded from: classes2.dex */
public final class n extends lm2.n {

    /* renamed from: e, reason: collision with root package name */
    public final FinderItem f357482e;

    /* renamed from: f, reason: collision with root package name */
    public final int f357483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderItem finderObj, int i16) {
        super(String.valueOf(finderObj.getLocalId()));
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f357482e = finderObj;
        this.f357483f = i16;
    }

    @Override // lm2.g
    public int a() {
        return 100;
    }

    @Override // lm2.a
    public void c() {
        int i16 = this.f357483f;
        FinderItem finderItem = this.f357482e;
        if (i16 != 1) {
            boolean zIsLongVideo = finderItem.isLongVideo();
            g0 g0Var = g0.INSTANCE;
            g0Var.B(1253L, 18L, 1L);
            if (zIsLongVideo) {
                g0Var.B(1523L, 18L, 1L);
            }
        }
        e0 e0Var = e0.f270956a;
        v.V(new im2.v(finderItem.getLocalId(), false));
    }
}
