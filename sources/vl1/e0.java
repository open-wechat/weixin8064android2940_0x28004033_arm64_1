package vl1;

import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f384225d = new e0();

    public e0() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        xl1.i storage = (xl1.i) obj2;
        CancellationSignal cancellationSignal = (CancellationSignal) obj3;
        kotlin.jvm.internal.o.g(storage, "storage");
        if (iIntValue >= 1) {
            storage.i3(new int[]{54, 55, 64, 65}, cancellationSignal);
        }
        return oh5.f0.f319900a;
    }
}
