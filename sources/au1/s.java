package au1;

import java.io.IOException;
import l23.j0;
import ph5.b0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final s f9282d = new s();

    public s() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        String strE = zc1.h.e("magic_emoji/magic_emoji_common_lib.js");
        kotlin.jvm.internal.o.f(strE, "getAssetAsString(...)");
        return b0.c(new j0(strE));
    }
}
