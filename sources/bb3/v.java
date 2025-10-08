package bb3;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.e4;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f14062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MusicMvMakerUI musicMvMakerUI, GalleryItem$MediaItem galleryItem$MediaItem) {
        super(0);
        this.f14061d = musicMvMakerUI;
        this.f14062e = galleryItem$MediaItem;
    }

    @Override // di5.a
    public Object invoke() {
        MusicMvMakerUI activity = this.f14061d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        h4 h4Var = (h4) zVar.a(activity).a(h4.class);
        GalleryItem$VideoMediaItem data = (GalleryItem$VideoMediaItem) this.f14062e;
        h4Var.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "updateAlbumItem:" + data, null);
        ArrayList arrayList = h4Var.f142346e;
        if (arrayList.size() != 0) {
            int i16 = h4Var.f142352n.f143051m;
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar = (xa3.q) obj;
            xa3.q qVar2 = new xa3.q();
            xa3.q.f421947p.c(qVar, qVar2);
            Object obj2 = h4Var.f142347f.get(i16);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            qVar2.f421957o = qVar;
            arrayList.set(i16, qVar2);
            qVar2.f421952g = 1;
            qVar2.f421955m = new xa3.m(data);
            String strM = data.m();
            kotlin.jvm.internal.o.f(strM, "uniqueValue(...)");
            String str = data.f130043d;
            kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
            xa3.p pVar = new xa3.p(strM, str, data.f130059w, 0, 0, 24, null);
            pVar.f421941d = data.f130061y;
            pVar.f421942e = data.f130060x;
            qVar2.f421956n = pVar;
            xa3.g0.f421913a.b(i16, qVar2);
            h4Var.G3(i16, qVar2, new e4(h4Var, i16, qVar2));
        }
        ((h4) zVar.a(activity).a(h4.class)).f142359u = true;
        return oh5.f0.f319900a;
    }
}
