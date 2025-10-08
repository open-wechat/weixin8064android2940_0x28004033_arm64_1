package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j3 {

    /* renamed from: a, reason: collision with root package name */
    public int f339881a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final s2 f339882b;

    public j3(s2 s2Var) {
        this.f339882b = s2Var;
    }

    public final void a(int i16) {
        ArrayList arrayList = this.f339882b.f340013i;
        if (arrayList == null || arrayList.size() <= i16 || i16 < 0) {
            return;
        }
        long j16 = ((GalleryItem$MediaItem) arrayList.get(i16)).f130047h;
        String str = ((GalleryItem$MediaItem) arrayList.get(i16)).f130046g;
        String str2 = ((GalleryItem$MediaItem) arrayList.get(i16)).f130043d;
        ft2.p0.g().e(x8.K0(str) ? str2 : str, ((GalleryItem$MediaItem) arrayList.get(i16)).getType(), str2, j16, null, -1, ((GalleryItem$MediaItem) arrayList.get(i16)).f130048i);
    }
}
