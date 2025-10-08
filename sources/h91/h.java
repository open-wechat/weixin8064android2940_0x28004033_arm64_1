package h91;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class h extends d {
    @Override // h91.d
    public void c(String str, Uri uri, int i16, Bundle bundle, c result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.AppBrand.DebugCmdLinkOpener", "handleResult url[" + str + "], result[" + result.name() + ']', null);
    }
}
