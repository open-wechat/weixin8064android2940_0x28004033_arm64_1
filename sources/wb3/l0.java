package wb3;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import com.tencent.wechat.aff.newlife.NewlifeActionOnLoader;
import java.util.HashSet;

@cv4.b
/* loaded from: classes9.dex */
public final class l0 extends ug0.o implements u {
    public l0() {
        oh5.h.b(oh5.i.f319904e, i0.f390348d);
    }

    @Override // ug0.o
    public void Ba() {
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(bc3.p.class);
        set.add(bc3.q.class);
        set.add(bc3.m.class);
        set.add(bc3.g.class);
        set.add(bc3.o.class);
    }

    @Override // ug0.o
    public void ma(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // ug0.o, bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        NewlifeActionOnLoader.getInstance().registerAffNewLifeActionManager(xb3.c.class);
    }

    @Override // ug0.o
    public void ya(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String str = h60.a.f259217a;
        w6.v(h60.a.f259217a);
        w6.v(h60.a.f259218b);
        w6.v(h60.a.f259219c);
    }
}
