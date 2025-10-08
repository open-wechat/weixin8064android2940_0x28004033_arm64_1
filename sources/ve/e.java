package ve;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f381186d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(0);
        this.f381186d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        List list = (List) this.f381186d.f381189b.get("[stack]");
        if (list == null) {
            m2.e("MicroMsg.Luggage.ProcMapsInfo", "guessVirtualMemoryLimit, stackVmaInfoList is null", null);
            return -1L;
        }
        if (1 != list.size()) {
            m2.e("MicroMsg.Luggage.ProcMapsInfo", "guessVirtualMemoryLimit, invalid stackVmaInfoList size: " + list.size(), null);
            return -1L;
        }
        long j16 = 1;
        while (j16 < ((t) list.get(0)).f381220c) {
            j16 <<= 1;
        }
        return Long.valueOf(j16);
    }
}
