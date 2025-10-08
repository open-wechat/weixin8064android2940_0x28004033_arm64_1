package com.tencent.mm.plugin.finder.feed.model;

import java.util.LinkedList;
import kotlin.Metadata;
import wq4.gz5;
import wq4.pt5;
import wq4.za2;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingSongListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingMusicLoader;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTingSongListLoader extends FinderProfileTingMusicLoader {
    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileTingMusicLoader
    public j7 b(g32.o6 scene, int i16, int i17, String str) {
        pt5 pt5Var;
        kotlin.jvm.internal.o.g(scene, "scene");
        j7 j7Var = new j7(i16, i17, str);
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(scene.O());
        j7Var.setIncrementList(linkedList);
        j7Var.setPullType(scene.f235624m);
        j7Var.setHasMore(scene.P());
        com.tencent.mm.protobuf.f fVar = scene.f235623i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicAlbumUserPageResponse");
        gz5 gz5Var = ((za2) fVar).f415886h;
        j7Var.setLastBuffer((gz5Var == null || (pt5Var = gz5Var.f400423d) == null) ? null : pt5Var.f407634e);
        return j7Var;
    }
}
