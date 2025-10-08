package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.jg4;
import wq4.kg4;
import wq4.nb2;

/* loaded from: classes9.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ jg4 f142455d;

    /* renamed from: e */
    public final /* synthetic */ v4 f142456e;

    /* renamed from: f */
    public final /* synthetic */ mb3.b f142457f;

    /* renamed from: g */
    public final /* synthetic */ c3 f142458g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(jg4 jg4Var, v4 v4Var, mb3.b bVar, c3 c3Var) {
        super(1);
        this.f142455d = jg4Var;
        this.f142456e = v4Var;
        this.f142457f = bVar;
        this.f142458g = c3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jg4 jg4Var;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        HashMap map = new HashMap();
        Iterator it5 = it.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            jg4Var = this.f142455d;
            if (!zHasNext) {
                break;
            }
            ya3.c cVar = (ya3.c) it5.next();
            map.put(cVar.f433455d, cVar);
            nb2 nb2Var = new nb2();
            nb2Var.set(2, cVar.f433455d);
            int videoDuration = 0;
            int i16 = cVar.f433456e;
            if (i16 != 1) {
                if (i16 == 2) {
                    nb2Var.set(0, 2);
                    ya3.b bVar = cVar.f433460i;
                    if (bVar != null && (finderObject = bVar.f433454b) != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                        videoDuration = finderMedia.getVideoDuration();
                    }
                    nb2Var.set(1, Integer.valueOf(videoDuration * 1000));
                    jg4Var.getList(1).add(nb2Var);
                } else if (i16 != 3) {
                }
            }
            ya3.a aVar = cVar.f433459h;
            GalleryItem$MediaItem galleryItem$MediaItem = aVar != null ? aVar.f433450d : null;
            if (galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem) {
                nb2Var.set(0, 2);
                nb2Var.set(1, Integer.valueOf(((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w));
            } else {
                nb2Var.set(0, 1);
            }
            jg4Var.getList(1).add(nb2Var);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4297;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetbeatarrangement";
        lVar.f66574a = jg4Var;
        lVar.f66575b = new kg4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        v4 v4Var = this.f142456e;
        kotlinx.coroutines.q2 q2Var = v4Var.f142683r;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(oVarA);
        LifecycleScope lifecycleScopeB3 = this.f142457f.B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        v4Var.f142683r = kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new k4(jVarA, this.f142456e, this.f142458g, map, null), 2, null);
        return oh5.f0.f319900a;
    }
}
