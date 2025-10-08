package kj0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes10.dex */
public class c extends jj0.g {
    @Override // jj0.g
    public void b(sj0.a aVar, oj0.h hVar, jj0.b bVar) {
        m2.j("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data from url:%s", aVar);
        try {
            bVar.b(b.a((String) aVar.f356742a));
        } catch (InterruptedException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e16));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (SocketException e17) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e17));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (SocketTimeoutException e18) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e18));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (UnknownHostException e19) {
            boolean z19 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e19));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (SSLHandshakeException e26) {
            boolean z26 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e26));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (IOException e27) {
            boolean z27 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e27));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        } catch (Exception e28) {
            boolean z28 = x8.f182599a;
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e28));
            m2.e("MicroMsg.Loader.DefaultImageDownloader", "[cpan] onError", null);
            bVar.a();
        }
    }
}
