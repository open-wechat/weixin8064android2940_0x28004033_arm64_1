package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263125e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AccProcLifeStats accProcLifeStats, String str) {
        super(0);
        this.f263124d = accProcLifeStats;
        this.f263125e = str;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263124d;
        Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccMsgNotifyAttrs());
        String str = this.f263125e;
        Object obj = mapAsMutable.get(str);
        if (obj == null) {
            obj = 0;
        }
        mapAsMutable.put(str, Integer.valueOf(((Number) obj).intValue() + 1));
        return oh5.f0.f319900a;
    }
}
