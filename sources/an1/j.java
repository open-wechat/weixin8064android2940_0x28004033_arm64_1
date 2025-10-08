package an1;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f4622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(t tVar) {
        super(1);
        this.f4622d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jm0.b $receiver = (jm0.b) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        t tVar = this.f4622d;
        t.a(tVar, $receiver);
        boolean z16 = x8.f182599a;
        tVar.f4635d = SystemClock.elapsedRealtime();
        $receiver.f280957c = new h(tVar);
        $receiver.f280958d = new i(tVar);
        m2.j("MicroMsg.CastReportHelper", "markVideoEncodingUseAsync", null);
        g0.INSTANCE.B(1634L, 13L, 1L);
        return f0.f319900a;
    }
}
