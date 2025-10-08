package bs0;

import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d0 d0Var) {
        super(0);
        this.f17672d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f17672d;
        kotlinx.coroutines.x0 lifecycleScope = d0Var.getLifecycleScope();
        List list = d0Var.K3().f65662d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GalleryItem$MediaItem) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        return new MMMusicManager(lifecycleScope, arrayList2);
    }
}
