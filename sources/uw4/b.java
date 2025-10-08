package uw4;

import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tb4.w;

/* loaded from: classes10.dex */
public class b implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f376497d;

    /* renamed from: e */
    public final /* synthetic */ d f376498e;

    public b(d dVar, int i16) {
        this.f376498e = dVar;
        this.f376497d = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        d dVar = this.f376498e;
        c cVar = dVar.f376500e;
        if (cVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        Object objV = dVar.v(this.f376497d);
        ((w) cVar).getClass();
        GalleryItem$MediaItem item = (GalleryItem$MediaItem) objV;
        o.g(view, "view");
        o.g(item, "item");
        ie0.a.i(false, this, "com/tencent/mm/ui/base/adapter/RecyclerViewAdapterBase$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
