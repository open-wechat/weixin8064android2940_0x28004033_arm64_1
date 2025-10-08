package xi1;

import android.net.Uri;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f423967a = new a();

    public final b0 a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            long jU = x8.U(uri.getQueryParameter("mid"), 0L);
            long jU2 = x8.U(uri.getQueryParameter("idx"), 0L);
            byte[] bArrDecode = Base64.decode(uri.getQueryParameter("__biz"), 2);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            return new b0(jU, jU2, x8.U(new String(bArrDecode, wk5.c.f393260a), 0L));
        } catch (Exception e16) {
            m2.n("MicroMsg.BizArticleHelper", e16, "getTripletInfo", new Object[0]);
            return null;
        }
    }
}
