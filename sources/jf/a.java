package jf;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.j3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import h71.d;

/* loaded from: classes6.dex */
public class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final j3 f279587a = new j3("bizplaylist", 86400);

    public r6 a(String str) {
        r6 r6Var;
        if (x8.K0(str)) {
            return null;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (x8.K0(lastPathSegment) || (r6Var = (r6) this.f279587a.d(lastPathSegment)) == null) {
            return null;
        }
        m2.j("PlaylistFileInterceptor", "intercept success, contentId:%s, url:%s", lastPathSegment, str);
        return new r6(String.format("%s/%s", r6Var.t(), lastPathSegment));
    }
}
