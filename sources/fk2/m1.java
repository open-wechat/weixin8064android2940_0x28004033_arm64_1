package fk2;

import java.util.Map;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m1 f230471d = new m1();

    public m1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            for (Map.Entry entry : p1.f230547e.entrySet()) {
                if (((l1) entry.getValue()).f230415a && !((l1) entry.getValue()).f230417b) {
                    ((l1) entry.getValue()).f230430h0 = 1;
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLoadingTimeReporter", "notifyAppBackground: ", th6);
        }
        return oh5.f0.f319900a;
    }
}
