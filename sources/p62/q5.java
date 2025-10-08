package p62;

import org.json.JSONException;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f325083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325084e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(Integer num, l8 l8Var) {
        super(1);
        this.f325083d = num;
        this.f325084e = l8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        rv1 it = (rv1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("originSendType:");
        Integer num = this.f325083d;
        sb6.append(num);
        sb6.append(" change send Type to: ");
        sb6.append(it.getInteger(18));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", sb6.toString(), null);
        int integer = it.getInteger(18);
        if (num == null || num.intValue() != integer) {
            l8 l8Var = this.f325084e;
            l8.b4(l8Var, 11, 0, 2, null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new p5(l8Var, it, num, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
