package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u1 implements ft2.l1 {

    /* renamed from: d */
    public final /* synthetic */ v1 f340048d;

    public u1(v1 v1Var) {
        this.f340048d = v1Var;
    }

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        v1 v1Var = this.f340048d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "RetrieveFavMediaTask onQueryMediaFinished cancelUINotify: %s.", Boolean.valueOf(v1Var.f340061h));
        if (v1Var.f340061h) {
            return;
        }
        LinkedList linkedList2 = new LinkedList();
        if (linkedList != null) {
            linkedList2.addAll(linkedList);
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            String str = ((GalleryItem$MediaItem) it.next()).f130051o;
        }
        q1 q1Var = new q1(null);
        q1Var.f339971d = v1Var.f340057d;
        q1Var.f339972e = v1Var.f340058e;
        q1Var.f339975h = linkedList2;
        q1Var.f339977m = v1Var.f340059f;
        ft2.p0.m().c(q1Var);
    }
}
