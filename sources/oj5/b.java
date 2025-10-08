package oj5;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b extends pj5.a {

    /* renamed from: f */
    public static final a f320262f = new a(null);

    /* renamed from: g */
    public static final b f320263g = new b(1, 0, 7);

    static {
        new b(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        o.g(numbers, "numbers");
    }
}
