package ke;

import com.tencent.skyline.jni.SkylineCronetClientInterface;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class e implements SkylineCronetClientInterface {
    @Override // com.tencent.skyline.jni.SkylineCronetClientInterface
    public void StartCronetHttpTask(int i16, String url, HashMap headers) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(headers, "headers");
        n.f288658a.a(i16, url, headers);
    }
}
