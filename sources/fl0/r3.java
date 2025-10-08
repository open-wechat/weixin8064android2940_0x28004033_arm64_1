package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f231167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f231168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f231169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f231170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(int i16, String str, String str2, String str3) {
        super(0);
        this.f231167d = i16;
        this.f231168e = str;
        this.f231169f = str2;
        this.f231170g = str3;
    }

    @Override // di5.a
    public Object invoke() {
        Map<String, Map<String, Long>> accRxStats = this.f231167d == 0 ? w3.f231231a.a().getAccRxStats() : w3.f231231a.a().getAccTxStats();
        AccBinderCallsStats.Companion.getClass();
        kotlin.jvm.internal.o.g(accRxStats, "<this>");
        Map mapC = kotlin.jvm.internal.m0.c(accRxStats);
        String str = this.f231168e;
        Object linkedHashMap = mapC.get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            mapC.put(str, linkedHashMap);
        }
        Map map = (Map) linkedHashMap;
        Map mapC2 = kotlin.jvm.internal.m0.c(map);
        String str2 = this.f231169f;
        Object obj = map.get(str2);
        if (obj == null) {
            obj = 0L;
        }
        mapC2.put(str2, Long.valueOf(((Number) obj).longValue() + Long.parseLong(this.f231170g)));
        w3 w3Var = w3.f231231a;
        if (w3Var.a().getAccBeginTime() <= 0) {
            w3Var.a().setAccBeginTime(System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
