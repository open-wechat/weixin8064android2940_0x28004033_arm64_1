package hl0;

import android.text.TextUtils;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import wq4.b4;

/* loaded from: classes11.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f263090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b4 b4Var, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263090d = b4Var;
        this.f263091e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        b4 b4Var = this.f263090d;
        String str = b4Var.f395284e.f406577d;
        kotlin.jvm.internal.o.f(str, "toString(...)");
        if (!TextUtils.isEmpty(str)) {
            AccProcLifeStats accProcLifeStats = this.f263091e;
            Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccMainProcStandByAddNsgGroup());
            Object arrayList = mapAsMutable.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                mapAsMutable.put(str, arrayList);
            }
            accProcLifeStats.asMutable((List) arrayList).add(Long.valueOf(b4Var.f395294r));
        }
        return oh5.f0.f319900a;
    }
}
