package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.a81;
import wq4.u01;

/* loaded from: classes2.dex */
public final class wc implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hd f105107a;

    public wc(hd hdVar) {
        this.f105107a = hdVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        String strB;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.DrawerPresenter", "loadMoreData resp null", null);
            return new LinkedList();
        }
        if (fVar2.f66520a != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            return new LinkedList();
        }
        this.f105107a.k(((u01) fVar).getInteger(3) == 1);
        this.f105107a.f101048u = ((u01) fVar2.f66523d).getByteString(2);
        StringBuilder sb6 = new StringBuilder("loadMoreData after lastBuffer ");
        if (this.f105107a.f101048u == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f105107a.f101048u;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        if (hd.i(this.f105107a)) {
            int scene = this.f105107a.getScene();
            com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
            if (scene == 2) {
                LinkedList list = ((u01) fVar2.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list, "getLikeList(...)");
                hd hdVar = this.f105107a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!kotlin.jvm.internal.o.b(((a81) obj2).getString(5), hdVar.f101041n)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
        }
        return ((u01) fVar2.f66523d).getList(1);
    }
}
