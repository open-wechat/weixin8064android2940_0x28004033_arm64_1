package nx1;

import com.tencent.mm.sdk.platformtools.m2;
import ie0.d;

/* loaded from: classes14.dex */
public class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f315092a;

    public b(c cVar) {
        this.f315092a = cVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        boolean zEquals = "onPostOpen".equals(str2);
        c cVar = this.f315092a;
        if (zEquals) {
            if (objArr.length >= 1) {
                m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor, onPostOpen: %b", objArr[0]);
                cVar.d(0, System.currentTimeMillis());
                c.a(cVar, obj, true);
                return;
            }
            return;
        }
        if ("onPostClose".equals(str2)) {
            m2.j("HABBYGE-MALI.StoryGalleryMonitor", "StoryGalleryMonitor, onPostClose:", null);
            cVar.d(1, System.currentTimeMillis());
            c.a(cVar, obj, false);
        }
    }
}
