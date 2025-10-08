package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f263092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263093e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Map map, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263092d = map;
        this.f263093e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        for (Map.Entry entry : this.f263092d.entrySet()) {
            String str = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            AccProcLifeStats accProcLifeStats = this.f263093e;
            Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccNetWaitingGroup());
            Integer num = accProcLifeStats.getAccNetWaitingGroup().get(str);
            if (num == null) {
                num = 0;
            }
            mapAsMutable.put(str, Integer.valueOf(num.intValue() + iIntValue));
        }
        return oh5.f0.f319900a;
    }
}
