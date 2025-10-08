package s01;

import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final p f351321d = new p();

    public p() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String msg = (String) obj3;
        kotlin.jvm.internal.o.g(msg, "msg");
        ql3.f.INSTANCE.kvStat(31778, iIntValue + ',' + iIntValue2 + ',' + msg);
        return f0.f319900a;
    }
}
