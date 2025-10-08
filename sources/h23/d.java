package h23;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.f0;

/* loaded from: classes10.dex */
public final class d implements d4 {

    /* renamed from: d */
    public final /* synthetic */ e f258457d;

    /* renamed from: e */
    public final /* synthetic */ f0 f258458e;

    public d(e eVar, f0 f0Var) {
        this.f258457d = eVar;
        this.f258458e = f0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        List list;
        f0 f0Var = this.f258458e;
        e eVar = this.f258457d;
        try {
            if (eVar.f258469g == f0Var.f292775d && (list = eVar.f258468f) != null) {
                kotlin.jvm.internal.o.d(list);
                if (list.size() > eVar.f258469g) {
                    List list2 = eVar.f258468f;
                    kotlin.jvm.internal.o.d(list2);
                    gw0.c cVar = (gw0.c) list2.get(eVar.f258469g);
                    f fVar = f.f258479a;
                    String str = eVar.f258474l;
                    String str2 = eVar.f258475m;
                    int i16 = eVar.f258476n;
                    int i17 = eVar.f258477o;
                    String timeMs = cVar.f256472b;
                    String keyword = cVar.f256471a;
                    kotlin.jvm.internal.o.f(timeMs, "timeMs");
                    long j16 = Long.parseLong(timeMs);
                    int i18 = f0Var.f292775d;
                    kotlin.jvm.internal.o.f(keyword, "keyword");
                    fVar.a(str, str2, i16, i17, j16, i18, keyword, eVar.f258472j);
                    kotlin.jvm.internal.o.f(keyword, "keyword");
                    eVar.d(keyword);
                    eVar.f258469g++;
                    f0Var.f292775d++;
                    eVar.e();
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.LuckyMoneyKeywordTextHelper", th6, "", new Object[0]);
        }
        return false;
    }
}
