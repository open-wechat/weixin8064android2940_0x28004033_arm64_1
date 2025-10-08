package s03;

import android.net.Uri;
import android.provider.MediaStore;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Uri f351357d;

    /* renamed from: e */
    public final /* synthetic */ v f351358e;

    public t(v vVar, boolean z16, Uri uri) {
        this.f351358e = vVar;
        this.f351357d = uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        Uri uri = this.f351357d;
        uri.toString();
        try {
            if (uri.toString().matches(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || uri.toString().contains(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString())) {
                v vVar = this.f351358e;
                v.a(vVar, vVar.f351368e, uri);
            }
        } catch (Throwable th6) {
            m2.s("LiteAppUtils", "summerscreenshot fail e:" + th6.getMessage(), null);
        }
    }
}
