package wm4;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class c5 implements qa5.n {
    @Override // qa5.n
    public void d(String str, String str2, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        Arrays.copyOf(args, args.length);
    }

    @Override // qa5.n
    public void e(String str, String str2, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        com.tencent.mm.sdk.platformtools.m2.e(str, str2, Arrays.copyOf(args, args.length));
    }

    @Override // qa5.n
    public void i(String str, String str2, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        com.tencent.mm.sdk.platformtools.m2.j(str, str2, Arrays.copyOf(args, args.length));
    }

    @Override // qa5.n
    public void w(String str, String str2, Object... args) {
        kotlin.jvm.internal.o.g(args, "args");
        com.tencent.mm.sdk.platformtools.m2.s(str, str2, Arrays.copyOf(args, args.length));
    }
}
