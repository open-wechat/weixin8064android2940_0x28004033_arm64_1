package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AccProcLifeStats accProcLifeStats, String str) {
        super(0);
        this.f263132d = accProcLifeStats;
        this.f263133e = str;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263132d;
        Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccPullUpGroup());
        Map<String, Integer> accPullUpGroup = accProcLifeStats.getAccPullUpGroup();
        String str = this.f263133e;
        Integer num = accPullUpGroup.get(str);
        if (num == null) {
            num = 0;
        }
        mapAsMutable.put(str, Integer.valueOf(num.intValue() + 1));
        return oh5.f0.f319900a;
    }
}
