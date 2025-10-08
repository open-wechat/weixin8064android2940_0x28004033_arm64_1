package p71;

import android.net.Uri;
import c71.v1;
import com.tencent.mm.sdk.platformtools.m2;
import h9.n;
import i9.l;
import i9.m;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class c implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ String f325566d;

    /* renamed from: e */
    public final /* synthetic */ long f325567e;

    /* renamed from: f */
    public final /* synthetic */ long f325568f;

    /* renamed from: g */
    public final /* synthetic */ f f325569g;

    public c(String str, long j16, long j17, f fVar) {
        this.f325566d = str;
        this.f325567e = j16;
        this.f325568f = j17;
        this.f325569g = fVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandVideoCache#Exo";
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f325566d;
        Uri uri = Uri.parse(str);
        String strL = v1.n().l(str);
        n nVar = new n(uri, this.f325567e, this.f325568f, strL);
        l lVar = new l();
        f fVar = this.f325569g;
        fVar.f325574a.c(strL, new b());
        try {
            m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "cache, offset:%s, length:%s, url:%s", Long.valueOf(this.f325567e), Long.valueOf(this.f325568f), str);
            m.a(nVar, fVar.f325574a, fVar.f325575b.createDataSource(), new byte[131072], null, 0, lVar, false);
        } catch (IOException e16) {
            m2.n("MicroMsg.SameLayer.ExoVideoCacheHandler", e16, "cache IOException", new Object[0]);
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.SameLayer.ExoVideoCacheHandler", e17, "cache IllegalArgumentException", new Object[0]);
        } catch (InterruptedException e18) {
            m2.n("MicroMsg.SameLayer.ExoVideoCacheHandler", e18, "cache InterruptedException", new Object[0]);
        } catch (Exception e19) {
            m2.n("MicroMsg.SameLayer.ExoVideoCacheHandler", e19, "cache Exception", new Object[0]);
        }
        fVar.f325576c.remove(str);
    }
}
