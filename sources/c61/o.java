package c61;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o f19794d = new o();

    public o() {
        super(1);
    }

    @Override // di5.l
    public final Object invoke(Object obj) {
        if (obj == null || !(obj instanceof byte[])) {
            return null;
        }
        byte[] bArrEncode = Base64.encode((byte[]) obj, 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        return new String(bArrEncode, UTF_8);
    }
}
