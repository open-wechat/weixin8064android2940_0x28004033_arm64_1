package e12;

import com.tencent.mm.sdk.platformtools.a0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;
import nl.k;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public static final c f217692d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (k.j(k.f312573s1, null, 1, null)) {
            return a0.c() ? Long.valueOf(TimeUnit.DAYS.toMillis(60L)) : Long.valueOf(TimeUnit.DAYS.toMillis(250L));
        }
        return 0L;
    }
}
