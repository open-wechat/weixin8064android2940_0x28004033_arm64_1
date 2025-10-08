package com.tencent.mm.plugin.finder.feed.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.mb2;

/* loaded from: classes2.dex */
public final class x6 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileQQMusicLoader f102593d;

    public x6(FinderProfileQQMusicLoader finderProfileQQMusicLoader) {
        this.f102593d = finderProfileQQMusicLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() throws Throwable {
        cl2.d0 d0Var = cl2.e0.f24667a;
        FinderProfileQQMusicLoader finderProfileQQMusicLoader = this.f102593d;
        String str = finderProfileQQMusicLoader.f101730e;
        if (str == null) {
            str = "";
        }
        List listJ = d0Var.j(str, 19);
        y6 y6Var = new y6(0, 0, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(finderProfileQQMusicLoader.transformToMusicData((FinderItem) it.next()));
        }
        y6Var.setIncrementList(arrayList);
        y6Var.setLastBuffer(null);
        return y6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!(scene instanceof g32.v5)) {
            return null;
        }
        z6 z6Var = (i16 == 0 && i17 == 0) ? z6.f102634f : z6.f102635g;
        FinderProfileQQMusicLoader finderProfileQQMusicLoader = this.f102593d;
        finderProfileQQMusicLoader.getClass();
        finderProfileQQMusicLoader.f101732g = z6Var;
        g32.v5 v5Var = (g32.v5) scene;
        Iterable<FinderItem> iterable = v5Var.f235762m;
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        int i18 = v5Var.f235761i;
        if (i18 != 2) {
            String strF = finderProfileQQMusicLoader.f101730e;
            if (strF == null) {
                strF = np2.c.f(finderProfileQQMusicLoader.getContextObj());
            }
            LinkedList linkedList = new LinkedList();
            for (FinderItem finderItem : iterable) {
                linkedList.add(new cl2.k0(0, finderItem.getFinderObject().getId(), finderItem.getFinderObject(), 196608, false, 16, null));
            }
            if (linkedList.size() > 0) {
                cl2.d0 d0Var = cl2.e0.f24667a;
                if (TextUtils.isEmpty(strF)) {
                    strF = np2.c.f(finderProfileQQMusicLoader.getContextObj());
                } else {
                    kotlin.jvm.internal.o.d(strF);
                }
                d0Var.a(19, strF, linkedList);
            }
        }
        y6 y6Var = new y6(i16, i17, str);
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(finderProfileQQMusicLoader.transformToMusicData((FinderItem) it.next()));
        }
        y6Var.setIncrementList(arrayList);
        y6Var.setPullType(i18);
        com.tencent.mm.modelbase.o oVar = v5Var.f235760h;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicUserPageResponse");
        y6Var.setHasMore(((mb2) fVar).getInteger(3) == 1);
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderMusicUserPageResponse");
        y6Var.setLastBuffer(((mb2) fVar2).getByteString(4));
        return y6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        z6 z6Var = z6.f102633e;
        FinderProfileQQMusicLoader finderProfileQQMusicLoader = this.f102593d;
        finderProfileQQMusicLoader.getClass();
        finderProfileQQMusicLoader.f101732g = z6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileQQMusicLoader finderProfileQQMusicLoader = this.f102593d;
        return new g32.v5(finderProfileQQMusicLoader.f101729d, finderProfileQQMusicLoader.f101730e, finderProfileQQMusicLoader.f101731f, finderProfileQQMusicLoader.getLastBuffer(), 2, finderProfileQQMusicLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileQQMusicLoader finderProfileQQMusicLoader = this.f102593d;
        return new g32.v5(finderProfileQQMusicLoader.f101729d, finderProfileQQMusicLoader.f101730e, finderProfileQQMusicLoader.f101731f, null, 0, finderProfileQQMusicLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(5999);
    }
}
