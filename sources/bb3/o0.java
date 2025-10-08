package bb3;

import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMachineFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyFavFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyLikeFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyPostFragment;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class o0 implements ya3.f {

    /* renamed from: a */
    public final /* synthetic */ MusicMvMakerUI f14044a;

    public o0(MusicMvMakerUI musicMvMakerUI) {
        this.f14044a = musicMvMakerUI;
    }

    @Override // ya3.f
    public void a(int i16, ya3.c item) {
        long id6;
        Long lValueOf;
        FinderObject finderObject;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("OnDelBtnClicked, pos:");
        sb6.append(i16);
        sb6.append(", type:");
        int i17 = item.f433456e;
        sb6.append(i17);
        m2.j("MicroMsg.Mv.MusicMvMakerUI", sb6.toString(), null);
        if (i17 == 1 || i17 == 3) {
            ya3.a aVar = item.f433459h;
            if (aVar != null) {
                id6 = aVar.f433447a;
                lValueOf = Long.valueOf(id6);
            }
            lValueOf = null;
        } else {
            ya3.b bVar = item.f433460i;
            if (bVar != null && (finderObject = bVar.f433454b) != null) {
                id6 = finderObject.getId();
                lValueOf = Long.valueOf(id6);
            }
            lValueOf = null;
        }
        MvCreateActionStruct mvCreateActionStructC = xa3.g0.f421913a.c();
        mvCreateActionStructC.f56575k = 13L;
        mvCreateActionStructC.H = 1;
        int i18 = xa3.g0.f421915c;
        mvCreateActionStructC.f56589y = i18;
        if (i18 != 1 && i18 != 2) {
            mvCreateActionStructC.f56586v = i16;
        }
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        int i19 = MusicMvMakerUI.f142053v;
        MusicMVCardChooseView musicMVCardChooseViewQ6 = this.f14044a.Q6();
        if (musicMVCardChooseViewQ6 != null) {
            if (lValueOf == null) {
                m2.e("MicroMsg.Mv.MusicMVCardChooseView", "invalid parameters, type:" + i17 + ", uniqueId:" + lValueOf, null);
                return;
            }
            if (i17 != 1) {
                if (i17 == 2) {
                    MusicMvTabMachineFragment musicMvTabMachineFragment = musicMVCardChooseViewQ6.f142829w;
                    if (musicMvTabMachineFragment != null) {
                        musicMvTabMachineFragment.d(lValueOf.longValue());
                    }
                    MusicMvTabMyPostFragment musicMvTabMyPostFragment = musicMVCardChooseViewQ6.f142830x;
                    if (musicMvTabMyPostFragment != null) {
                        musicMvTabMyPostFragment.d(lValueOf.longValue());
                    }
                    MusicMvTabMyFavFragment musicMvTabMyFavFragment = musicMVCardChooseViewQ6.f142832y;
                    if (musicMvTabMyFavFragment != null) {
                        musicMvTabMyFavFragment.d(lValueOf.longValue());
                    }
                    MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = musicMVCardChooseViewQ6.f142834z;
                    if (musicMvTabMyLikeFragment != null) {
                        musicMvTabMyLikeFragment.d(lValueOf.longValue());
                        return;
                    }
                    return;
                }
                if (i17 != 3) {
                    m2.e("MicroMsg.Mv.MusicMVCardChooseView", "error logic.type:" + i17 + ", uniqueId:" + lValueOf, null);
                    return;
                }
            }
            cb3.t tVar = musicMVCardChooseViewQ6.f142808f;
            if (tVar != null) {
                long jLongValue = lValueOf.longValue();
                Iterator it = tVar.f21785e.iterator();
                int i26 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) next;
                    if (galleryItem$MediaItem.f130047h == jLongValue) {
                        galleryItem$MediaItem.f130055s = false;
                        tVar.notifyItemChanged(i26 + tVar.f21789i.size());
                    }
                    i26 = i27;
                }
            }
        }
    }
}
