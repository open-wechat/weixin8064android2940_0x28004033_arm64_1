package h23;

import android.graphics.PointF;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes10.dex */
public final class g implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f258480d;

    public g(h hVar) {
        this.f258480d = hVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        h hVar = this.f258480d;
        if (hVar.f258485d.isEmpty()) {
            m2.s("MicroMsg.LuckyMoneyWordCloudTextHelper", "textCloud is empty, something is wrong", null);
            return true;
        }
        List list = hVar.f258485d;
        hi5.d dVar = hi5.e.f262034d;
        String str = (String) list.get(dVar.d(list.size()));
        PointF center = hVar.f258484c.f258518e;
        int iB = is4.a.b(hVar.f258482a, 72);
        hVar.getClass();
        kotlin.jvm.internal.o.g(center, "center");
        double dK = dVar.k(0.0d, 200.0d);
        if (dK > 10.0d) {
            dK += 160;
        }
        double radians = Math.toRadians(dK);
        double d16 = iB;
        hVar.f258484c.c(new k(str, new PointF((float) (center.x + (Math.cos(radians) * d16)), (float) (center.y + (d16 * Math.sin(radians)))), 12.0f, 0.0f));
        return true;
    }
}
