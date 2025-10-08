package ed1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import o71.z;

/* loaded from: classes8.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f220494d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String src = (String) obj;
        o.g(src, "src");
        Uri uri = Uri.parse(src);
        a aVar = new a(a3.f181960a, z.f317062a, c.f220493r.createDataSource(), null, 8, null);
        o.d(uri);
        return new e(aVar, new n71.a(aVar, uri, null, 4, null), null);
    }
}
