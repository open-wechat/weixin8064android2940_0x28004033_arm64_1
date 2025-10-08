package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f142962d;

    public a1(MusicMVCardChooseView musicMVCardChooseView) {
        this.f142962d = musicMVCardChooseView;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        FinderObject finderObject;
        HashSet<ya3.c> hashSet = (HashSet) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "collect selectedItemFlow " + hashSet.size(), null);
        ArrayList arrayList = new ArrayList();
        for (ya3.c cVar : hashSet) {
            int i16 = cVar.f433456e;
            if (i16 != 1) {
                if (i16 == 2) {
                    ya3.b bVar = cVar.f433460i;
                    if (bVar != null && (finderObject = bVar.f433454b) != null) {
                        arrayList.add(new Long(finderObject.getId()));
                    }
                } else if (i16 != 3) {
                }
            }
            ya3.a aVar = cVar.f433459h;
            if (aVar != null) {
                arrayList.add(new Long(aVar.f433447a));
            }
        }
        MusicMVCardChooseView musicMVCardChooseView = this.f142962d;
        cb3.t tVar = musicMVCardChooseView.f142808f;
        if (tVar != null) {
            Iterator it = tVar.f21785e.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) next;
                boolean z16 = galleryItem$MediaItem.f130055s;
                boolean zContains = arrayList.contains(Long.valueOf(galleryItem$MediaItem.f130047h));
                LinkedList linkedList = tVar.f21789i;
                if (zContains) {
                    if (!z16) {
                        galleryItem$MediaItem.f130055s = true;
                        tVar.notifyItemChanged(i17 + linkedList.size());
                    }
                } else if (z16) {
                    galleryItem$MediaItem.f130055s = false;
                    tVar.notifyItemChanged(i17 + linkedList.size());
                }
                i17 = i18;
            }
        }
        MusicMvTabMachineFragment musicMvTabMachineFragment = musicMVCardChooseView.f142829w;
        if (musicMvTabMachineFragment != null) {
            musicMvTabMachineFragment.b(arrayList);
        }
        MusicMvTabMyPostFragment musicMvTabMyPostFragment = musicMVCardChooseView.f142830x;
        if (musicMvTabMyPostFragment != null) {
            musicMvTabMyPostFragment.b(arrayList);
        }
        MusicMvTabMyFavFragment musicMvTabMyFavFragment = musicMVCardChooseView.f142832y;
        if (musicMvTabMyFavFragment != null) {
            musicMvTabMyFavFragment.b(arrayList);
        }
        MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = musicMVCardChooseView.f142834z;
        if (musicMvTabMyLikeFragment != null) {
            musicMvTabMyLikeFragment.b(arrayList);
        }
        return oh5.f0.f319900a;
    }
}
