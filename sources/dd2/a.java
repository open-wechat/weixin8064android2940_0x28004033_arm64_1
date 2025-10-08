package dd2;

import com.tencent.mm.sdk.platformtools.z2;
import gl.e4;
import ht4.e0;
import ht4.i0;

/* loaded from: classes2.dex */
public final class a extends y52.a {

    /* renamed from: e, reason: collision with root package name */
    public final i0 f210237e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i0 db6) {
        super(db6, z52.a.f441969p, "FinderLiveActionRecord", e4.f249116g);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = z52.a.f441969p;
        this.f210237e = db6;
    }

    public final String x0(String str, xb5.e eVar) {
        StringBuilder sb6 = new StringBuilder();
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        sb6.append('_');
        sb6.append(eVar.ordinal());
        return sb6.toString();
    }
}
