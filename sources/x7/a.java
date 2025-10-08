package x7;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import w7.g;

/* loaded from: classes8.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public int f421179a = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: b, reason: collision with root package name */
    public int f421180b = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    @Override // x7.c
    public String a() {
        return "http";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        return str.startsWith("http://") || str.startsWith("https://");
    }

    @Override // x7.c
    public b b(Object obj, ImageDecodeConfig imageDecodeConfig) throws IOException {
        b bVar = new b();
        try {
            URLConnection uRLConnectionOpenConnection = new URL((String) obj).openConnection();
            uRLConnectionOpenConnection.setReadTimeout(this.f421180b);
            uRLConnectionOpenConnection.setConnectTimeout(this.f421179a);
            bVar.f421181a = new BufferedInputStream(uRLConnectionOpenConnection.getInputStream());
        } catch (SocketTimeoutException e16) {
            bVar.f421182b = "http\u8bf7\u6c42\u8d85\u65f6";
            g.a("NativeImageHttpFetcher", "ImageFetch Timeout! path[%s] connectionTimeout[%d] readTimeout[%d] error[%s]", obj, Integer.valueOf(this.f421179a), Integer.valueOf(this.f421180b), e16.toString());
        } catch (Exception e17) {
            bVar.f421182b = "http\u8bf7\u6c42\u51fa\u73b0\u9519\u8bef";
            g.a("NativeImageHttpFetcher", "fetch error. path = [%s], error = [%s]", obj, e17.toString());
        }
        return bVar;
    }
}
