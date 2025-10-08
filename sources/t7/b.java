package t7;

import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b implements u7.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseImageDecodeService f361925a;

    public b(BaseImageDecodeService baseImageDecodeService, a aVar) {
        this.f361925a = baseImageDecodeService;
    }

    @Override // u7.d
    public void a(String str, Object obj, u7.e eVar, ImageDecodeConfig imageDecodeConfig) {
        Iterator it = new LinkedList(this.f361925a.mDecodeEventListeners).iterator();
        while (it.hasNext()) {
            ((u7.d) it.next()).a(str, obj, eVar, imageDecodeConfig);
        }
    }

    @Override // u7.d
    public void b(String str, u7.c cVar, u7.a aVar) {
        Iterator it = new LinkedList(this.f361925a.mDecodeEventListeners).iterator();
        while (it.hasNext()) {
            ((u7.d) it.next()).b(str, cVar, aVar);
        }
    }
}
