package cb3;

import android.graphics.Point;
import android.view.View;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.plugin.mv.ui.view.b0;
import com.tencent.mm.plugin.mv.ui.view.r0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import d05.z;
import java.io.IOException;
import java.util.ArrayList;
import xa3.g0;

/* loaded from: classes10.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f21783d;

    public s(t tVar) {
        this.f21783d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        String str;
        String str2;
        Boolean boolValueOf;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.hj2);
        if (tag == null || !(tag instanceof Integer)) {
            m2.e("Music.MusicMvAlbumAdapter", "error tag", null);
            ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Number number = (Number) tag;
        int iIntValue = number.intValue();
        t tVar = this.f21783d;
        GalleryItem$MediaItem galleryItem$MediaItemV = tVar.v(iIntValue);
        if (galleryItem$MediaItemV == null || x8.K0(galleryItem$MediaItemV.f130043d)) {
            m2.e("Music.MusicMvAlbumAdapter", "[onClick] null == item!", null);
            tVar.notifyItemChanged(number.intValue());
            ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("Music.MusicMvAlbumAdapter", "click image path:" + galleryItem$MediaItemV.f130043d, null);
        boolean z16 = true;
        boolean z17 = galleryItem$MediaItemV.f130055s ^ true;
        galleryItem$MediaItemV.f130055s = z17;
        k kVar = tVar.f21792o;
        if (kVar != null) {
            int i16 = MusicMVCardChooseView.f142803u1;
            MusicMVCardChooseView musicMVCardChooseView = ((r0) kVar).f143114a;
            if (musicMVCardChooseView.h()) {
                b0 b0Var = musicMVCardChooseView.G;
                if (b0Var != null) {
                    MusicMvMakerUI musicMvMakerUI = (MusicMvMakerUI) b0Var;
                    String str3 = "local_" + galleryItem$MediaItemV.f130047h;
                    boolean z18 = galleryItem$MediaItemV instanceof GalleryItem$VideoMediaItem;
                    int i17 = z18 ? 3 : 1;
                    int i18 = z18 ? ((GalleryItem$VideoMediaItem) galleryItem$MediaItemV).f130059w : 0;
                    c1 c1VarA = z.f207384a.a(musicMvMakerUI).a(v4.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    v4 v4Var = (v4) c1VarA;
                    v4Var.f142684s = true;
                    MusicMvFlexLiveList musicMvFlexLiveList = v4Var.f142676h;
                    if (z17) {
                        if (musicMvMakerUI.N6(i18, i17, z18)) {
                            xa3.q qVar = new xa3.q();
                            qVar.f421952g = 1;
                            qVar.f421955m = new xa3.m(galleryItem$MediaItemV);
                            if (z18) {
                                String strM = galleryItem$MediaItemV.m();
                                kotlin.jvm.internal.o.f(strM, "uniqueValue(...)");
                                GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = (GalleryItem$VideoMediaItem) galleryItem$MediaItemV;
                                String str4 = galleryItem$VideoMediaItem.f130043d;
                                str = "(Landroid/view/View;)V";
                                kotlin.jvm.internal.o.f(str4, "getOriginalPath(...)");
                                str2 = "onClick";
                                xa3.p pVar = new xa3.p(strM, str4, galleryItem$VideoMediaItem.f130059w, 0, 0, 24, null);
                                pVar.f421941d = galleryItem$VideoMediaItem.f130061y;
                                pVar.f421942e = galleryItem$VideoMediaItem.f130060x;
                                qVar.f421956n = pVar;
                            } else {
                                str = "(Landroid/view/View;)V";
                                str2 = "onClick";
                            }
                            g0 g0Var = g0.f421913a;
                            g0.f421915c = 2;
                            g0Var.b(musicMvFlexLiveList.f143239o.size(), qVar);
                            ya3.c cVar = new ya3.c(str3, 1, System.currentTimeMillis(), 0);
                            ya3.a aVar = new ya3.a(0L, 0L, null, null, 0, 0, 63, null);
                            cVar.f433459h = aVar;
                            aVar.f433449c = galleryItem$MediaItemV.n();
                            ya3.a aVar2 = cVar.f433459h;
                            if (aVar2 != null) {
                                aVar2.f433447a = galleryItem$MediaItemV.f130047h;
                            }
                            if (aVar2 != null) {
                                aVar2.f433448b = galleryItem$MediaItemV.f130048i;
                            }
                            if (aVar2 != null) {
                                aVar2.f433450d = galleryItem$MediaItemV;
                            }
                            if (z18) {
                                cVar.f433461m = ((GalleryItem$VideoMediaItem) galleryItem$MediaItemV).f130059w;
                            } else {
                                cVar.f433461m = 0;
                                Point pointM0 = x.m0(galleryItem$MediaItemV.n());
                                ya3.a aVar3 = cVar.f433459h;
                                if (aVar3 != null) {
                                    aVar3.f433451e = pointM0 != null ? pointM0.x : 0;
                                }
                                if (aVar3 != null) {
                                    aVar3.f433452f = pointM0 != null ? pointM0.y : 0;
                                }
                            }
                            MvvmList.p(musicMvFlexLiveList, cVar, false, 2, null);
                            musicMvFlexLiveList.C();
                        }
                        str = "(Landroid/view/View;)V";
                        str2 = "onClick";
                        z16 = false;
                    } else {
                        musicMvMakerUI.f142064s -= i17;
                        musicMvFlexLiveList.r(str3);
                        musicMvFlexLiveList.C();
                        str = "(Landroid/view/View;)V";
                        str2 = "onClick";
                    }
                    z16 = true;
                } else {
                    str = "(Landroid/view/View;)V";
                    str2 = "onClick";
                    z16 = false;
                }
            } else {
                str = "(Landroid/view/View;)V";
                str2 = "onClick";
            }
            boolValueOf = Boolean.valueOf(z16);
        } else {
            str = "(Landroid/view/View;)V";
            str2 = "onClick";
            boolValueOf = null;
        }
        if (boolValueOf != null && !boolValueOf.booleanValue()) {
            galleryItem$MediaItemV.f130055s = false;
        }
        tVar.notifyItemChanged(number.intValue());
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$selectListener$1", "android/view/View$OnClickListener", str2, str);
    }
}
