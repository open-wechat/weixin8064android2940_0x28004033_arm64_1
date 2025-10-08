package h62;

import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f259256d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Collections.synchronizedMap(new LinkedHashMap());
    }
}
