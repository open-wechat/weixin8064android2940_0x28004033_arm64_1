package m44;

import android.database.ContentObserver;
import android.net.Uri;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class p1 extends ContentObserver {
    public p1() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16, Uri uri) {
        String path;
        String str = z9.f182649a;
        if (uri == null || (path = uri.getPath()) == null) {
            path = "";
        }
        com.tencent.mm.ipcinvoker.d0.d(str, new IPCString(path), x0.class, null);
    }
}
