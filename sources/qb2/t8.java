package qb2;

import java.util.concurrent.ConcurrentHashMap;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class t8 {

    /* renamed from: b, reason: collision with root package name */
    public static final s8 f334955b = new s8(null);

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f334956c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final q02 f334957a;

    public t8(q02 quotaInfo) {
        kotlin.jvm.internal.o.g(quotaInfo, "quotaInfo");
        this.f334957a = quotaInfo;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("quotaInfo: ");
        q02 q02Var = this.f334957a;
        kotlin.jvm.internal.o.g(q02Var, "<this>");
        StringBuilder sb7 = new StringBuilder("can_show:");
        sb7.append(q02Var.getInteger(0));
        sb7.append(" notice_amount: ");
        kf1 kf1Var = (kf1) q02Var.getCustom(2);
        sb7.append(kf1Var != null ? Long.valueOf(kf1Var.getLong(1)) : null);
        sb6.append(sb7.toString());
        return sb6.toString();
    }
}
