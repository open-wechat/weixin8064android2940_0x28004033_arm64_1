package com.tencent.mm.plugin.finder.feed.model;

import java.util.LinkedList;
import kotlin.Metadata;
import wq4.eq0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingAudioListLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingAudioLoader;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTingAudioListLoader extends FinderProfileTingAudioLoader {
    @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioLoader
    public e7 b(g32.n6 scene, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(scene, "scene");
        e7 e7Var = new e7(i16, i17, str);
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(scene.Q());
        e7Var.setIncrementList(linkedList);
        e7Var.setPullType(scene.f235600m);
        e7Var.setHasMore(scene.T());
        com.tencent.mm.protobuf.f fVar = scene.f235599i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
        e7Var.setLastBuffer(((eq0) fVar).f398387g);
        return e7Var;
    }
}
