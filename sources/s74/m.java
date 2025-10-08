package s74;

import com.tencent.mm.sdk.platformtools.m2;
import java.net.ConnectException;

/* loaded from: classes6.dex */
public class m implements xu0.c {

    /* renamed from: a, reason: collision with root package name */
    public final int f353625a;

    /* renamed from: b, reason: collision with root package name */
    public final int f353626b;

    public m(int i16, int i17) {
        this.f353625a = 0;
        this.f353626b = 0;
        m2.j("MicroMsg.imageload.TingImageDownloader", "TingImageDownloader#%s connectTimeout:%s, readTimeout:%s", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
        this.f353626b = i16;
        this.f353625a = i17;
    }

    @Override // xu0.c
    public yu0.b a(String str) {
        try {
            return l.a(str, this.f353626b, this.f353625a);
        } catch (ConnectException e16) {
            m2.n("MicroMsg.imageload.TingImageDownloader", e16, "getImageData exception", new Object[0]);
            return new yu0.b(null, null);
        } catch (Exception e17) {
            m2.n("MicroMsg.imageload.TingImageDownloader", e17, "getImageData exception", new Object[0]);
            return new yu0.b(null, null);
        }
    }
}
