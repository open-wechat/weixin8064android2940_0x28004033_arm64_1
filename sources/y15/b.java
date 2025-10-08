package y15;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import d53.f;
import k43.k;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends k implements d53.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // d53.b
    public void u3(l43.k mediaInfo, f listener) {
        o.g(mediaInfo, "mediaInfo");
        o.g(listener, "listener");
        d53.c cVarA = mediaInfo.a();
        if (cVarA == null) {
            m2.e("MediaGallery.DiskVideoStateManager", "updateState failed, param null", null);
        } else if (w6.k(cVarA.f208200c)) {
            f.l(listener, cVarA, d53.d.f208204e, null, 4, null);
            m2.j("MediaGallery.DiskVideoStateManager", "updateState: onLoad", null);
        } else {
            f.l(listener, cVarA, d53.d.f208205f, null, 4, null);
            m2.j("MediaGallery.DiskVideoStateManager", "updateState: onVideoLoadFailed", null);
        }
    }
}
