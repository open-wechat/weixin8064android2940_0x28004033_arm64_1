package com.tencent.mm.modelimage.loader.impr;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;

/* loaded from: classes6.dex */
public class c implements xu0.c {
    @Override // xu0.c
    public yu0.b a(String str) {
        return b(str, 0L);
    }

    public yu0.b b(String str, long j16) {
        try {
            return b.a(str, j16);
        } catch (InterruptedException e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e16));
            return new yu0.b(null, null);
        } catch (SocketException e17) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e17));
            return new yu0.b(null, null);
        } catch (SocketTimeoutException e18) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e18));
            return new yu0.b(null, null);
        } catch (UnknownHostException e19) {
            boolean z19 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e19));
            return new yu0.b(null, null);
        } catch (SSLHandshakeException e26) {
            boolean z26 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e26));
            return new yu0.b(null, null);
        } catch (IOException e27) {
            boolean z27 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e27));
            return new yu0.b(null, null);
        } catch (Exception e28) {
            boolean z28 = x8.f182599a;
            m2.e("MicroMsg.imageload.DefaultImageDownloader", "[cpan] get image data failed.:%s", c4.c(e28));
            return new yu0.b(null, null);
        }
    }
}
