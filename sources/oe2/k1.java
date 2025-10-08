package oe2;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes10.dex */
public final class k1 extends jj0.g {
    @Override // jj0.g
    public void b(sj0.a item, oj0.h fileNameCreator, jj0.b callback) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(fileNameCreator, "fileNameCreator");
        kotlin.jvm.internal.o.g(callback, "callback");
        try {
            q3 q3Var = (q3) item.f356742a;
            String url = q3Var.getMediaType() == f40.f119621e ? q3Var.getUrl() : q3Var.M();
            oh5.f0 f0Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ImageDownloader", "loadDataImp http " + q3Var.getMediaType() + " thumbUrl " + q3Var.M() + " url " + q3Var.getUrl(), null);
            rj0.d dVarA = j1.f318971a.a(url);
            if (dVarA != null) {
                callback.b(dVarA);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                callback.a();
            }
        } catch (SocketException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            callback.a();
        } catch (UnknownHostException e17) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e17));
            callback.a();
        } catch (SSLHandshakeException e18) {
            boolean z18 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e18));
            callback.a();
        } catch (IOException e19) {
            boolean z19 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e19));
            callback.a();
        } catch (InterruptedException e26) {
            boolean z26 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e26));
            callback.a();
        } catch (SocketTimeoutException e27) {
            boolean z27 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e27));
            callback.a();
        } catch (Exception e28) {
            boolean z28 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ImageDownloader", "[cpan] getOption image data failed.:%s", com.tencent.mm.sdk.platformtools.c4.c(e28));
            callback.a();
        }
    }
}
