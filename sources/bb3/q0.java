package bb3;

import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f14049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvFlexLiveList f14050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(LinkedList linkedList, MusicMvFlexLiveList musicMvFlexLiveList) {
        super(1);
        this.f14049d = linkedList;
        this.f14050e = musicMvFlexLiveList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object obj2;
        List snapshotList = (List) obj;
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        ArrayList arrayList = new ArrayList();
        Iterator it = snapshotList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ya3.c) next).f433456e == 3) {
                arrayList.add(next);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ya3.c cVar = (ya3.c) it5.next();
            ya3.a aVar = cVar.f433459h;
            if (aVar != null && aVar.f433447a == -1) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : this.f14049d) {
                    if (obj3 instanceof GalleryItem$VideoMediaItem) {
                        arrayList2.add(obj3);
                    }
                }
                Iterator it6 = arrayList2.iterator();
                if (it6.hasNext()) {
                    Object next2 = it6.next();
                    if (it6.hasNext()) {
                        long jAbs = Math.abs(((GalleryItem$VideoMediaItem) next2).f130048i - aVar.f433448b);
                        do {
                            Object next3 = it6.next();
                            long jAbs2 = Math.abs(((GalleryItem$VideoMediaItem) next3).f130048i - aVar.f433448b);
                            if (jAbs > jAbs2) {
                                next2 = next3;
                                jAbs = jAbs2;
                            }
                        } while (it6.hasNext());
                    }
                    obj2 = next2;
                } else {
                    obj2 = null;
                }
                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) obj2;
                if (galleryItem$VideoMediaItem != null) {
                    String str = "local_" + galleryItem$VideoMediaItem.f130047h;
                    kotlin.jvm.internal.o.g(str, "<set-?>");
                    cVar.f433455d = str;
                    aVar.f433447a = galleryItem$VideoMediaItem.f130047h;
                    aVar.f433449c = galleryItem$VideoMediaItem.f130043d;
                    aVar.f433450d = galleryItem$VideoMediaItem;
                    this.f14050e.y(cVar, false);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
