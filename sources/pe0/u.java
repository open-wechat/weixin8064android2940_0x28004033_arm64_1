package pe0;

import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f326735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ct4.z f326736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f326737f;

    public u(s sVar, ct4.z zVar, w wVar) {
        this.f326735d = sVar;
        this.f326736e = zVar;
        this.f326737f = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f326735d;
        ImageView imageView = (ImageView) sVar.f326734d.get();
        if (imageView != null) {
            if (!kotlin.jvm.internal.o.b(imageView.getTag(R.id.h9z), sVar.f326732b)) {
                imageView = null;
            }
            if (imageView != null) {
                imageView.setImageBitmap(sVar.f326733c);
            }
        }
        Map map = (Map) this.f326736e.d("Common_ImageViewRefMap");
        if (map != null) {
            List list = (List) map.get(sVar.f326732b);
            String str = sVar.f326732b;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ImageView imageView2 = (ImageView) ((zs4.c) it.next()).get();
                    if (imageView2 != null) {
                        if (!kotlin.jvm.internal.o.b(imageView2.getTag(R.id.h9z), str)) {
                            imageView2 = null;
                        }
                        if (imageView2 != null) {
                            imageView2.setImageBitmap(sVar.f326733c);
                        }
                    }
                }
            }
        }
        this.f326737f.a(new t());
    }
}
