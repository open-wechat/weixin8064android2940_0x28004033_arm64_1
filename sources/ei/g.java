package ei;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g f221369d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
    }
}
