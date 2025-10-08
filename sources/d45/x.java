package d45;

import java.util.Map;
import kotlin.jvm.internal.m0;

/* loaded from: classes7.dex */
public final class x implements oq1.d {

    /* renamed from: a */
    public final /* synthetic */ long f208165a;

    /* renamed from: b */
    public final /* synthetic */ String f208166b;

    public x(long j16, String str) {
        this.f208165a = j16;
        this.f208166b = str;
    }

    @Override // oq1.d
    public final void a(Object obj) {
        Map map = m0.h(obj) ? (Map) obj : null;
        if (map != null) {
            y.f208167d.a(this.f208165a, map, new w(this.f208166b));
        }
    }
}
